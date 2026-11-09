package vn.edu.dlu.autograderx.domain;
public record ExecutionEvidence(String id,String testId,Status.Execution executionStatus,Status.Assessment assessmentStatus,Integer exitCode,long wallMs,Long cpuMs,Long peakMemoryBytes,String inputHash,String expectedHash,String stdoutHash,String stderrHash,String imageDigest,boolean truncated,String visibility,String reason) {}
