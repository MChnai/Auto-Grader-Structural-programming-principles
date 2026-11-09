package vn.edu.dlu.autograderx.domain;
public final class Status {
 private Status(){}
 public enum Execution { COMPLETED, BUILD_FAILED, TIMED_OUT, RESOURCE_EXCEEDED, INFRA_FAILURE, UNSUPPORTED, INCONCLUSIVE }
 public enum Assessment { ACCEPTED, WRONG_ANSWER, COMPILE_ERROR, RUNTIME_ERROR, TLE, MLE, OLE, SANITIZER_FINDING, NOT_GRADED }
}
