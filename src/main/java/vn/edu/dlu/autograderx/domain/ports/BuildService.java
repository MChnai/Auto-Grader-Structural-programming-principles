package vn.edu.dlu.autograderx.domain.ports;
import java.nio.file.Path;
import vn.edu.dlu.autograderx.domain.*;
public interface BuildService {BuildEvidence build(Path source,ProblemSpecification problem,String sourceHash)throws Exception;}
