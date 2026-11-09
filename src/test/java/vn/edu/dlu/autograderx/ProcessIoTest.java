package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import vn.edu.dlu.autograderx.adapters.sandbox.*;
class ProcessIoTest {
 List<String> command(String action){return List.of(Path.of(System.getProperty("java.home"),"bin","java").toString(),"-cp",System.getProperty("java.class.path"),IoFixture.class.getName(),action);}
 @Test void closesEmptyInputForEofReaders()throws Exception{var r=new ProcessIo().run(command("eof"),new byte[0],Duration.ofSeconds(4),1000,()->{});assertFalse(r.timedOut());assertEquals("0",r.stdout());assertEquals(0,r.exitCode());}
 @Test void drainsStdoutAndStderrConcurrently()throws Exception{var r=new ProcessIo().run(command("large"),new byte[0],Duration.ofSeconds(8),500000,()->{});assertFalse(r.timedOut());assertFalse(r.outputExceeded());assertEquals(160000,r.stdout().length());assertEquals(160000,r.stderr().length());}
 @Test void outputIsBoundedAndTerminated()throws Exception{var r=new ProcessIo().run(command("large"),new byte[0],Duration.ofSeconds(8),4096,()->{});assertTrue(r.outputExceeded());assertTrue(r.stdout().getBytes(java.nio.charset.StandardCharsets.UTF_8).length+r.stderr().getBytes(java.nio.charset.StandardCharsets.UTF_8).length<=4096);}
 @Test void timeoutKillsProcessAndBlockedStdinWriter()throws Exception{long start=System.nanoTime();var r=new ProcessIo().run(command("wait"),new byte[2000000],Duration.ofMillis(800),1000,()->{});assertTrue(r.timedOut());assertTrue(Duration.ofNanos(System.nanoTime()-start).toSeconds()<6);long pid=Long.parseLong(r.stdout().strip());assertFalse(ProcessHandle.of(pid).map(ProcessHandle::isAlive).orElse(false));}
 @Test void securityArgumentsHaveRequiredLimits()throws Exception{var args=DockerSandbox.securityArguments(TestSupport.problem().limits(),false);assertTrue(args.contains("--network=none"));assertTrue(args.contains("--cap-drop=ALL"));assertTrue(args.contains("--read-only"));assertTrue(args.contains("--user=10001:10001"));assertTrue(args.stream().anyMatch(x->x.startsWith("--memory=")));assertTrue(args.stream().anyMatch(x->x.startsWith("--pids-limit=")));assertFalse(args.contains("--privileged"));}
 @Test void unpinnedImageCannotGradeEvenWhenDockerExists()throws Exception{try(var s=new DockerSandbox("gcc:latest")){var b=s.build(Path.of("samples/fixtures/ac"),TestSupport.problem(),"a".repeat(64));assertEquals(vn.edu.dlu.autograderx.domain.Status.Execution.INFRA_FAILURE,b.executionStatus());assertNull(b.artifact());}}
}
