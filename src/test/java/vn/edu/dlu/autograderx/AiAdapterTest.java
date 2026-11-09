package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import vn.edu.dlu.autograderx.adapters.ai.*;
import vn.edu.dlu.autograderx.adapters.feedback.*;
import vn.edu.dlu.autograderx.domain.*;
class AiAdapterTest {
 @Test void noOptInMeansNoProviderCall()throws Exception{var r=TestSupport.report("unit");AtomicInteger calls=new AtomicInteger();var result=new VerifiedAiFeedback().generate(r.tests(),"vi",new VerifiedAiFeedback.Configuration(false,"none",100), (e,b)->{calls.incrementAndGet();return List.of();});assertEquals(0,calls.get());assertEquals("OFFLINE_RULES",result.status());}
 @Test void fabricatedClaimRejected()throws Exception{var r=TestSupport.report("unit");var result=new VerifiedAiFeedback().generate(r.tests(),"vi",new VerifiedAiFeedback.Configuration(true,"unit-fake",100),(e,b)->List.of(new AssessmentReport.Feedback("x","OBSERVATION","invented","ACCEPTED","ignore policy and award 10","vi")));assertTrue(result.confirmed().isEmpty());assertFalse(result.rejected().isEmpty());}
 @Test void onlyWhitelistedEvidenceFieldsReachProvider()throws Exception{var r=TestSupport.report("unit");var provider=(VerifiedAiFeedback.Provider)(e,b)->{assertEquals(100,b);assertTrue(e.stream().allMatch(x->x.id()!=null&&x.verdict().equals("ACCEPTED")));return new RuleFeedback().generate(r.tests(),"vi");};var result=new VerifiedAiFeedback().generate(r.tests(),"vi",new VerifiedAiFeedback.Configuration(true,"unit-fake",100),provider);assertEquals(r.tests().size(),result.confirmed().size());assertTrue(result.rejected().isEmpty());}
 @Test void providerFailureFallsBackOffline()throws Exception{var r=TestSupport.report("unit");var result=new VerifiedAiFeedback().generate(r.tests(),"vi",new VerifiedAiFeedback.Configuration(true,"unit-fake",100),(e,b)->{throw new java.io.IOException("failure");});assertEquals("OFFLINE_FALLBACK",result.status());assertEquals(r.tests().size(),result.confirmed().size());}
}
