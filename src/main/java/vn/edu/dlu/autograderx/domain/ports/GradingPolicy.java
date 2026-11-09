package vn.edu.dlu.autograderx.domain.ports;
import java.util.Map;
import vn.edu.dlu.autograderx.domain.*;
public interface GradingPolicy {ScoreBreakdown score(Rubric rubric,Map<String,Double> observations,boolean infrastructureFailure);}
