package vn.edu.dlu.autograderx.domain;
import java.util.*;
public record Rubric(String id,String version,double maxScore,Map<String,Double> weights,String missingPolicy,int roundingScale) {
 public Rubric {
  if(id==null||id.isBlank()||version==null||version.isBlank()||!Double.isFinite(maxScore)||maxScore<=0)throw new IllegalArgumentException("rubric.id/version/maxScore invalid");
  if(weights==null||weights.isEmpty())throw new IllegalArgumentException("rubric.weights required");
  weights=Collections.unmodifiableMap(new TreeMap<>(weights));
  if(weights.values().stream().anyMatch(x->x==null||!Double.isFinite(x)||x<0)||Math.abs(weights.values().stream().mapToDouble(Double::doubleValue).sum()-1)>1e-9)throw new IllegalArgumentException("rubric.weights must be nonnegative and sum to 1");
  if(!Set.of("EXCLUDE","BLOCK").contains(missingPolicy)||roundingScale<0||roundingScale>6)throw new IllegalArgumentException("rubric missingPolicy/roundingScale invalid");
 }
}
