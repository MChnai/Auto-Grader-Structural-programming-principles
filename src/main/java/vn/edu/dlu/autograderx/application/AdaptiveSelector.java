package vn.edu.dlu.autograderx.application;
import java.util.*;
/** Online posterior updates; never consumes held-out fault labels. Experimental policy. */
public final class AdaptiveSelector {
 public record Arm(String id,String family,double cost) {public Arm{if(id==null||family==null||!Double.isFinite(cost)||cost<=0)throw new IllegalArgumentException("arm invalid");}}
 private final Map<String,double[]> posterior=new HashMap<>();private final Set<String> observed=new HashSet<>();private final Map<String,Arm> pending=new HashMap<>();
 public Optional<Arm> next(List<Arm> arms,double remainingBudget){
  if(arms.stream().map(Arm::id).distinct().count()!=arms.size())throw new IllegalArgumentException("duplicate arm id");
  return arms.stream().filter(a->!observed.contains(a.id())&&!pending.containsKey(a.id())&&a.cost()<=remainingBudget).sorted(Comparator.<Arm>comparingDouble(a->{double[] s=posterior.getOrDefault(a.family(),new double[]{1,1});return -(s[0]/(s[0]+s[1])+1.0/Math.sqrt(s[0]+s[1]))/a.cost();}).thenComparing(Arm::id)).findFirst().map(a->{pending.put(a.id(),a);return a;});
 }
 public void observe(String armId,Boolean detectedFailure){Arm a=pending.remove(armId);if(a==null)throw new IllegalArgumentException("arm was not dispatched");observed.add(armId);if(detectedFailure==null)return;double[] s=posterior.computeIfAbsent(a.family(),x->new double[]{1,1});s[detectedFailure?0:1]++;}
}
