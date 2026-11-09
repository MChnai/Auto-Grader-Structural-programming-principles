package vn.edu.dlu.autograderx.adapters.app;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.domain.*;
public final class LocalBatchFacade {
  public Map<String,Object> run(List<Path> archives,ProblemSpecification p,Path output,int workers,boolean resume,String image)throws Exception{
   if(workers<1||workers>4||archives.size()>1000)throw new IllegalArgumentException("workers 1..4; batch <=1000 ZIPs");Files.createDirectories(output);String ph=Hashes.of(Json.bytes(p));List<Callable<Map<String,Object>>> jobs=new ArrayList<>();Set<String> keys=new HashSet<>();
   for(Path archive:archives){String sha=Hashes.file(archive);String key=Hashes.text(sha+ph+String.valueOf(image));if(!keys.add(key))throw new IllegalArgumentException("duplicate submission content in batch");Path entry=output.resolve(key);jobs.add(()->{
    try{Files.createDirectories(entry);Path latest=null;try(var s=Files.list(entry)){latest=s.filter(Files::isDirectory).sorted().reduce((a,b)->b).orElse(null);}if(latest!=null&&resume){var r=new FileEvidenceRepository().loadVerified(latest);if(!r.submissionHash().equals(sha)||!r.problemHash().equals(ph))throw new IllegalArgumentException("resume hash mismatch");if(r.assessmentStatus()!=Status.Assessment.NOT_GRADED)return Map.of("key",key,"status","RESUMED","runId",r.runId());}
     if(latest!=null&&!resume)throw new IllegalArgumentException("batch entry exists; use --resume");Path attempt=entry.resolve("attempt-"+System.currentTimeMillis()+"-"+UUID.randomUUID());var r=new LocalAssessmentFacade().grade(archive,p,attempt,image).report();return Map.of("key",key,"status",r.assessmentStatus().name(),"runId",r.runId());
    }catch(Exception e){return Map.of("key",key,"status","INFRA_FAILURE","reason",e.getClass().getSimpleName());}
   });}
   var pool=Executors.newFixedThreadPool(workers);try{var rows=new ArrayList<Map<String,Object>>();for(var f:pool.invokeAll(jobs))rows.add(f.get());Map<String,Object> result=Map.of("schemaVersion",1,"workers",workers,"results",rows);Path summary=output.resolve("batch-summary-"+UUID.randomUUID()+".json");Json.writeNew(summary,result);return result;}finally{pool.shutdownNow();}
  }
}
