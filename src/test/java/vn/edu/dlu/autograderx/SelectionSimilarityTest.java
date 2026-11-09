package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import vn.edu.dlu.autograderx.application.*;
import vn.edu.dlu.autograderx.adapters.similarity.*;
class SelectionSimilarityTest {
 @Test void costAwareChoiceAndBudget(){var options=List.of(new TestSelector.Candidate("a",5,Set.of("m1","m2"),false),new TestSelector.Candidate("b",1,Set.of("m1"),true),new TestSelector.Candidate("c",2,Set.of("m2","m3"),false));var picked=new TestSelector().select(options,"cost-aware",3,1);assertEquals(List.of("b","c"),picked.stream().map(TestSelector.Choice::id).toList());assertTrue(picked.stream().mapToDouble(TestSelector.Choice::cost).sum()<=3);}
 @Test void randomRepeatableAndInvalidCostsRejected(){var list=List.of(new TestSelector.Candidate("a",1,Set.of(),false),new TestSelector.Candidate("b",1,Set.of(),true));var selector=new TestSelector();assertEquals(selector.select(list,"random",2,10),selector.select(list,"random",2,10));assertThrows(IllegalArgumentException.class,()->new TestSelector.Candidate("x",Double.NaN,Set.of(),false));}
 @Test void adaptiveUpdatesOnlyDispatchedArm(){var s=new AdaptiveSelector();var arms=List.of(new AdaptiveSelector.Arm("a","boundary",1),new AdaptiveSelector.Arm("b","random",1));assertThrows(IllegalArgumentException.class,()->s.observe("x",true));String first=s.next(arms,2).get().id();s.observe(first,true);assertNotEquals(first,s.next(arms,1).get().id());}
 @Test void multilineCommentsAndStringsTokenizedSeparately(){var a=new TokenSimilarity();var tokens=a.tokenize("int main(){/* multiple\n lines */ const char* url=\"https://a/b\";return 0;}");assertEquals(1,tokens.stream().filter(t->t.value().equals("STR")).count());assertTrue(tokens.stream().anyMatch(t->t.value().equals("return")));}
 @Test void renameAndFormattingHaveSameFingerprints(){var a=new TokenSimilarity();var result=a.compare("int f(int count){return count+1;}","/* c */ int g(int size) { return size + 1; }");assertEquals(1.0,result.get("tokenScore"));assertNull(result.get("astScore"));assertNotNull(result.get("matchesLeft"));}
 @Test void rawStringAndShortCodeHandled(){var a=new TokenSimilarity();assertEquals(1,a.tokenize("R\"tag(// not a comment)tag\"").size());var r=a.compare("x;","y;");assertEquals("UNSUPPORTED",r.get("status"));assertNull(r.get("tokenScore"));}
 @Test void fingerprintLocationsPointToActualCode(){String text="\nint main(){int x=1;return x;}";var fps=new TokenSimilarity().fingerprints("unit.cpp",text);assertFalse(fps.isEmpty());for(var f:fps){assertTrue(f.start()>=0&&f.end()<=text.length());assertEquals("unit.cpp",f.file());assertTrue(f.line()>=2);}}
}
