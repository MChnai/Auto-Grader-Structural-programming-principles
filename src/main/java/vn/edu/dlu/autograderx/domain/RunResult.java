package vn.edu.dlu.autograderx.domain;
import java.util.Objects;
public record RunResult(Status.Execution executionStatus,Integer exitCode,String stdout,String stderr,boolean outputExceeded,Boolean oomKilled,long wallMs,String reason) {
 public RunResult{Objects.requireNonNull(executionStatus);Objects.requireNonNull(stdout);Objects.requireNonNull(stderr);Objects.requireNonNull(reason);if(wallMs<0||executionStatus==Status.Execution.COMPLETED&&exitCode==null)throw new IllegalArgumentException("run status/wall/exit invalid");}
}
