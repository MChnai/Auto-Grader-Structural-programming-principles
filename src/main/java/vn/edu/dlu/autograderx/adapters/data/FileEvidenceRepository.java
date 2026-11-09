package vn.edu.dlu.autograderx.adapters.data;
import java.nio.file.*;
import java.util.*;
import java.io.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.EvidenceRepository;
import vn.edu.dlu.autograderx.adapters.archive.SafeArchive;
public final class FileEvidenceRepository implements EvidenceRepository {
 public Path save(Path destination,AssessmentReport report,Map<String,Object> provenance)throws Exception{
  Path dst=destination.toAbsolutePath().normalize();for(Path p=dst.getParent();p!=null;p=p.getParent())if(Files.isSymbolicLink(p))throw new IOException("RUN_PARENT_SYMLINK");Files.createDirectories(dst.getParent());Path lock=dst.resolveSibling(dst.getFileName()+".lock");Files.createFile(lock);
  Path stage=null;try{
   if(Files.exists(dst,LinkOption.NOFOLLOW_LINKS))throw new IOException("RUN_ALREADY_EXISTS");
   for(Path p=dst.getParent();p!=null;p=p.getParent())if(Files.isSymbolicLink(p))throw new IOException("RUN_PARENT_SYMLINK");
   stage=Files.createTempDirectory(dst.getParent(),".run-");Json.writeNew(stage.resolve("report.json"),report);Json.writeNew(stage.resolve("provenance.json"),provenance);
   String previous="0".repeat(64);StringBuilder lines=new StringBuilder();int sequence=0;
   List<Object> events=new ArrayList<>();events.add(report.build());events.addAll(report.tests());
   for(Object event:events){Map<String,Object> row=new TreeMap<>();row.put("sequence",sequence++);row.put("previousHash",previous);row.put("event",event);String hash=Hashes.of(Json.bytes(row));row.put("recordHash",hash);lines.append(new String(Json.bytes(row),java.nio.charset.StandardCharsets.UTF_8)).append('\n');previous=hash;}
   Files.writeString(stage.resolve("execution.jsonl"),lines,StandardOpenOption.CREATE_NEW);
   var files=new TreeMap<String,String>();for(String n:List.of("report.json","provenance.json","execution.jsonl"))files.put(n,Hashes.file(stage.resolve(n)));
   Json.writeNew(stage.resolve("manifest.json"),Map.of("schemaVersion",1,"runId",report.runId(),"algorithm","SHA-256","files",files,"chainHead",previous));
   try{Files.move(stage,dst,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(stage,dst);}return dst;
  }finally{SafeArchive.delete(stage);Files.deleteIfExists(lock);}
 }
 @SuppressWarnings("unchecked") public Map<String,Object> verify(Path run)throws Exception{
  List<String> errors=new ArrayList<>();Path root=run.toAbsolutePath().normalize();var m=Json.read(root.resolve("manifest.json"),Map.class);
  if(!Integer.valueOf(1).equals(m.get("schemaVersion"))||!"SHA-256".equals(m.get("algorithm")))errors.add("manifest schema/algorithm invalid");
  Map<String,String> files=(Map<String,String>)m.get("files");if(files==null||!files.keySet().equals(Set.of("report.json","provenance.json","execution.jsonl")))throw new IOException("manifest files invalid");
  for(var e:files.entrySet()){Path p=root.resolve(e.getKey());if(!Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS)||!Objects.equals(Hashes.file(p),e.getValue()))errors.add(e.getKey()+": HASH_MISMATCH_OR_MISSING");}
  try(var s=Files.list(root)){if(s.anyMatch(p->!Set.of("report.json","provenance.json","execution.jsonl","manifest.json").contains(p.getFileName().toString())))errors.add("unexpected file");}
  if(errors.isEmpty()){String previous="0".repeat(64);int seq=0;for(String line:Files.readAllLines(root.resolve("execution.jsonl"))){Map<String,Object> row=Json.MAPPER.readValue(line,Map.class);Object hash=row.remove("recordHash");if(!previous.equals(row.get("previousHash"))||!Integer.valueOf(seq++).equals(row.get("sequence"))||!Hashes.of(Json.bytes(row)).equals(hash))errors.add("execution chain invalid at "+seq);previous=String.valueOf(hash);}if(!previous.equals(m.get("chainHead")))errors.add("chainHead mismatch");
   var report=Json.read(root.resolve("report.json"),AssessmentReport.class);if(!report.runId().equals(m.get("runId")))errors.add("runId mismatch");}
  return Map.of("schemaVersion",1,"status",errors.isEmpty()?"PASS":"FAIL","errors",errors,"authenticated",false);
 }
 public AssessmentReport loadVerified(Path run)throws Exception{if(!verify(run).get("status").equals("PASS"))throw new IOException("EVIDENCE_TAMPERED");return Json.read(run.resolve("report.json"),AssessmentReport.class);}
}
