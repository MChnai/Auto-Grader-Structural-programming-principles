package vn.edu.dlu.autograderx.domain;
import java.util.Objects;
public record BuildEvidence(String id,Status.Execution executionStatus,String artifact,String imageDigest,String profile,String sourceHash,String stderr,long wallMs,String reason) {
 public BuildEvidence{Objects.requireNonNull(id);Objects.requireNonNull(executionStatus);Objects.requireNonNull(profile);Objects.requireNonNull(stderr);Objects.requireNonNull(reason);if(wallMs<0)throw new IllegalArgumentException("build wallMs invalid");if(sourceHash!=null&&!sourceHash.matches("[a-f0-9]{64}"))throw new IllegalArgumentException("build sourceHash invalid");if(executionStatus==Status.Execution.COMPLETED&&(artifact==null||imageDigest==null||!imageDigest.matches("sha256:[a-f0-9]{64}")||sourceHash==null))throw new IllegalArgumentException("completed build requires artifact/digest/sourceHash");}
}
