package vn.edu.dlu.autograderx.adapters.feedback;
import java.util.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.FeedbackProvider;
public final class RuleFeedback implements FeedbackProvider {
 public List<AssessmentReport.Feedback> generate(List<ExecutionEvidence> tests,String language){
  if(!Set.of("vi","en").contains(language))throw new IllegalArgumentException("language must be vi/en");
  return tests.stream().map(t->new AssessmentReport.Feedback("feedback-"+t.id(),"OBSERVATION",t.id(),t.assessmentStatus().name(),message(t.assessmentStatus(),language),language)).toList();
 }
 private String message(Status.Assessment v,String lang){boolean vi=lang.equals("vi");return switch(v){
  case ACCEPTED->vi?"Đầu ra khớp testcase đã duyệt.":"Output matches the approved test.";
  case WRONG_ANSWER->vi?"Đầu ra khác kết quả mong đợi. Chưa đủ bằng chứng xác định nguyên nhân trong mã.":"Output differs from the expected result. The source cause is unconfirmed.";
  case TLE->vi?"Vượt thời hạn wall clock đã cấu hình.":"The configured wall deadline was exceeded.";
  case MLE->vi?"Docker xác nhận tiến trình bị OOM kill.":"Docker confirmed an OOM kill.";
  case OLE->vi?"Vượt giới hạn tổng byte stdout và stderr.":"The combined stdout and stderr byte limit was exceeded.";
  case RUNTIME_ERROR->vi?"Tiến trình kết thúc với exit code khác 0.":"The process exited with a nonzero code.";
  case COMPILE_ERROR->vi?"Trình biên dịch trả lỗi.":"The compiler reported a build error.";
  case SANITIZER_FINDING->vi?"Có phát hiện từ profile sanitizer được hỗ trợ.":"A supported sanitizer profile produced a finding.";
  case NOT_GRADED->vi?"Chưa chấm vì thiếu bằng chứng thực thi hợp lệ.":"Not graded because valid execution evidence is missing.";};}
 public List<String> verify(List<AssessmentReport.Feedback> claims,List<ExecutionEvidence> tests){var index=new HashMap<String,ExecutionEvidence>();tests.forEach(t->index.put(t.id(),t));List<String> errors=new ArrayList<>();for(var c:claims){var e=index.get(c.evidenceId());if(e==null||!e.assessmentStatus().name().equals(c.verdict())||!c.kind().equals("OBSERVATION")||!message(e.assessmentStatus(),c.language()).equals(c.message()))errors.add(c.id()+": unsupported or contradictory claim");}return errors;}
}
