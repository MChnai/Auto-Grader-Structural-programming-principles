package vn.edu.dlu.autograderx.domain.ports;
import java.nio.file.Path;
import vn.edu.dlu.autograderx.domain.*;
public interface EvidenceCodec {
 String objectHash(Object data)throws Exception;
 String textHash(String data);
 String treeHash(Path root)throws Exception;
 String suiteHash(TestSuite suite)throws Exception;
 void requireApproved(ProblemSpecification problem)throws Exception;
}
