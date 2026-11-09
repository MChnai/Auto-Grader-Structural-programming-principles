package vn.edu.dlu.autograderx.domain.ports;
import java.util.List;
import vn.edu.dlu.autograderx.domain.*;
public interface FeedbackProvider {List<AssessmentReport.Feedback> generate(List<ExecutionEvidence> tests,String language);}
