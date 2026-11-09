package vn.edu.dlu.autograderx.cli;
import picocli.CommandLine.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.Callable;
import vn.edu.dlu.autograderx.adapters.archive.SafeArchive;
import vn.edu.dlu.autograderx.adapters.app.LocalAssessmentFacade;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.adapters.feedback.*;
import vn.edu.dlu.autograderx.adapters.sandbox.*;
import vn.edu.dlu.autograderx.adapters.testing.*;
import vn.edu.dlu.autograderx.application.*;
import vn.edu.dlu.autograderx.domain.*;
public final class ResearchCommands {
 private ResearchCommands(){}
 @Command(name="test",mixinStandardHelpOptions=true,subcommands={Generate.class,Select.class,Shrink.class},description="Research test generation and selection")public static class Test extends DataCommands.Group{}
 @Command(name="generate",mixinStandardHelpOptions=true)public static class Generate extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--problem",required=true) Path problem;@Option(names="--seed",defaultValue="20261108") long seed;@Option(names="--count",defaultValue="100") int count;@Option(names="--output",required=true) Path output;
  public Integer call()throws Exception{var p=new ProblemLoader().load(problem);var tests=new CountDistinctGenerator().generate(p,seed,count);var r=Map.of("schemaVersion",1,"generatorVersion",CountDistinctGenerator.VERSION,"seed",seed,"problemHash",Hashes.of(Json.bytes(p)),"testHash",Hashes.of(Json.bytes(tests)),"tests",tests,"approved",false,"oracle","two independent trusted Java implementations","status","RESEARCH_ONLY");writeNew(output,Json.text(r));emit(Map.of("status","RESEARCH_ONLY","count",tests.size(),"testHash",r.get("testHash"),"approved",false));return 0;}
 }
 @Command(name="select",mixinStandardHelpOptions=true,description="Diagnostic selector replay; matrix is declared input, not measured grading evidence")public static class Select extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--candidates",required=true) Path input;@Option(names="--strategy",defaultValue="cost-aware") String strategy;@Option(names="--budget",required=true) double budget;@Option(names="--seed",defaultValue="20261108") long seed;
  public Integer call()throws Exception{var candidates=List.of(Json.read(input,TestSelector.Candidate[].class));emit(Map.of("status","DIAGNOSTIC_REPLAY","inputHash",Hashes.file(input),"budget",budget,"seed",seed,"selected",new TestSelector().select(candidates,strategy,budget,seed),"measurement",false));return 0;}
 }
 @Command(name="shrink",mixinStandardHelpOptions=true,description="Shrinker library exists; secure CLI replay gate is pending")public static class Shrink extends AutoGraderCommand.Base implements Callable<Integer>{public Integer call()throws Exception{return unsupported("sandbox-backed failure shrink replay");}}
 @Command(name="mutation",mixinStandardHelpOptions=true,subcommands={MutationGenerate.class,MutationMatrix.class},description="Mutation capabilities and evidence status")public static class Mutation extends DataCommands.Group{}
 @Command(name="generate",mixinStandardHelpOptions=true)public static class MutationGenerate extends AutoGraderCommand.Base implements Callable<Integer>{public Integer call()throws Exception{return unsupported("Clang mutation generation and compiled-mutant classification");}}
 @Command(name="matrix",mixinStandardHelpOptions=true)public static class MutationMatrix extends AutoGraderCommand.Base implements Callable<Integer>{public Integer call()throws Exception{return unsupported("sandbox-backed kill matrix");}}
 @Command(name="analyze",mixinStandardHelpOptions=true,description="Experimental isolated Clang AST and CFG extraction")public static class Analyze extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--submission",required=true) Path archive;@Option(names="--problem",required=true) Path problem;
  public Integer call()throws Exception{var p=new ProblemLoader().load(problem);Path temp=Files.createTempDirectory("analysis-");try{Path source=new SafeArchive().extract(archive,temp.resolve("source"));try(var sandbox=new DockerSandbox(root().image)){var r=sandbox.analyze(source,p);emit(r);return r.get("status").equals("BLOCKED")?3:r.get("status").equals("UNSUPPORTED")?4:0;}}finally{SafeArchive.delete(temp);}}
 }
 @Command(name="feedback",mixinStandardHelpOptions=true,subcommands={GenerateFeedback.class,VerifyFeedback.class},description="Offline feedback grounded in execution evidence")public static class Feedback extends DataCommands.Group{}
 @Command(name="generate",mixinStandardHelpOptions=true)public static class GenerateFeedback extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--run",required=true) Path run;@Option(names="--provider",defaultValue="rules") String provider;@Option(names="--language",defaultValue="vi") String language;
  public Integer call()throws Exception{if(!provider.equals("rules"))return unsupported("optional AI provider");var r=new FileEvidenceRepository().loadVerified(run);var messages=new RuleFeedback().generate(r.tests(),language);var errors=new RuleFeedback().verify(messages,r.tests());emit(Map.of("status",errors.isEmpty()?"PASS":"FAIL","feedback",messages,"errors",errors));return errors.isEmpty()?0:5;}
 }
 @Command(name="verify",mixinStandardHelpOptions=true)public static class VerifyFeedback extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--run",required=true) Path run;@Parameters(index="0") Path file;
  public Integer call()throws Exception{var r=new FileEvidenceRepository().loadVerified(run);var claims=List.of(Json.read(file,AssessmentReport.Feedback[].class));var errors=new RuleFeedback().verify(claims,r.tests());emit(Map.of("status",errors.isEmpty()?"PASS":"FAIL","errors",errors));return errors.isEmpty()?0:5;}
 }
 @Command(name="reliability",mixinStandardHelpOptions=true,subcommands=Repeat.class,description="Repeat exact configurations; infrastructure errors remain separate")public static class Reliability extends DataCommands.Group{}
 @Command(name="run",mixinStandardHelpOptions=true)public static class Repeat extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--submission",required=true) Path archive;@Option(names="--problem",required=true) Path problem;@Option(names="--output",required=true) Path output;@Option(names="--repeats",defaultValue="3") int repeats;
  public Integer call()throws Exception{if(repeats<2||repeats>100)throw new IllegalArgumentException("repeats must be 2..100");var p=new ProblemLoader().load(problem);Files.createDirectories(output);List<AssessmentReport> runs=new ArrayList<>();for(int i=0;i<repeats;i++){var r=new LocalAssessmentFacade().grade(archive,p,output.resolve("repeat-"+i),root().image).report();runs.add(r);if(r.assessmentStatus()==Status.Assessment.NOT_GRADED)break;}long supported=runs.stream().filter(r->r.assessmentStatus()!=Status.Assessment.NOT_GRADED).count();boolean stable=supported==repeats&&runs.stream().map(AssessmentReport::assessmentStatus).distinct().count()==1;var summary=Map.of("status",supported<repeats?"BLOCKED":stable?"PASS":"INCONCLUSIVE","requestedRepeats",repeats,"supported",supported,"runs",runs,"sameVerdict",stable);Json.writeNew(output.resolve("reliability.json"),summary);emit(summary);return supported<repeats?3:stable?0:5;}
 }
 @Command(name="research",mixinStandardHelpOptions=true,subcommands={Reproduce.class,ResearchRun.class},description="Verify a reproduction manifest before secure replay")public static class Research extends DataCommands.Group{}
 @Command(name="run",mixinStandardHelpOptions=true)public static class ResearchRun extends AutoGraderCommand.Base implements Callable<Integer>{public Integer call()throws Exception{return unsupported("preregistered RQ1-RQ8 empirical benchmark");}}
 public record ReproductionManifest(int schemaVersion,String kind,String submission,String submissionHash,String problem,String problemHash,String image,String protocol,String protocolHash){}
 @Command(name="reproduce",mixinStandardHelpOptions=true)public static class Reproduce extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--manifest",required=true) Path manifest;@Option(names="--output",required=true) Path output;
  public Integer call()throws Exception{var m=Json.read(manifest,ReproductionManifest.class);if(m.schemaVersion()!=1||!"GRADE_REPLAY".equals(m.kind()))throw new IllegalArgumentException("reproduction schema/kind unsupported");Path root=manifest.toAbsolutePath().getParent().toRealPath();Path submission=resolve(root,m.submission()),problem=resolve(root,m.problem());if(!Hashes.file(submission).equals(m.submissionHash())||!Hashes.file(problem).equals(m.problemHash())||m.protocolHash()==null||!Hashes.file(resolve(root,m.protocol())).equals(m.protocolHash()))throw new IllegalArgumentException("reproduction hash mismatch");if(!DockerSandbox.pinned(m.image()))throw new IllegalArgumentException("reproduction image unpinned");var r=new LocalAssessmentFacade().grade(submission,new ProblemLoader().load(problem),output,m.image()).report();emit(r);return r.assessmentStatus()==Status.Assessment.NOT_GRADED?3:0;}
  private Path resolve(Path root,String relative)throws Exception{if(relative==null||Path.of(relative).isAbsolute())throw new IllegalArgumentException("reproduction path invalid");Path p=root.resolve(relative).normalize();if(!p.startsWith(root)||!p.toRealPath().startsWith(root))throw new IllegalArgumentException("reproduction traversal rejected");return p;}
 }
}
