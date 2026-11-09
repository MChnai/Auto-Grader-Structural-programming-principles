package vn.edu.dlu.autograderx.adapters.ai;
import java.util.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.adapters.feedback.RuleFeedback;
/** Optional provider SPI. No network provider or API key is bundled. */
public final class VerifiedAiFeedback {
 public interface Provider {List<AssessmentReport.Feedback> propose(List<EvidenceSummary> evidence,int tokenBudget)throws Exception;}
 public record EvidenceSummary(String id,String verdict,String executionStatus){}
 public record Configuration(boolean allowExternalProcessing,String modelVersion,int tokenBudget){public Configuration{if(modelVersion==null||tokenBudget<1||tokenBudget>4096)throw new IllegalArgumentException("AI config invalid");}}
 public record Result(String status,List<AssessmentReport.Feedback> confirmed,List<String> rejected){}
 public Result generate(List<ExecutionEvidence> tests,String language,Configuration configuration,Provider provider){
  var rules=new RuleFeedback();var fallback=rules.generate(tests,language);
  if(provider==null||!configuration.allowExternalProcessing())return new Result("OFFLINE_RULES",fallback,List.of());
  try{var summaries=tests.stream().map(t->new EvidenceSummary(t.id(),t.assessmentStatus().name(),t.executionStatus().name())).toList();var proposed=provider.propose(summaries,configuration.tokenBudget());if(proposed==null||proposed.size()>tests.size()*2+10)return new Result("REJECTED_PROVIDER_OUTPUT",fallback,List.of("provider result exceeds claim budget"));
   List<AssessmentReport.Feedback> verified=new ArrayList<>();List<String> rejected=new ArrayList<>();for(var claim:proposed){var errors=rules.verify(List.of(claim),tests);if(errors.isEmpty())verified.add(claim);else rejected.addAll(errors);}return new Result("VERIFIED_TEMPLATES_ONLY",List.copyOf(verified),List.copyOf(rejected));
  }catch(Exception e){return new Result("OFFLINE_FALLBACK",fallback,List.of("provider failure: "+e.getClass().getSimpleName()));}
 }
}
