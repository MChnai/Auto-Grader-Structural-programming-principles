package vn.edu.dlu.autograderx.adapters.testing;
import java.util.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.TestGenerator;
import vn.edu.dlu.autograderx.application.CountDistinct;
public final class CountDistinctGenerator implements TestGenerator {
 public static final String VERSION="count-distinct-generator-1";
 public List<TestSuite.Test> generate(ProblemSpecification p,long seed,int count){
  if(!p.id().equals("COUNT_DISTINCT")||!p.oracle().equals("COUNT_DISTINCT_DUAL"))throw new IllegalArgumentException("UNSUPPORTED: generator only supports COUNT_DISTINCT integer arrays");
  if(count<1||count>10000)throw new IllegalArgumentException("count must be 1..10000");
  var c=p.constraints();var random=new SplittableRandom(seed);List<TestSuite.Test> tests=new ArrayList<>();long bytes=0;
  for(int i=0;i<count;i++){
   int n=i==0?c.minN():i==1?c.maxN():c.minN()+random.nextInt(Math.min(c.maxN()-c.minN(),64)+1);long[] a=new long[n];
   for(int j=0;j<n;j++)a[j]=i==0?c.minValue():i==1?c.maxValue():i%4==0?c.minValue():random.nextLong(c.minValue(),c.maxValue()+1);
   String input=CountDistinct.encode(a);bytes+=input.length();if(bytes>64000000)throw new IllegalArgumentException("generation total byte quota exceeded");
   tests.add(new TestSuite.Test("generated-"+i,input,CountDistinct.oracle(input,c),"GENERATED","PUBLIC"));
  }return List.copyOf(tests);
 }
 public String permute(String input,ProblemSpecification.Constraints c,long seed){long[] a=CountDistinct.parse(input,c);var r=new SplittableRandom(seed);for(int i=a.length-1;i>0;i--){int j=r.nextInt(i+1);long v=a[i];a[i]=a[j];a[j]=v;}return CountDistinct.encode(a);}
 public String duplicate(String input,ProblemSpecification.Constraints c){long[] a=CountDistinct.parse(input,c);if(a.length==0||a.length>=c.maxN())throw new IllegalArgumentException("duplicate precondition: 0 < n < maxN");long[] b=Arrays.copyOf(a,a.length+1);b[a.length]=a[0];return CountDistinct.encode(b);}
}
