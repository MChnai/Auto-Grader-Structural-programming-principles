package vn.edu.dlu.autograderx.adapters.data;
import java.nio.file.*;
import java.io.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.application.CountDistinct;
import org.yaml.snakeyaml.*;
import org.yaml.snakeyaml.constructor.SafeConstructor;
public final class ProblemLoader {
 public ProblemSpecification load(Path path)throws IOException{
  if(!Files.isRegularFile(path)||Files.size(path)>2000000)throw new IOException("problem path/size invalid");
  try{ProblemSpecification p;
   if(path.toString().endsWith(".json"))p=Json.read(path,ProblemSpecification.class);
   else{LoaderOptions o=new LoaderOptions();o.setAllowDuplicateKeys(false);o.setMaxAliasesForCollections(0);o.setNestingDepthLimit(32);o.setCodePointLimit(2000000);Object obj=new Yaml(new SafeConstructor(o)).load(Files.readString(path));p=Json.MAPPER.convertValue(obj,ProblemSpecification.class);}
   CountDistinct.verify(p);return p;
  }catch(RuntimeException e){throw new IOException("problem validation: "+e.getMessage(),e);}
 }
 public static String suiteHash(TestSuite suite)throws IOException{return Hashes.of(Json.bytes(suite.tests()));}
 public static void requireApproved(ProblemSpecification p)throws IOException{var s=p.suite();if(s.approvedBy()==null||s.approvedBy().isBlank()||!suiteHash(s).equals(s.approvalHash()))throw new IOException("SUITE_NOT_APPROVED: freeze suite hash and approvedBy before grading");}
}
