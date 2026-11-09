package vn.edu.dlu.autograderx.application;
import java.nio.file.*;
import java.time.Instant;
import java.util.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.*;

public final class AssessmentService {
 private final BuildService builder;private final SandboxRunner runner;private final GradingPolicy policy;private final FeedbackProvider feedback;private final EvidenceCodec codec;
 public AssessmentService(BuildService builder,SandboxRunner runner,GradingPolicy policy,FeedbackProvider feedback,EvidenceCodec codec){this.builder=builder;this.runner=runner;this.policy=policy;this.feedback=feedback;this.codec=codec;}
 public AssessmentReport assess(String runId,Submission submission,Path source,ProblemSpecification p)throws Exception{
  codec.requireApproved(p);String problemHash=codec.objectHash(p);BuildEvidence b=builder.build(source,p,codec.treeHash(source));List<ExecutionEvidence> tests=new ArrayList<>();
  Status.Execution execution=b.executionStatus();Status.Assessment overall=Status.Assessment.NOT_GRADED;boolean infra=execution!=Status.Execution.COMPLETED&&execution!=Status.Execution.BUILD_FAILED;Map<String,Double> observations=new HashMap<>();
  if(execution==Status.Execution.BUILD_FAILED){overall=Status.Assessment.COMPILE_ERROR;observations.put("correctness",0.0);}
  if(execution==Status.Execution.COMPLETED){
   for(var t:p.suite().tests()){
    RunResult r=runner.run(b,t,p);Status.Assessment v=classify(r,t,p);
    if(v==Status.Assessment.NOT_GRADED){infra=true;execution=r.executionStatus();}
    tests.add(new ExecutionEvidence("test-"+t.id(),t.id(),r.executionStatus(),v,r.exitCode(),r.wallMs(),null,null,codec.textHash(t.input()),codec.textHash(t.expected()),codec.textHash(r.stdout()),codec.textHash(r.stderr()),b.imageDigest(),r.outputExceeded(),t.visibility(),r.reason()));
   }
   long accepted=tests.stream().filter(t->t.assessmentStatus()==Status.Assessment.ACCEPTED).count();observations.put("correctness",accepted/(double)tests.size());
   overall=infra?Status.Assessment.NOT_GRADED:tests.stream().filter(t->t.assessmentStatus()!=Status.Assessment.ACCEPTED).map(ExecutionEvidence::assessmentStatus).findFirst().orElse(Status.Assessment.ACCEPTED);
  }
  var messages=feedback.generate(tests,"vi");return new AssessmentReport(1,runId,Instant.now().toString(),p.id(),p.version(),submission.sha256(),problemHash,codec.suiteHash(p.suite()),b.imageDigest(),"GRADE",execution,overall,b,tests,policy.score(p.rubric(),observations,infra),messages,List.of("Wall clock includes Docker attach/start overhead; no arbitrary subtraction","CPU and peak RSS are unavailable and remain null","Only release profile is enabled; no memory-safety score is inferred","Hash integrity does not provide authenticity against a writer replacing the entire manifest"));
 }
 private Status.Assessment classify(RunResult r,TestSuite.Test t,ProblemSpecification p){
  if(r.executionStatus()==Status.Execution.INFRA_FAILURE||r.executionStatus()==Status.Execution.UNSUPPORTED||r.executionStatus()==Status.Execution.INCONCLUSIVE)return Status.Assessment.NOT_GRADED;
  if(r.outputExceeded())return Status.Assessment.OLE;if(Boolean.TRUE.equals(r.oomKilled()))return Status.Assessment.MLE;if(r.executionStatus()==Status.Execution.TIMED_OUT)return Status.Assessment.TLE;
  if(r.executionStatus()!=Status.Execution.COMPLETED||r.exitCode()==null)return Status.Assessment.NOT_GRADED;
  if(r.exitCode()!=0)return Status.Assessment.RUNTIME_ERROR;
  return OutputComparator.matches(r.stdout(),t.expected(),p.comparison(),p.absoluteEpsilon(),p.relativeEpsilon())?Status.Assessment.ACCEPTED:Status.Assessment.WRONG_ANSWER;
 }
}
