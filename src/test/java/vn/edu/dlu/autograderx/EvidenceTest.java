package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import vn.edu.dlu.autograderx.adapters.data.*;
class EvidenceTest {
 @TempDir Path temp;
 @Test void saveVerifyAndNoOverwrite()throws Exception{var repo=new FileEvidenceRepository();Path run=temp.resolve("run");var report=TestSupport.report("unit-1");repo.save(run,report,Map.of("kind","UNIT_FAKE"));assertEquals("PASS",repo.verify(run).get("status"));assertEquals(report,repo.loadVerified(run));assertThrows(Exception.class,()->repo.save(run,report,Map.of()));assertEquals(report,repo.loadVerified(run));}
 @Test void tamperedReportRejected()throws Exception{var repo=new FileEvidenceRepository();Path run=temp.resolve("run");repo.save(run,TestSupport.report("unit-1"),Map.of());Files.writeString(run.resolve("report.json"),"{}");assertEquals("FAIL",repo.verify(run).get("status"));assertThrows(Exception.class,()->repo.loadVerified(run));}
 @Test void missingFileRejected()throws Exception{var repo=new FileEvidenceRepository();Path run=temp.resolve("run");repo.save(run,TestSupport.report("unit-1"),Map.of());Files.delete(run.resolve("provenance.json"));assertEquals("FAIL",repo.verify(run).get("status"));}
 @Test void unexpectedFileRejected()throws Exception{var repo=new FileEvidenceRepository();Path run=temp.resolve("run");repo.save(run,TestSupport.report("unit-1"),Map.of());Files.writeString(run.resolve("extra"),"x");assertEquals("FAIL",repo.verify(run).get("status"));}
 @Test void manifestTraversalRejected()throws Exception{var repo=new FileEvidenceRepository();Path run=temp.resolve("run");repo.save(run,TestSupport.report("unit-1"),Map.of());Files.writeString(run.resolve("manifest.json"),"{\"files\":{\"../outside\":\"bad\"}}");assertThrows(Exception.class,()->repo.verify(run));}
 @Test void concurrentWritersOnlyOneSucceeds()throws Exception{var repo=new FileEvidenceRepository();var report=TestSupport.report("unit-1");Path run=temp.resolve("run");var pool=Executors.newFixedThreadPool(2);try{var f=pool.invokeAll(List.<Callable<Boolean>>of(()->{try{repo.save(run,report,Map.of());return true;}catch(Exception e){return false;}},()->{try{repo.save(run,report,Map.of());return true;}catch(Exception e){return false;}}));assertEquals(1,f.stream().filter(x->{try{return x.get();}catch(Exception e){return false;}}).count());assertEquals("PASS",repo.verify(run).get("status"));}finally{pool.shutdownNow();}}
 @Test void hiddenTestsNeverLeakInputExpectedOrOutputToReport()throws Exception{var r=TestSupport.report("unit-1");String text=Json.text(r);assertFalse(text.contains("1 2 1 -2 2 0 -2"));assertFalse(text.contains("1000000000 1000000000"));assertTrue(text.contains("expectedHash"));}
 @Test void exportersProduceMachineReadableAndPrivateOutput()throws Exception{var r=TestSupport.report("unit-1");var e=new ReportExporter();assertEquals(r,Json.MAPPER.readValue(e.export(r,"json"),vn.edu.dlu.autograderx.domain.AssessmentReport.class));var sarif=Json.MAPPER.readTree(e.export(r,"sarif"));assertEquals("2.1.0",sarif.path("version").asText());String csv=e.export(r,"csv");assertTrue(csv.contains("score,maxScore\r\n"));assertTrue(e.export(r,"markdown").contains("correctness-only"));assertFalse(e.export(r,"markdown").contains("1 2 1 -2 2 0 -2"));}
}
