package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.*;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.application.*;
import vn.edu.dlu.autograderx.domain.*;
class ContractTest {
 @TempDir Path temp;
 @Test void trailingWhitespaceKeepsLeadingWhitespace(){assertTrue(OutputComparator.matches(" a  \r\n", " a\n","TRAILING",0,0));assertFalse(OutputComparator.matches(" a","a","TRAILING",0,0));}
 @Test void standaloneCrNormalizesToNewline(){assertTrue(OutputComparator.matches("a\rb", "a\nb","TRAILING",0,0));}
 @Test void floatRejectsNonfinite(){assertFalse(OutputComparator.matches("NaN","NaN","FLOAT",1e-6,1e-6));assertTrue(OutputComparator.matches("0.30000001","0.3","FLOAT",1e-6,1e-6));}
 @Test void invalidWeightsRejected(){assertThrows(IllegalArgumentException.class,()->new Rubric("r","1",10,Map.of("correctness",0.7),"EXCLUDE",2));}
 @Test void infraNeverReceivesZero(){var r=new Rubric("r","1",10,Map.of("correctness",1.0),"EXCLUDE",2);assertNull(new RubricEngine().score(r,Map.of(),true).total());}
 @Test void configuredWeightsAffectScore(){var a=new Rubric("r","1",10,Map.of("correctness",0.8,"style",0.2),"EXCLUDE",2);var b=new Rubric("r","2",10,Map.of("correctness",0.2,"style",0.8),"EXCLUDE",2);var obs=Map.of("correctness",1.0,"style",0.0);assertEquals(8,new RubricEngine().score(a,obs,false).total());assertEquals(2,new RubricEngine().score(b,obs,false).total());}
 @Test void unknownFieldsRejected()throws Exception{Path f=temp.resolve("p.json");Files.writeString(f,"{\"invented\":true}");assertThrows(Exception.class,()->new ProblemLoader().load(f));}
 @Test void domainHasNoInfrastructureImports()throws Exception{try(var s=Files.walk(Path.of("src/main/java/vn/edu/dlu/autograderx/domain"))){for(Path p:s.filter(x->x.toString().endsWith(".java")).toList()){String t=Files.readString(p);assertFalse(t.contains("import picocli")||t.contains("import com.fasterxml")||t.contains("import vn.edu.dlu.autograderx.adapters"),p.toString());}}}
}
