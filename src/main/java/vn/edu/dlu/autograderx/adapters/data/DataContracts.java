package vn.edu.dlu.autograderx.adapters.data;
import java.nio.file.Path;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.EvidenceCodec;
public final class DataContracts implements EvidenceCodec {
 public String objectHash(Object data)throws Exception{return Hashes.of(Json.bytes(data));}
 public String textHash(String data){return Hashes.text(data);}
 public String treeHash(Path root)throws Exception{return Hashes.tree(root);}
 public String suiteHash(TestSuite suite)throws Exception{return ProblemLoader.suiteHash(suite);}
 public void requireApproved(ProblemSpecification p)throws Exception{ProblemLoader.requireApproved(p);}
}
