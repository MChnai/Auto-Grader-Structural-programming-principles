package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.*;
import vn.edu.dlu.autograderx.application.*;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.adapters.feedback.*;
class OrchestrationTest {
 @TempDir Path temp;
 AssessmentReport run(SandboxRunner runner)throws Exception{var builder=(BuildService)(source,p,hash)->new BuildEvidence("build",Status.Execution.COMPLETED,"UNIT_FAKE","sha256:"+"a".repeat(64),"release",hash,"",1,"UNIT_FAKE");return new AssessmentService(builder,runner,new RubricEngine(),new RuleFeedback(),new DataContracts()).assess("unit",new Submission("unit",Path.of("unit.zip"),"b".repeat(64)),temp,TestSupport.problem());}
 @Test void everyTestUsesInjectedSandboxRunner()throws Exception{AtomicInteger calls=new AtomicInteger();var r=run((b,t,p)->{calls.incrementAndGet();return new RunResult(Status.Execution.COMPLETED,0,t.expected(),"",false,false,151,"UNIT_FAKE");});assertEquals(TestSupport.problem().suite().tests().size(),calls.get());assertEquals(Status.Assessment.ACCEPTED,r.assessmentStatus());assertEquals(10.0,r.score().total());assertTrue(r.tests().stream().allMatch(t->t.wallMs()==151));}
 @Test void infraErrorNeverPenalizesStudent()throws Exception{var r=run((b,t,p)->new RunResult(Status.Execution.INFRA_FAILURE,null,"","",false,null,0,"DAEMON_OFF"));assertNull(r.score().total());assertEquals(Status.Assessment.NOT_GRADED,r.assessmentStatus());}
 @Test void timeoutMappedToTle()throws Exception{assertEquals(Status.Assessment.TLE,run((b,t,p)->new RunResult(Status.Execution.TIMED_OUT,137,"","",false,false,2000,"DEADLINE")).assessmentStatus());}
 @Test void oomRequiresEvidence()throws Exception{assertEquals(Status.Assessment.RUNTIME_ERROR,run((b,t,p)->new RunResult(Status.Execution.COMPLETED,137,"","",false,false,1,"EXIT")).assessmentStatus());assertEquals(Status.Assessment.MLE,run((b,t,p)->new RunResult(Status.Execution.RESOURCE_EXCEEDED,137,"","",false,true,1,"OOM_KILLED")).assessmentStatus());}
 @Test void overflowHasOwnVerdict()throws Exception{assertEquals(Status.Assessment.OLE,run((b,t,p)->new RunResult(Status.Execution.RESOURCE_EXCEEDED,137,"","",true,false,1,"OUTPUT_LIMIT")).assessmentStatus());}
 @Test void fabricatedFeedbackRejected()throws Exception{var r=TestSupport.report("unit");var rules=new RuleFeedback();var good=rules.generate(r.tests(),"vi");assertTrue(rules.verify(good,r.tests()).isEmpty());var bad=List.of(new AssessmentReport.Feedback("bad","OBSERVATION",r.tests().getFirst().id(),"ACCEPTED","Source line 999 divides by zero","vi"));assertFalse(rules.verify(bad,r.tests()).isEmpty());assertFalse(rules.verify(List.of(new AssessmentReport.Feedback("bad","OBSERVATION","invented","ACCEPTED","x","vi")),r.tests()).isEmpty());}
 @Test void missingCriteriaExcludedRatherThanAssumedCorrect(){var r=new Rubric("r","1",10,Map.of("correctness",0.8,"memory",0.2),"EXCLUDE",2);var score=new RubricEngine().score(r,Map.of("correctness",0.5),false);assertEquals(5,score.total());assertEquals("UNSUPPORTED",score.components().stream().filter(c->c.name().equals("memory")).findFirst().get().status());}
 @Test void strictMissingCriteriaBlocksScore(){var r=new Rubric("r","1",10,Map.of("correctness",0.8,"memory",0.2),"BLOCK",2);assertNull(new RubricEngine().score(r,Map.of("correctness",1.0),false).total());}
}
