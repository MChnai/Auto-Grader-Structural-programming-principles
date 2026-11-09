package vn.edu.dlu.autograderx.adapters.data;
import java.nio.file.*;
import java.util.*;
import java.io.*;
import vn.edu.dlu.autograderx.adapters.archive.SafeArchive;
public final class DatasetRegistry {
 public record Entry(String id,String problem,String lineage,String path,String sha256,String license,String provenance,String permission,String label){}
 public record Manifest(int schemaVersion,String datasetId,List<Entry> entries){}
 public Manifest validate(Path manifest)throws Exception{
  Manifest m=Json.read(manifest,Manifest.class);if(m.schemaVersion()!=1||m.datasetId()==null||m.entries()==null||m.entries().isEmpty()||m.entries().size()>100000)throw new IOException("dataset manifest invalid");Set<String> ids=new HashSet<>(),hashes=new HashSet<>();Path root=manifest.toAbsolutePath().getParent().toRealPath();
  for(Entry e:m.entries()){
   if(e.id()==null||!e.id().matches("[A-Za-z0-9_-]{1,64}")||!ids.add(e.id())||e.problem()==null||e.problem().isBlank()||e.lineage()==null||e.lineage().isBlank()||e.license()==null||e.license().isBlank()||e.license().equalsIgnoreCase("unknown")||e.provenance()==null||e.provenance().isBlank()||e.label()==null||e.label().isBlank()||!Set.of("LOCAL_ONLY","REDISTRIBUTABLE").contains(e.permission()))throw new IOException("dataset entry metadata invalid");
   if(e.path()==null||Path.of(e.path()).isAbsolute()||e.path().contains("\\"))throw new IOException("dataset path invalid");Path f=root.resolve(e.path()).normalize();if(!f.startsWith(root)||!f.toRealPath().startsWith(root)||!Files.isRegularFile(f,LinkOption.NOFOLLOW_LINKS)||Files.size(f)>4000000||!Hashes.file(f).equals(e.sha256()))throw new IOException("dataset hash/path invalid");if(!hashes.add(e.sha256()))throw new IOException("dataset duplicate source hash");
  }return m;
 }
 public Path importDataset(Path manifest,Path destination)throws Exception{
  Manifest m=validate(manifest);if(Files.exists(destination))throw new IOException("dataset destination exists");Path dst=destination.toAbsolutePath();Files.createDirectories(dst.getParent());Path stage=Files.createTempDirectory(dst.getParent(),".dataset-");
  try{List<Entry> copied=new ArrayList<>();for(Entry e:m.entries()){String relative="sources/"+e.id()+".txt";Path f=stage.resolve(relative);Files.createDirectories(f.getParent());Files.copy(manifest.toAbsolutePath().getParent().resolve(e.path()),f);copied.add(new Entry(e.id(),e.problem(),e.lineage(),relative,e.sha256(),e.license(),e.provenance(),e.permission(),e.label()));}Json.writeNew(stage.resolve("manifest.json"),new Manifest(1,m.datasetId(),copied));Files.move(stage,dst);return dst;}finally{SafeArchive.delete(stage);}
 }
 public Map<String,Object> split(Path manifest,long seed)throws Exception{
  Manifest m=validate(manifest);Map<String,String> parent=new HashMap<>();for(Entry e:m.entries()){parent.putIfAbsent("p:"+e.problem(),"p:"+e.problem());parent.putIfAbsent("l:"+e.lineage(),"l:"+e.lineage());String a=find(parent,"p:"+e.problem()),b=find(parent,"l:"+e.lineage());parent.put(a,b);}
  var groups=new TreeMap<String,List<String>>();for(Entry e:m.entries())groups.computeIfAbsent(find(parent,"p:"+e.problem()),x->new ArrayList<>()).add(e.id());var keys=new ArrayList<>(groups.keySet());Collections.shuffle(keys,new Random(seed));Map<String,List<String>> assignments=new LinkedHashMap<>();assignments.put("train",new ArrayList<>());assignments.put("validation",new ArrayList<>());assignments.put("test",new ArrayList<>());
  for(int i=0;i<keys.size();i++){String target=i==0?"train":i==1?"validation":i==2?"test":i%10<6?"train":i%10<8?"validation":"test";assignments.get(target).addAll(groups.get(keys.get(i)));}assignments.values().forEach(Collections::sort);
  return Map.of("schemaVersion",1,"seed",seed,"splitHash",Hashes.of(Json.bytes(assignments)),"groups",groups.size(),"leakageCheck","PASS","status",groups.size()>=3?"PASS":"INSUFFICIENT_INDEPENDENT_GROUPS","assignments",assignments,"algorithm","connected components of problem and lineage, then seeded group assignment");
 }
 private String find(Map<String,String> p,String x){String root=x;while(!p.get(root).equals(root))root=p.get(root);while(!x.equals(root)){String next=p.get(x);p.put(x,root);x=next;}return root;}
}
