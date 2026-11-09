package vn.edu.dlu.autograderx.domain.ports;
import vn.edu.dlu.autograderx.domain.*;
public interface SandboxRunner {RunResult run(BuildEvidence build,TestSuite.Test test,ProblemSpecification problem)throws Exception;}
