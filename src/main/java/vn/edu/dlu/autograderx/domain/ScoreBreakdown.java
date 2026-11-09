package vn.edu.dlu.autograderx.domain;
import java.util.*;
public record ScoreBreakdown(String rubricId,String rubricVersion,Double total,double maxScore,List<Component> components,String decision) {
 public record Component(String name,double weight,Double observedRatio,Double points,String status){}
}
