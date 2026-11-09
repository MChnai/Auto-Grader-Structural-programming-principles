package vn.edu.dlu.autograderx.domain;
import java.util.*;
public record TestSuite(String version,String approvalHash,String approvedBy,List<Test> tests) {
 public TestSuite {
  if(version==null||version.isBlank()||tests==null||tests.isEmpty()||tests.size()>10000)throw new IllegalArgumentException("suite version/tests invalid");
  tests=List.copyOf(tests);
  if(tests.stream().map(Test::id).distinct().count()!=tests.size())throw new IllegalArgumentException("suite.tests duplicate id");
 }
 public record Test(String id,String input,String expected,String origin,String visibility) {
  public Test {
   if(id==null||!id.matches("[A-Za-z0-9_-]{1,64}")||input==null||expected==null||input.length()>2000000||expected.length()>2000000)throw new IllegalArgumentException("suite.test id/input/expected invalid");
   if(!Set.of("FIXED","GENERATED").contains(origin)||!Set.of("PUBLIC","SECRET").contains(visibility))throw new IllegalArgumentException("suite.test origin/visibility invalid");
  }
 }
}
