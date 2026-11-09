package vn.edu.dlu.autograderx.cli;
import picocli.CommandLine.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.Callable;
import vn.edu.dlu.autograderx.adapters.data.*;
public final class DataCommands {
 private DataCommands(){}
 public abstract static class Group extends AutoGraderCommand.Base implements Runnable{public void run(){spec.commandLine().usage(spec.commandLine().getOut());}}
 @Command(name="problem",mixinStandardHelpOptions=true,subcommands={ValidateProblem.class,ListProblems.class},description="Problem schema validation and inventory")public static class Problem extends Group{}
 @Command(name="validate",mixinStandardHelpOptions=true)public static class ValidateProblem extends AutoGraderCommand.Base implements Callable<Integer>{
  @Parameters(index="0") Path file;
  public Integer call()throws Exception{var p=new ProblemLoader().load(file);String approval;try{ProblemLoader.requireApproved(p);approval="APPROVED";}catch(Exception e){approval="UNAPPROVED";}emit(Map.of("schemaVersion",1,"status","PASS","problemId",p.id(),"problemHash",Hashes.of(Json.bytes(p)),"suiteHash",ProblemLoader.suiteHash(p.suite()),"approval",approval));return 0;}
 }
 @Command(name="list",mixinStandardHelpOptions=true)public static class ListProblems extends AutoGraderCommand.Base implements Callable<Integer>{
  @Parameters(index="0",defaultValue="problems") Path directory;
  public Integer call()throws Exception{if(!Files.isDirectory(directory))throw new IllegalArgumentException("problem directory invalid");List<Object> rows=new ArrayList<>();try(var s=Files.list(directory)){for(Path f:s.filter(p->p.toString().matches(".*\\.(json|yaml|yml)$")).sorted().toList()){var p=new ProblemLoader().load(f);rows.add(Map.of("id",p.id(),"version",p.version()));}}emit(Map.of("schemaVersion",1,"problems",rows));return 0;}
 }
 @Command(name="dataset",mixinStandardHelpOptions=true,subcommands={ValidateDataset.class,ImportDataset.class,SplitDataset.class},description="Local dataset provenance, hash and split checks")public static class Dataset extends Group{}
 @Command(name="validate",mixinStandardHelpOptions=true)public static class ValidateDataset extends AutoGraderCommand.Base implements Callable<Integer>{
  @Parameters(index="0") Path manifest;
  public Integer call()throws Exception{var m=new DatasetRegistry().validate(manifest);emit(Map.of("status","PASS","datasetId",m.datasetId(),"entries",m.entries().size(),"manifestHash",Hashes.file(manifest)));return 0;}
 }
 @Command(name="import",mixinStandardHelpOptions=true)public static class ImportDataset extends AutoGraderCommand.Base implements Callable<Integer>{
  @Parameters(index="0") Path manifest;@Option(names="--output",required=true) Path output;
  public Integer call()throws Exception{new DatasetRegistry().importDataset(manifest,output);emit(Map.of("status","PASS","manifestHash",Hashes.file(output.resolve("manifest.json"))));return 0;}
 }
 @Command(name="split",mixinStandardHelpOptions=true)public static class SplitDataset extends AutoGraderCommand.Base implements Callable<Integer>{
  @Parameters(index="0") Path manifest;@Option(names="--seed",defaultValue="20261108") long seed;@Option(names="--output") Path output;
  public Integer call()throws Exception{var r=new DatasetRegistry().split(manifest,seed);if(output!=null)writeNew(output,Json.text(r));emit(r);return r.get("status").equals("PASS")?0:4;}
 }
 @Command(name="evidence",mixinStandardHelpOptions=true,subcommands={InspectEvidence.class,VerifyEvidence.class},description="Inspect and verify immutable run artifacts")public static class Evidence extends Group{}
 @Command(name="verify",mixinStandardHelpOptions=true)public static class VerifyEvidence extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--run",required=true) Path run;
  public Integer call()throws Exception{var r=new FileEvidenceRepository().verify(run);emit(r);return r.get("status").equals("PASS")?0:5;}
 }
 @Command(name="inspect",mixinStandardHelpOptions=true)public static class InspectEvidence extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--run",required=true) Path run;
  public Integer call()throws Exception{emit(new FileEvidenceRepository().loadVerified(run));return 0;}
 }
 @Command(name="report",mixinStandardHelpOptions=true,subcommands=ExportReport.class,description="Export a verified assessment")public static class Report extends Group{}
 @Command(name="export",mixinStandardHelpOptions=true)public static class ExportReport extends AutoGraderCommand.Base implements Callable<Integer>{
  @Option(names="--run",required=true) Path run;@Option(names={"-o","--output"}) Path output;
  public Integer call()throws Exception{var report=new FileEvidenceRepository().loadVerified(run);String text=new ReportExporter().export(report,root().format);if(output!=null)writeNew(output,text);else {spec.commandLine().getOut().print(text);spec.commandLine().getOut().flush();}return 0;}
 }
}
