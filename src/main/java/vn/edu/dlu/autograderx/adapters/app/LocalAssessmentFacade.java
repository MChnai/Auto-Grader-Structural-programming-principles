package vn.edu.dlu.autograderx.adapters.app;
import java.nio.file.*;
import java.util.*;
import java.io.*;
import vn.edu.dlu.autograderx.adapters.archive.SafeArchive;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.adapters.sandbox.DockerSandbox;
import vn.edu.dlu.autograderx.adapters.feedback.RuleFeedback;
import vn.edu.dlu.autograderx.application.*;
import vn.edu.dlu.autograderx.domain.*;
public final class LocalAssessmentFacade {
 public record Result(Path directory,AssessmentReport report){}
 public Result grade(Path archive,ProblemSpecification problem,Path output,String image)throws Exception{
  if(!Files.isRegularFile(archive,LinkOption.NOFOLLOW_LINKS))throw new IllegalArgumentException("submission must be a regular ZIP");
  if(Files.exists(output,LinkOption.NOFOLLOW_LINKS))throw new IllegalArgumentException("output run directory already exists");
  ProblemLoader.requireApproved(problem);String archiveHash=Hashes.file(archive),runId="run-"+UUID.randomUUID();Path workspace=Files.createTempDirectory("autograder-");
  AssessmentReport report=null;Exception failure=null;
  try{Path source=new SafeArchive().extract(archive,workspace.resolve("source"));var submission=new Submission("anonymous",archive,archiveHash);
   try(var sandbox=new DockerSandbox(image)){report=new AssessmentService(sandbox,sandbox,new RubricEngine(),new RuleFeedback(),new DataContracts()).assess(runId,submission,source,problem);}
  }catch(Exception e){failure=e;if(e instanceof InterruptedException)Thread.interrupted();}
  finally{try{SafeArchive.delete(workspace);}catch(Exception e){failure=e;}}
  if(failure!=null){String reason=failure instanceof InterruptedException?"CANCELLED":"PIPELINE_OR_CLEANUP_ERROR: "+failure.getClass().getSimpleName();BuildEvidence b=report==null?new BuildEvidence("build-not-completed",Status.Execution.INFRA_FAILURE,null,null,"release",null,"",0,reason):report.build();List<ExecutionEvidence> observed=report==null?List.of():report.tests();report=new AssessmentReport(1,runId,java.time.Instant.now().toString(),problem.id(),problem.version(),archiveHash,Hashes.of(Json.bytes(problem)),ProblemLoader.suiteHash(problem.suite()),b.imageDigest(),"GRADE",Status.Execution.INFRA_FAILURE,Status.Assessment.NOT_GRADED,b,observed,new RubricEngine().score(problem.rubric(),Map.of(),true),List.of(),List.of(reason,"No student penalty is applied on pipeline or cleanup failure"));}
  Map<String,Object> provenance=new TreeMap<>();provenance.put("schemaVersion",1);provenance.put("applicationVersion","2.0.0");provenance.put("javaVersion",System.getProperty("java.version"));provenance.put("os",System.getProperty("os.name"));provenance.put("architecture",System.getProperty("os.arch"));provenance.put("imageRequested",image==null?"UNSET":image);provenance.put("problemHash",report.problemHash());provenance.put("submissionHash",archiveHash);provenance.put("profile","release");provenance.put("tests",problem.suite().tests().stream().map(t->Map.of("id",t.id(),"inputHash",Hashes.text(t.input()),"expectedHash",Hashes.text(t.expected()),"origin",t.origin(),"visibility",t.visibility())).toList());
  new FileEvidenceRepository().save(output,report,provenance);if(failure instanceof InterruptedException){Thread.currentThread().interrupt();throw new InterruptedException("grading cancelled; evidence preserved");}return new Result(output,report);
 }
 public ProblemSpecification legacyProblem(Path testsDir,double maxScore)throws Exception{
  if(!Files.isDirectory(testsDir))throw new IllegalArgumentException("testcases directory invalid");List<TestSuite.Test> tests=new ArrayList<>();
  try(var s=Files.list(testsDir)){for(Path input:s.filter(p->p.toString().endsWith(".in")).sorted().toList()){String base=input.getFileName().toString().replaceFirst("\\.in$","");Path expected=testsDir.resolve(base+".out");if(!Files.isRegularFile(expected)||Files.isSymbolicLink(input)||Files.isSymbolicLink(expected)||Files.size(input)>2000000||Files.size(expected)>2000000)throw new IllegalArgumentException("test input/expected missing or oversized");tests.add(new TestSuite.Test("legacy-"+tests.size(),Files.readString(input),Files.readString(expected),"FIXED","SECRET"));}}
  var draft=new TestSuite("legacy-import-v1",null,"CLI_FIXED_SUITE_IMPORT",tests);var suite=new TestSuite(draft.version(),ProblemLoader.suiteHash(draft),draft.approvedBy(),tests);
  return new ProblemSpecification(1,"LEGACY_FIXED","1","C++","c++17",new ProblemSpecification.Constraints(0,100000,-1000000000,1000000000),new ProblemSpecification.Limits(2000,30000,256,32,1000000,1),suite,new Rubric("correctness-only","1",maxScore,Map.of("correctness",1.0),"EXCLUDE",2),"APPROVED_OUTPUT","TRAILING",0,0);
 }
 public Map<String,String> readSources(Path archive)throws Exception{Path workspace=Files.createTempDirectory("similarity-");try{Path source=new SafeArchive().extract(archive,workspace.resolve("source"));var files=new TreeMap<String,String>();try(var s=Files.walk(source)){for(Path p:s.filter(Files::isRegularFile).filter(p->p.toString().matches(".*\\.(c|cpp|cc|cxx|h|hpp)$")).sorted().toList())files.put(source.relativize(p).toString().replace('\\','/'),Files.readString(p));}if(files.isEmpty())throw new IllegalArgumentException("no supported source files");return files;}finally{SafeArchive.delete(workspace);}}
}
