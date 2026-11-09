package vn.edu.dlu.autograderx.domain;
import java.util.*;
public record ProblemSpecification(int schemaVersion,String id,String version,String language,String standard,Constraints constraints,Limits limits,TestSuite suite,Rubric rubric,String oracle,String comparison,double absoluteEpsilon,double relativeEpsilon) {
 public ProblemSpecification {
  if(schemaVersion!=1)throw new IllegalArgumentException("schemaVersion unsupported (expected 1)");
  if(id==null||!id.matches("[A-Z][A-Z0-9_]{0,63}")||version==null||version.isBlank())throw new IllegalArgumentException("problem id/version required");
  if(!(("C++".equals(language)&&Set.of("c++17","c++20").contains(standard))||("C".equals(language)&&Set.of("c11","c17").contains(standard))))throw new IllegalArgumentException("language/standard unsupported");
  Objects.requireNonNull(constraints,"constraints");Objects.requireNonNull(limits,"limits");Objects.requireNonNull(suite,"suite");Objects.requireNonNull(rubric,"rubric");
  if(!Set.of("COUNT_DISTINCT_DUAL","APPROVED_OUTPUT").contains(oracle))throw new IllegalArgumentException("oracle unsupported");
  if(!Set.of("EXACT","TRAILING","FLOAT").contains(comparison)||!Double.isFinite(absoluteEpsilon)||!Double.isFinite(relativeEpsilon)||absoluteEpsilon<0||relativeEpsilon<0)throw new IllegalArgumentException("comparison/epsilon invalid");
 }
 public record Constraints(int minN,int maxN,long minValue,long maxValue) {
  public Constraints {if(minN<0||maxN<Math.max(1,minN)||maxN>100000||minValue>maxValue||minValue< -1000000000L||maxValue>1000000000L)throw new IllegalArgumentException("constraints invalid");}
 }
 public record Limits(long timeMs,long buildTimeMs,int memoryMb,int pids,int outputBytes,double cpus) {
  public Limits {if(timeMs<1||timeMs>60000||buildTimeMs<1||buildTimeMs>120000||memoryMb<32||memoryMb>4096||pids<1||pids>256||outputBytes<1||outputBytes>16000000||!Double.isFinite(cpus)||cpus<=0||cpus>8)throw new IllegalArgumentException("limits invalid");}
 }
}
