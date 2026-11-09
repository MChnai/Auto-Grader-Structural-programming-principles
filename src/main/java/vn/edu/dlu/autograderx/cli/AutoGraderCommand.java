package vn.edu.dlu.autograderx.cli;
import picocli.CommandLine;
import picocli.CommandLine.*;
import java.nio.file.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.Callable;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.adapters.sandbox.*;
@Command(name="autograder",mixinStandardHelpOptions=true,version="AutoGrader-X 2.0.0",description="CLI đánh giá C/C++ và lưu bằng chứng",subcommands={GradeCommand.class,CheckSimilarityCommand.class,DataCommands.Problem.class,DataCommands.Dataset.class,DataCommands.Evidence.class,DataCommands.Report.class,ResearchCommands.Test.class,ResearchCommands.Mutation.class,ResearchCommands.Analyze.class,ResearchCommands.Feedback.class,ResearchCommands.Reliability.class,ResearchCommands.Research.class,AutoGraderCommand.Doctor.class,AutoGraderCommand.Config.class})
public final class AutoGraderCommand implements Runnable {
 @Spec CommandLine.Model.CommandSpec spec;
 @Option(names="--image",scope=ScopeType.INHERIT,description="Local sandbox image ID sha256:... or repository@sha256:...") String image=System.getenv("AUTOGRADER_SANDBOX_IMAGE");
 @Option(names="--format",scope=ScopeType.INHERIT,defaultValue="json",description="Output format; report export also accepts markdown/csv/jsonl/sarif") String format;
 @Option(names="--quiet",scope=ScopeType.INHERIT,description="Suppress nonessential diagnostics") boolean quiet;
 @Option(names="--debug",scope=ScopeType.INHERIT,description="Print exception class to stderr (no source/test contents)") boolean debug;
 public void run(){spec.commandLine().usage(spec.commandLine().getOut());}
 public static CommandLine commandLine(){return new CommandLine(new AutoGraderCommand()).setExecutionExceptionHandler((ex,cmd,result)->{
  int code=ex instanceof InterruptedException?6:ex instanceof IllegalArgumentException?2:ex instanceof IOException?2:5;
  cmd.getErr().println("ERROR "+ex.getClass().getSimpleName()+": "+safe(ex.getMessage()));if(ex instanceof InterruptedException)Thread.currentThread().interrupt();return code;
 });}
 private static String safe(String s){if(s==null)return "operation failed";String clean=s.replaceAll("(?i)(api[_-]?key|token|password)\\s*[:=]\\s*\\S+","$1=[REDACTED]").replaceAll("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}","[REDACTED]").replaceAll("[\\r\\n]"," ");return clean.substring(0,Math.min(300,clean.length()));}
 public static void main(String[] args){System.exit(commandLine().execute(args));}
 public abstract static class Base {
  @Spec protected CommandLine.Model.CommandSpec spec;
  protected AutoGraderCommand root(){return (AutoGraderCommand)spec.root().userObject();}
  protected void emit(Object object)throws Exception{if(!root().format.equals("json"))throw new IllegalArgumentException("this command supports --format json");spec.commandLine().getOut().println(Json.text(object));}
  protected int unsupported(String feature)throws Exception{emit(Map.of("schemaVersion",1,"status","UNSUPPORTED","feature",feature,"reason","Capability is not verified in this version; see docs/feature-matrix.md"));return 4;}
  protected void writeNew(Path path,String text)throws Exception{Path p=path.toAbsolutePath();Files.createDirectories(p.getParent());Files.writeString(p,text,StandardOpenOption.CREATE_NEW);}
 }
 @Command(name="doctor",mixinStandardHelpOptions=true,description="Check actual Docker, cgroup, seccomp and pinned image availability")
 public static class Doctor extends Base implements Callable<Integer>{public Integer call()throws Exception{try(var s=new DockerSandbox(root().image)){var r=s.doctor();emit(r);return r.get("status").equals("PASS")?0:3;}}}
 @Command(name="config",mixinStandardHelpOptions=true,description="Inspect capability and sandbox requirements")
 public static class Config extends Base implements Callable<Integer>{public Integer call()throws Exception{emit(Map.of("version","2.0.0","sandboxRequired",true,"imagePinned",DockerSandbox.pinned(root().image),"capabilities",Map.of("problemEvidenceRubric","AVAILABLE","tokenSimilarity","EXPERIMENTAL","dockerGrading","EXPERIMENTAL","clangAnalysis","EXPERIMENTAL","COUNT_DISTINCT_Generator","EXPERIMENTAL","AST_CFG_Fusion","UNSUPPORTED","AIProvider","UNSUPPORTED","scientificRQ1_RQ8","NOT_EVALUATED")));return 0;}}
}
