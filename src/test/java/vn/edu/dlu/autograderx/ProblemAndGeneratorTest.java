package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.*;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.adapters.testing.*;
import vn.edu.dlu.autograderx.application.*;
import vn.edu.dlu.autograderx.domain.*;
class ProblemAndGeneratorTest {
 @TempDir Path temp;
 @Test void jsonAndYamlMatch()throws Exception{var a=TestSupport.problem();var b=new ProblemLoader().load(Path.of("problems/COUNT_DISTINCT.yaml"));assertEquals(a,b);ProblemLoader.requireApproved(a);}
 @Test void roundtripAndHashStable()throws Exception{var p=TestSupport.problem();assertEquals(p,Json.MAPPER.readValue(Json.bytes(p),ProblemSpecification.class));assertEquals(Hashes.of(Json.bytes(p)),Hashes.of(Json.bytes(p)));}
 @Test void wrongOracleExpectedRejected()throws Exception{var text=Files.readString(Path.of("problems/COUNT_DISTINCT.json")).replace("\"expected\": \"5\\n\"","\"expected\": \"0\\n\"");Path f=temp.resolve("p.json");Files.writeString(f,text);assertThrows(Exception.class,()->new ProblemLoader().load(f));}
 @Test void unapprovedSuiteRejected()throws Exception{var p=TestSupport.problem();var t=p.suite();var unapproved=new TestSuite(t.version(),"0".repeat(64),t.approvedBy(),t.tests());var q=new ProblemSpecification(p.schemaVersion(),p.id(),p.version(),p.language(),p.standard(),p.constraints(),p.limits(),unapproved,p.rubric(),p.oracle(),p.comparison(),0,0);assertThrows(Exception.class,()->ProblemLoader.requireApproved(q));}
 @Test void unsafeYamlTagRejected()throws Exception{Path f=temp.resolve("bad.yaml");Files.writeString(f,"!!javax.script.ScriptEngineManager []");assertThrows(Exception.class,()->new ProblemLoader().load(f));}
 @Test void yamlDuplicateFieldRejected()throws Exception{Path f=temp.resolve("bad.yaml");Files.writeString(f,"id: A\nid: B\n");assertThrows(Exception.class,()->new ProblemLoader().load(f));}
 @Test void unsupportedLanguageRejected()throws Exception{Path f=temp.resolve("bad.json");Files.writeString(f,Files.readString(Path.of("problems/COUNT_DISTINCT.json")).replace("\"C++\"","\"Python\""));assertThrows(Exception.class,()->new ProblemLoader().load(f));}
 @Test void constraintsRequireExactN(){var c=new ProblemSpecification.Constraints(0,10,-10,10);assertThrows(IllegalArgumentException.class,()->CountDistinct.parse("2\n1\n",c));assertThrows(IllegalArgumentException.class,()->CountDistinct.parse("1\n11\n",c));}
 @Test void oneThousandGeneratedCasesValidAndRepeatable()throws Exception{var p=TestSupport.problem();var g=new CountDistinctGenerator();var a=g.generate(p,20261108,1000);var b=g.generate(p,20261108,1000);assertEquals(1000,a.size());assertEquals(Hashes.of(Json.bytes(a)),Hashes.of(Json.bytes(b)));for(var t:a)assertEquals(t.expected(),CountDistinct.oracle(t.input(),p.constraints()));assertNotEquals(Hashes.of(Json.bytes(a)),Hashes.of(Json.bytes(g.generate(p,12,1000))));}
 @Test void metamorphicRelationsPreserveDistinctCount()throws Exception{var p=TestSupport.problem();var g=new CountDistinctGenerator();String input="7\n1 2 1 -2 2 0 -2\n";assertEquals(CountDistinct.oracle(input,p.constraints()),CountDistinct.oracle(g.permute(input,p.constraints(),123),p.constraints()));assertEquals(CountDistinct.oracle(input,p.constraints()),CountDistinct.oracle(g.duplicate(input,p.constraints()),p.constraints()));assertThrows(IllegalArgumentException.class,()->g.duplicate("0\n",p.constraints()));}
 @Test void shrinkRetainsFailureAndConstraint(){var c=new ProblemSpecification.Constraints(1,30,-10,10);String original="6\n1 2 7 3 4 5\n";var r=new ArrayShrinker().shrink(original,c,s->Arrays.stream(CountDistinct.parse(s,c)).anyMatch(x->x==7)?ArrayShrinker.Outcome.SAME_FAILURE:ArrayShrinker.Outcome.PASSED,100);assertTrue(r.reduced());assertArrayEquals(new long[]{7},CountDistinct.parse(r.input(),c));assertTrue(r.attempts()<=100);}
 @Test void flakyFailureCannotBeMinimized(){var c=new ProblemSpecification.Constraints(0,10,0,10);var r=new ArrayShrinker().shrink("2\n1 2\n",c,s->ArrayShrinker.Outcome.INCONCLUSIVE,10);assertEquals("INCONCLUSIVE",r.status());assertFalse(r.reduced());}
}
