package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import vn.edu.dlu.autograderx.cli.AutoGraderCommand;
class CliTest {
 @Test void helpDoesNotNeedDocker(){var c=AutoGraderCommand.commandLine();c.setOut(new PrintWriter(new StringWriter()));assertEquals(0,c.execute("--help"));}
 @Test void missingGradeArgsIsUsageError(){var c=AutoGraderCommand.commandLine();c.setErr(new PrintWriter(new StringWriter()));assertEquals(2,c.execute("grade","run"));}
 @Test void oldAliasExists(){assertNotNull(AutoGraderCommand.commandLine().getSubcommands().get("check-plagiarism"));}
 @Test void versionIsStable(){StringWriter out=new StringWriter();var c=AutoGraderCommand.commandLine();c.setOut(new PrintWriter(out));assertEquals(0,c.execute("--version"));assertTrue(out.toString().contains("2.0.0"));}

 @Test void everyAdvertisedSubcommandHasWorkingHelp(){checkHelp(AutoGraderCommand.commandLine());}
 private void checkHelp(picocli.CommandLine command){StringWriter out=new StringWriter();command.setOut(new PrintWriter(out));command.setErr(new PrintWriter(new StringWriter()));assertEquals(0,command.execute("--help"));java.util.Set<picocli.CommandLine> children=new java.util.HashSet<>(command.getSubcommands().values());for(var c:children)checkHelp(c);}
 @Test void unavailableSandboxProducesEvidenceAndNullScore()throws Exception{java.nio.file.Path temp=java.nio.file.Files.createTempDirectory("cli-unit-");try{StringWriter out=new StringWriter(),err=new StringWriter();var cmd=AutoGraderCommand.commandLine();cmd.setOut(new PrintWriter(out));cmd.setErr(new PrintWriter(err));assertEquals(3,cmd.execute("--image","unpinned","grade","run","--submission","samples/ac.zip","--problem","problems/COUNT_DISTINCT.json","--output",temp.resolve("run").toString()));var r=vn.edu.dlu.autograderx.adapters.data.Json.MAPPER.readTree(out.toString());assertEquals("NOT_GRADED",r.path("assessmentStatus").asText());assertTrue(r.path("score").path("total").isNull());assertEquals("PASS",new vn.edu.dlu.autograderx.adapters.data.FileEvidenceRepository().verify(temp.resolve("run")).get("status"));assertTrue(err.toString().isBlank());}finally{vn.edu.dlu.autograderx.adapters.archive.SafeArchive.delete(temp);}}

 @Test void reportExportFlushesBufferedStdout()throws Exception{java.nio.file.Path temp=java.nio.file.Files.createTempDirectory("export-unit-");try{var repo=new vn.edu.dlu.autograderx.adapters.data.FileEvidenceRepository();repo.save(temp.resolve("run"),TestSupport.report("unit-export"),java.util.Map.of());ByteArrayOutputStream bytes=new ByteArrayOutputStream();var cmd=AutoGraderCommand.commandLine();cmd.setOut(new PrintWriter(new BufferedWriter(new OutputStreamWriter(bytes,java.nio.charset.StandardCharsets.UTF_8))));assertEquals(0,cmd.execute("report","export","--run",temp.resolve("run").toString(),"--format","json"));assertTrue(bytes.size()>0);assertEquals("unit-export",vn.edu.dlu.autograderx.adapters.data.Json.MAPPER.readTree(bytes.toByteArray()).path("runId").asText());}finally{vn.edu.dlu.autograderx.adapters.archive.SafeArchive.delete(temp);}}
}
