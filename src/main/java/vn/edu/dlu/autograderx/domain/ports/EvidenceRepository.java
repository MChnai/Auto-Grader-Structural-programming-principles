package vn.edu.dlu.autograderx.domain.ports;
import java.nio.file.Path;
import java.util.Map;
import vn.edu.dlu.autograderx.domain.*;
public interface EvidenceRepository {Path save(Path destination,AssessmentReport report,Map<String,Object> provenance)throws Exception;Map<String,Object> verify(Path run)throws Exception;}
