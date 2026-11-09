package vn.edu.dlu.autograderx.application;
import java.util.*;
import java.math.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.GradingPolicy;
public final class RubricEngine implements GradingPolicy {
 public ScoreBreakdown score(Rubric r,Map<String,Double> observations,boolean infra){
  for(double v:observations.values())if(!Double.isFinite(v)||v<0||v>1)throw new IllegalArgumentException("criterion ratio outside [0,1]");
  double supported=r.weights().entrySet().stream().filter(e->observations.containsKey(e.getKey())).mapToDouble(Map.Entry::getValue).sum();
  boolean blocked=infra||supported<=0||("BLOCK".equals(r.missingPolicy())&&r.weights().entrySet().stream().anyMatch(e->e.getValue()>0&&!observations.containsKey(e.getKey())));
  List<ScoreBreakdown.Component> c=new ArrayList<>();double sum=0;
  for(var e:r.weights().entrySet()){
   Double v=observations.get(e.getKey());Double points=blocked||v==null?null:r.maxScore()*e.getValue()/supported*v;
   if(points!=null)sum+=points;c.add(new ScoreBreakdown.Component(e.getKey(),e.getValue(),v,points,blocked?"NOT_GRADED":v==null?"UNSUPPORTED":"OBSERVED"));
  }
  Double total=blocked?null:BigDecimal.valueOf(Math.min(r.maxScore(),sum)).setScale(r.roundingScale(),RoundingMode.HALF_UP).doubleValue();
  return new ScoreBreakdown(r.id(),r.version(),total,r.maxScore(),List.copyOf(c),blocked?"NOT_GRADED":supported<0.999999?"PARTIAL_EXCLUDED_UNSUPPORTED":"GRADED");
 }
}
