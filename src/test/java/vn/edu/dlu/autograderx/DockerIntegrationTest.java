package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import vn.edu.dlu.autograderx.adapters.app.*;
import vn.edu.dlu.autograderx.adapters.data.*;
@Tag("docker")
@EnabledIfEnvironmentVariable(named="AUTOGRADER_SANDBOX_IMAGE",matches="sha256:[a-f0-9]{64}")
class DockerIntegrationTest {
 @TempDir Path temp;
 @ParameterizedTest @CsvSource({"ac,ACCEPTED","multi,ACCEPTED","wa,WRONG_ANSWER","ce,COMPILE_ERROR","tle,TLE","re,RUNTIME_ERROR","ole,OLE"})
 void actualContainerGrade(String fixture,String expected)throws Exception{var result=new LocalAssessmentFacade().grade(Path.of("samples/"+fixture+".zip"),TestSupport.problem(),temp.resolve(fixture),System.getenv("AUTOGRADER_SANDBOX_IMAGE"));assertEquals(expected,result.report().assessmentStatus().name());assertEquals("PASS",new FileEvidenceRepository().verify(result.directory()).get("status"));}
}
