package vn.edu.dlu.autograderx.application;
import java.util.*;
import java.util.function.Function;
import vn.edu.dlu.autograderx.domain.ProblemSpecification;
public final class ArrayShrinker {
 public enum Outcome { SAME_FAILURE, PASSED, INCONCLUSIVE }
 public record Result(String input,int attempts,boolean reduced,String status){}
 public Result shrink(String original,ProblemSpecification.Constraints constraints,Function<String,Outcome> replay,int budget){
  if(budget<2||budget>10000)throw new IllegalArgumentException("shrink budget invalid");long[] best=CountDistinct.parse(original,constraints);int attempts=2;
  if(replay.apply(original)!=Outcome.SAME_FAILURE||replay.apply(original)!=Outcome.SAME_FAILURE)return new Result(original,attempts,false,"INCONCLUSIVE");
  for(int chunk=Math.max(1,best.length/2);chunk>=1;chunk/=2){boolean changed=true;while(changed&&attempts+2<=budget){changed=false;
   for(int from=0;from+chunk<=best.length&&attempts+2<=budget;from+=chunk){if(best.length-chunk<constraints.minN())continue;long[] candidate=new long[best.length-chunk];System.arraycopy(best,0,candidate,0,from);System.arraycopy(best,from+chunk,candidate,from,best.length-from-chunk);String input=CountDistinct.encode(candidate);attempts+=2;
    if(replay.apply(input)==Outcome.SAME_FAILURE&&replay.apply(input)==Outcome.SAME_FAILURE){best=candidate;changed=true;break;}}
  }}return new Result(CountDistinct.encode(best),attempts,best.length<CountDistinct.parse(original,constraints).length,"VERIFIED_WITHIN_BUDGET");
 }
}
