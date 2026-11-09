package vn.edu.dlu.autograderx.cli;
import picocli.CommandLine.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import vn.edu.dlu.autograderx.adapters.app.LocalAssessmentFacade;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.domain.*;
@Command(name="grade",mixinStandardHelpOptions=true,description="Secure grading; legacy grade ZIP -t DIR is supported",subcommands={GradeCommand.Run.class,GradeCommand.Explain.class,GradeCommand.Replay.class,GradeCommand.Compare.class,GradeCommand.Batch.class})
public class GradeCommand extends AutoGraderCommand.Base implements Callable<Integer> {
 public static class Options {
  @Parameters(index="0",arity="0..1",description="Legacy ZIP path") Path legacyZip;
  @Option(names="--submission",description="Submission ZIP") Path archive;
  @Option(names="--problem",description="Versioned YAML/JSON problem") Path problem;
  @Option(names={"-t","--testcases"},description="Legacy fixed .in/.out suite") Path tests;
  @Option(names={"-s","--max-score"},defaultValue="10") double maxScore;
  @Option(names={"-o","--output"},description="New evidence directory; must not exist") Path output;
  @Option(names="--use-docker",description="Compatibility option; Docker is always mandatory") boolean useDocker;
 }
 @Mixin Options options;
 public Integer call()throws Exception{return perform(this,options);}
 static int perform(AutoGraderCommand.Base cmd,Options o)throws Exception{
  Path archive=o.archive!=null?o.archive:o.legacyZip;if(archive==null||o.archive!=null&&o.legacyZip!=null||o.problem==null&&o.tests==null||o.problem!=null&&o.tests!=null)throw new IllegalArgumentException("provide --submission ZIP and --problem FILE, or grade ZIP -t DIR");
  var facade=new LocalAssessmentFacade();ProblemSpecification p=o.problem!=null?new ProblemLoader().load(o.problem):facade.legacyProblem(o.tests,o.maxScore);Path output=o.output==null?Path.of("workspace/runs/run-"+UUID.randomUUID()):o.output;
  var result=facade.grade(archive,p,output,cmd.root().image);cmd.emit(result.report());return result.report().assessmentStatus()==Status.Assessment.NOT_GRADED?3:0;
 }
 @Command(name="run",mixinStandardHelpOptions=true,description="Grade a ZIP against an approved problem")
 public static class Run extends AutoGraderCommand.Base implements Callable<Integer> { @Mixin Options options;public Integer call()throws Exception{return perform(this,options);} }
 @Command(name="explain",mixinStandardHelpOptions=true,description="Read a verified score breakdown")
 public static class Explain extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--run",required=true) Path run;
  public Integer call()throws Exception{emit(new FileEvidenceRepository().loadVerified(run).score());return 0;}
 }
 @Command(name="replay",mixinStandardHelpOptions=true,description="Replay with matched source, problem and image; create a new run")
 public static class Replay extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--run",required=true) Path run;@Option(names="--submission",required=true) Path archive;@Option(names="--problem",required=true) Path problem;@Option(names="--output",required=true) Path output;
  public Integer call()throws Exception{var previous=new FileEvidenceRepository().loadVerified(run);var p=new ProblemLoader().load(problem);if(!previous.submissionHash().equals(Hashes.file(archive))||!previous.problemHash().equals(Hashes.of(Json.bytes(p))))throw new IllegalArgumentException("REPLAY_SOURCE_OR_PROBLEM_DRIFT");if(previous.imageDigest()==null||root().image==null||!(root().image.equals(previous.imageDigest())))throw new IllegalArgumentException("replay requires --image with exact previous image ID");var result=new LocalAssessmentFacade().grade(archive,p,output,root().image);emit(Map.of("originalRun",previous.runId(),"newRun",result.report(),"sameCorrectnessVerdict",previous.assessmentStatus()==result.report().assessmentStatus()));return result.report().assessmentStatus()==Status.Assessment.NOT_GRADED?3:0;}
 }
 @Command(name="compare",mixinStandardHelpOptions=true,description="Compare verified runs and identify configuration drift")
 public static class Compare extends AutoGraderCommand.Base implements Callable<Integer>{
  @Parameters(index="0") Path left;@Parameters(index="1") Path right;
  public Integer call()throws Exception{var repo=new FileEvidenceRepository();var a=repo.loadVerified(left);var b=repo.loadVerified(right);emit(Map.of("sameProblem",a.problemHash().equals(b.problemHash()),"sameSubmission",a.submissionHash().equals(b.submissionHash()),"sameSuite",a.suiteHash().equals(b.suiteHash()),"sameImage",Objects.equals(a.imageDigest(),b.imageDigest()),"sameRubric",a.score().rubricId().equals(b.score().rubricId())&&a.score().rubricVersion().equals(b.score().rubricVersion()),"leftScore",a.score(),"rightScore",b.score(),"sameAssessment",a.assessmentStatus()==b.assessmentStatus()));return 0;}
 }
 @Command(name="batch",mixinStandardHelpOptions=true,description="Bounded batch with per-submission evidence and verified resume")
 public static class Batch extends AutoGraderCommand.Base implements Callable<Integer>{
  @Parameters(arity="1..*") List<Path> archives;@Option(names="--problem",required=true) Path problem;@Option(names="--output",required=true) Path output;@Option(names="--workers",defaultValue="1") int workers;@Option(names="--resume") boolean resume;
  public Integer call()throws Exception{var p=new ProblemLoader().load(problem);var result=new vn.edu.dlu.autograderx.adapters.app.LocalBatchFacade().run(archives,p,output,workers,resume,root().image);emit(result);@SuppressWarnings("unchecked") var rows=(List<Map<String,Object>>)result.get("results");return rows.stream().anyMatch(r->Set.of("INFRA_FAILURE","NOT_GRADED").contains(String.valueOf(r.get("status"))))?3:0;}
 }
}
