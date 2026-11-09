package vn.edu.dlu.autograderx.domain.ports;
import java.util.List;
import vn.edu.dlu.autograderx.domain.*;
public interface TestGenerator {List<TestSuite.Test> generate(ProblemSpecification problem,long seed,int count);}
