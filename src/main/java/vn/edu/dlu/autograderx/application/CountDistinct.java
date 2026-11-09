package vn.edu.dlu.autograderx.application;
import java.util.*;
import vn.edu.dlu.autograderx.domain.*;
public final class CountDistinct {
 private CountDistinct(){}
 public static long[] parse(String input,ProblemSpecification.Constraints c){
  String text=input.strip();if(text.isEmpty())throw new IllegalArgumentException("input.n missing");String[] t=text.split("\\s+");int n;
  try{n=Integer.parseInt(t[0]);}catch(NumberFormatException e){throw new IllegalArgumentException("input.n invalid");}
  if(n<c.minN()||n>c.maxN()||t.length!=n+1)throw new IllegalArgumentException("input.n count/constraints mismatch");
  long[] a=new long[n];for(int i=0;i<n;i++){a[i]=Long.parseLong(t[i+1]);if(a[i]<c.minValue()||a[i]>c.maxValue())throw new IllegalArgumentException("input value out of range");}return a;
 }
 public static String encode(long[] a){return a.length+"\n"+String.join(" ",Arrays.stream(a).mapToObj(Long::toString).toList())+"\n";}
 public static String oracle(String input,ProblemSpecification.Constraints c){long[] a=parse(input,c);Set<Long> set=new HashSet<>();for(long v:a)set.add(v);long[] sorted=a.clone();Arrays.sort(sorted);int count=0;for(int i=0;i<sorted.length;i++)if(i==0||sorted[i]!=sorted[i-1])count++;if(count!=set.size())throw new IllegalStateException("ORACLE_ERROR");return count+"\n";}
 public static void verify(ProblemSpecification p){if(!p.oracle().equals("COUNT_DISTINCT_DUAL"))return;for(var t:p.suite().tests())if(!OutputComparator.matches(oracle(t.input(),p.constraints()),t.expected(),p.comparison(),p.absoluteEpsilon(),p.relativeEpsilon()))throw new IllegalArgumentException("ORACLE_ERROR at suite.tests."+t.id());}
}
