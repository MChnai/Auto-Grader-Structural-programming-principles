package vn.edu.dlu.autograderx.application;
import java.util.*;
public final class TestSelector {
 public record Candidate(String id,double cost,Set<String> kills,boolean boundary) {
  public Candidate{if(id==null||id.isBlank()||!Double.isFinite(cost)||cost<=0||kills==null)throw new IllegalArgumentException("candidate invalid");kills=Set.copyOf(kills);}
 }
 public record Choice(String id,double cost,int marginalKills,String reason){}
 public List<Choice> select(List<Candidate> candidates,String strategy,double budget,long seed){
  if(!Double.isFinite(budget)||budget<0||!Set.of("fixed","random","boundary-first","greedy","cost-aware").contains(strategy))throw new IllegalArgumentException("selector strategy/budget invalid");
  if(candidates.stream().map(Candidate::id).distinct().count()!=candidates.size())throw new IllegalArgumentException("duplicate candidate id");
  var remaining=new ArrayList<>(candidates.stream().sorted(Comparator.comparing(Candidate::id)).toList());if(strategy.equals("random"))Collections.shuffle(remaining,new Random(seed));
  if(strategy.equals("boundary-first"))remaining.sort(Comparator.comparing(Candidate::boundary).reversed().thenComparing(Candidate::id));
  List<Choice> result=new ArrayList<>();Set<String> covered=new HashSet<>();double used=0;
  while(!remaining.isEmpty()){
   var affordable=new ArrayList<Candidate>();for(var c:remaining)if(c.cost()<=budget-used)affordable.add(c);if(affordable.isEmpty())break;
   Candidate next=affordable.getFirst();if(strategy.equals("greedy")||strategy.equals("cost-aware")){
    double best=-1;for(var c:affordable){double gain=c.kills().stream().filter(x->!covered.contains(x)).count();double utility=strategy.equals("cost-aware")?gain/c.cost():gain;if(utility>best){best=utility;next=c;}}
   }
   int gain=(int)next.kills().stream().filter(x->!covered.contains(x)).count();used+=next.cost();covered.addAll(next.kills());remaining.remove(next);result.add(new Choice(next.id(),next.cost(),gain,strategy));
  }return List.copyOf(result);
 }
}
