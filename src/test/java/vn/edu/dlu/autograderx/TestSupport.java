package vn.edu.dlu.autograderx;
import java.nio.file.*;
import java.util.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.application.*;
final class TestSupport {
 static ProblemSpecification problem()throws Exception{return new ProblemLoader().load(Path.of("problems/COUNT_DISTINCT.json"));}
 static AssessmentReport report(String id)throws Exception{var p=problem();Path dir=Files.createTempDirectory("trusted-model-");try{var codec=new DataContracts();return new AssessmentService((src,pr,hash)->new BuildEvidence("build-1",Status.Execution.COMPLETED,"fake-artifact","sha256:"+"a".repeat(64),"release",hash,"",1,"UNIT_FAKE"),(b,t,pr)->new RunResult(Status.Execution.COMPLETED,0,t.expected(),"",false,false,1,"UNIT_FAKE"),new RubricEngine(),new vn.edu.dlu.autograderx.adapters.feedback.RuleFeedback(),codec).assess(id,new Submission("unit",Path.of("trusted.zip"),"b".repeat(64)),dir,p);}finally{Files.delete(dir);}}
}
