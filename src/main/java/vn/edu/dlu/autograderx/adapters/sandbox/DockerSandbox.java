package vn.edu.dlu.autograderx.adapters.sandbox;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.util.*;
import java.io.*;
import java.util.concurrent.ConcurrentHashMap;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.domain.*;
import vn.edu.dlu.autograderx.domain.ports.*;

/** Per-submission sandbox. Only Docker CLI is launched on the host. */
public final class DockerSandbox implements BuildService, SandboxRunner, AutoCloseable {
    private final ProcessIo io = new ProcessIo();
    private final String image;
    private String digest;
    private String volume;
    private final Set<String> containers = ConcurrentHashMap.newKeySet();
    private boolean closed;
    private final Thread hook;

    public DockerSandbox(String image) {
        this.image = image;
        hook = new Thread(() -> {
            try {
                close();
            } catch (Exception ignored) {
            }
        }, "autograder-cleanup");
        Runtime.getRuntime().addShutdownHook(hook);
    }

    public static boolean pinned(String image) {
        return image != null
                && (image.matches("sha256:[a-f0-9]{64}") || image.matches("[A-Za-z0-9._:/-]+@sha256:[a-f0-9]{64}"));
    }

    private ProcessIo.Result docker(List<String> args, int limit, long ms) throws Exception {
        var command = new ArrayList<String>();
        command.add("docker");
        command.addAll(args);
        return io.run(command, new byte[0], Duration.ofMillis(ms), limit, () -> {
        });
    }

    public Map<String, Object> doctor() {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("java", System.getProperty("java.version"));
        r.put("imageConfigured", pinned(image));
        try {
            var info = docker(List.of("info", "--format", "{{json .}}"), 1000000, 5000);
            if (info.exitCode() != 0 || info.timedOut() || info.outputExceeded())
                throw new IOException("Docker daemon unavailable");
            var data = Json.MAPPER.readTree(info.stdout());
            r.put("dockerVersion", data.path("ServerVersion").asText());
            r.put("osType", data.path("OSType").asText());
            r.put("cgroupVersion", data.path("CgroupVersion").asText());
            r.put("securityOptions", data.path("SecurityOptions"));
            boolean seccomp = data.path("SecurityOptions").toString().contains("seccomp");
            boolean rootless = data.path("SecurityOptions").toString().contains("rootless");
            boolean supported = "linux".equals(data.path("OSType").asText()) && seccomp
                    && data.path("PidsLimit").asBoolean(false)
                    && !data.path("CgroupDriver").asText("none").equals("none")
                    && (!rootless || ("2".equals(data.path("CgroupVersion").asText())
                            && "systemd".equals(data.path("CgroupDriver").asText())));
            r.put("policySupport", supported ? "AVAILABLE" : "UNSUPPORTED");
            if (!supported) {
                r.put("status", "BLOCKED");
                r.put("reason", "Linux, seccomp, pids and cgroup enforcement required");
                return r;
            }
            if (!pinned(image)) {
                r.put("status", "BLOCKED");
                r.put("reason", "SANDBOX_IMAGE_NOT_PINNED");
                return r;
            }
            var inspected = docker(List.of("image", "inspect", "--format", "{{json .}}", image), 1000000, 5000);
            if (inspected.exitCode() != 0)
                throw new IOException("pinned image not present locally");
            var im = Json.MAPPER.readTree(inspected.stdout());
            digest = im.path("Id").asText();
            if (!digest.matches("sha256:[a-f0-9]{64}"))
                throw new IOException("image digest missing");
            r.put("imageDigest", digest);
            r.put("status", "PASS");
            r.put("clang", "NOT_PROBED");
        } catch (Exception e) {
            if (e instanceof InterruptedException)
                Thread.currentThread().interrupt();
            r.put("status", "BLOCKED");
            r.put("reason", "SANDBOX_ERROR: " + e.getClass().getSimpleName());
        }
        return r;
    }

    public static List<String> securityArguments(ProblemSpecification.Limits limits, boolean build) {
        return new ArrayList<>(List.of("--pull=never", "--network=none", "--cap-drop=ALL",
                "--security-opt=no-new-privileges:true", "--read-only", "--user=10001:10001",
                "--pids-limit=" + limits.pids(), "--memory=" + limits.memoryMb() + "m",
                "--memory-swap=" + limits.memoryMb() + "m", "--cpus=" + limits.cpus(), "--ulimit=nofile=64:64",
                "--ulimit=fsize=16777216:16777216", "--tmpfs=/tmp:rw,nosuid,nodev,size=67108864,mode=1777",
                "--workdir=/tmp", "--init", "--log-driver=none"));
    }

    public BuildEvidence build(Path source, ProblemSpecification p, String sourceHash) throws Exception {
        if (closed)
            throw new IOException("SANDBOX_CLOSED");
        var health = doctor();
        String id = "build-" + UUID.randomUUID();
        if (!health.get("status").equals("PASS"))
            return new BuildEvidence(id, Status.Execution.INFRA_FAILURE, null, digest, "release", sourceHash, "", 0,
                    String.valueOf(health.get("reason")));
        List<Path> files;
        try (var s = Files.walk(source)) {
            files = s.filter(Files::isRegularFile).filter(f -> p.language().equals("C") ? f.toString().endsWith(".c")
                    : f.toString().matches(".*\\.(cpp|cc|cxx)$")).sorted().toList();
        }
        if (files.isEmpty())
            return new BuildEvidence(id, Status.Execution.BUILD_FAILED, null, digest, "release", sourceHash,
                    "No supported translation unit", 0, "NO_SOURCE");
        volume = "autograder-build-" + UUID.randomUUID();
        var v = docker(List.of("volume", "create", "--label", "autograder.managed=true", volume), 4096, 5000);
        if (v.exitCode() != 0)
            throw new IOException("SANDBOX_VOLUME_ERROR");
        List<String> command = new ArrayList<>(
                List.of(p.language().equals("C") ? "gcc" : "g++", "-std=" + p.standard(), "-O2", "-I/src"));
        for (Path file : files)
            command.add("/src/" + source.relativize(file).toString().replace('\\', '/'));
        command.addAll(List.of("-o", "/build/program"));
        String src = source.toAbsolutePath().toString();
        if (src.contains(","))
            throw new IOException("source mount path contains comma");
        RunResult result = container(command, new byte[0], p.limits(), true,
                List.of("--mount=type=bind,source=" + src + ",target=/src,readonly",
                        "--mount=type=volume,source=" + volume + ",target=/build"));
        Status.Execution status = result.executionStatus();
        if (status == Status.Execution.COMPLETED && result.exitCode() != 0)
            status = Status.Execution.BUILD_FAILED;
        return new BuildEvidence(id, status, status == Status.Execution.COMPLETED ? volume : null, digest, "release",
                sourceHash, result.stderr(), result.wallMs(), result.reason());
    }

    public RunResult run(BuildEvidence b, TestSuite.Test test, ProblemSpecification p) throws Exception {
        if (closed || b.artifact() == null || !Objects.equals(volume, b.artifact())
                || !Objects.equals(digest, b.imageDigest()))
            throw new IOException("SANDBOX_ARTIFACT_MISMATCH");
        return container(List.of("/build/program"), test.input().getBytes(StandardCharsets.UTF_8), p.limits(), false,
                List.of("--mount=type=volume,source=" + volume + ",target=/build,readonly"));
    }

    public Map<String, Object> analyze(Path source, ProblemSpecification p) throws Exception {
        var h = doctor();
        if (!h.get("status").equals("PASS"))
            return Map.of("status", "BLOCKED", "reason", h.getOrDefault("reason", "SANDBOX_ERROR"));
        List<String> paths;
        try (var s = Files.walk(source)) {
            paths = s.filter(Files::isRegularFile).filter(f -> f.toString().matches(".*\\.(c|cpp|cc|cxx)$")).sorted()
                    .map(f -> "/src/" + source.relativize(f).toString().replace('\\', '/')).toList();
        }
        if (paths.isEmpty())
            throw new IOException("NO_SOURCE");
        List<Object> results = new ArrayList<>();
        for (String file : paths) {
            String src = source.toAbsolutePath().toString();
            if (src.contains(","))
                throw new IOException("source mount path contains comma");
            var rr = container(List.of("/usr/local/bin/autograder-clang", file, "--", "-std=" + p.standard(), "-I/src"),
                    new byte[0], p.limits(), true,
                    List.of("--mount=type=bind,source=" + src + ",target=/src,readonly"));
            if (rr.executionStatus() != Status.Execution.COMPLETED)
                return Map.of("status", "BLOCKED", "reason", rr.reason());
            try {
                results.add(Json.MAPPER.readTree(rr.stdout()));
            } catch (Exception e) {
                return Map.of("status", "UNSUPPORTED", "reason", "Clang tool unavailable or invalid output",
                        "stderrHash", Hashes.text(rr.stderr()));
            }
        }
        return Map.of("schemaVersion", 1, "status", "EXPERIMENTAL", "imageDigest", digest, "translationUnits", results);
    }

    private RunResult container(List<String> command, byte[] stdin, ProblemSpecification.Limits limits, boolean build,
            List<String> mounts) throws Exception {
        String name = "autograder-" + UUID.randomUUID();
        containers.add(name);
        List<String> create = new ArrayList<>(
                List.of("create", "--interactive", "--name", name, "--label=autograder.managed=true"));
        create.addAll(securityArguments(limits, build));
        create.addAll(mounts);
        create.add(image);
        create.addAll(command);
        try {
            var made = docker(create, 4096, 10000);
            if (made.exitCode() != 0 || made.timedOut() || made.outputExceeded())
                return infra("SANDBOX_CREATE_ERROR");
            var config = docker(List.of("inspect", "--format", "{{json .}}", name), 1000000, 5000);
            if (config.exitCode() != 0)
                return infra("SANDBOX_INSPECT_ERROR");
            var c = Json.MAPPER.readTree(config.stdout());
            var host = c.path("HostConfig");
            if (!host.path("ReadonlyRootfs").asBoolean() || host.path("Privileged").asBoolean()
                    || !"none".equals(host.path("NetworkMode").asText())
                    || host.path("Memory").asLong() != limits.memoryMb() * 1024L * 1024L
                    || host.path("MemorySwap").asLong() != limits.memoryMb() * 1024L * 1024L
                    || host.path("PidsLimit").asInt() != limits.pids() || host.path("NanoCpus").asLong() <= 0
                    || !host.path("CapDrop").toString().contains("ALL")
                    || !host.path("SecurityOpt").toString().contains("no-new-privileges")
                    || !"10001:10001".equals(c.path("Config").path("User").asText())
                    || !digest.equals(c.path("Image").asText()))
                return infra("SANDBOX_POLICY_MISMATCH");
            var result = io.run(List.of("docker", "start", "--attach", "--interactive", name), stdin,
                    Duration.ofMillis(build ? limits.buildTimeMs() : limits.timeMs()), limits.outputBytes(),
                    () -> killContainer(name));
            var state = docker(List.of("inspect", "--format", "{{json .State}}", name), 32000, 5000);
            if (state.exitCode() != 0)
                return infra("SANDBOX_STATE_MISSING");
            var st = Json.MAPPER.readTree(state.stdout());
            boolean oom = st.path("OOMKilled").asBoolean();
            int exit = st.path("ExitCode").asInt();
            Status.Execution status = result.outputExceeded() ? Status.Execution.RESOURCE_EXCEEDED
                    : oom ? Status.Execution.RESOURCE_EXCEEDED
                            : result.timedOut() ? Status.Execution.TIMED_OUT
                                    : !"exited".equals(st.path("Status").asText())
                                            || !st.path("Error").asText().isBlank() ? Status.Execution.INFRA_FAILURE
                                                    : Status.Execution.COMPLETED;
            return new RunResult(status, exit, result.stdout(), result.stderr(), result.outputExceeded(), oom,
                    result.wallMs(), result.outputExceeded() ? "OUTPUT_LIMIT"
                            : oom ? "OOM_KILLED" : result.timedOut() ? "WALL_DEADLINE" : "DOCKER_STATE_OBSERVED");
        } finally {
            boolean interrupted = Thread.interrupted();
            try {
                var rm = docker(List.of("rm", "--force", name), 4096, 5000);
                if (rm.exitCode() == 0)
                    containers.remove(name);
                else
                    throw new IOException("SANDBOX_CLEANUP_FAILED: " + name);
            } finally {
                if (interrupted)
                    Thread.currentThread().interrupt();
            }
        }
    }

    private static RunResult infra(String reason) {
        return new RunResult(Status.Execution.INFRA_FAILURE, null, "", "", false, null, 0, reason);
    }

    private void killContainer(String name) {
        try {
            docker(List.of("kill", name), 4096, 3000);
        } catch (Exception e) {
            if (e instanceof InterruptedException)
                Thread.currentThread().interrupt();
        }
    }

    public synchronized void close() throws Exception {
        if (closed)
            return;
        boolean interrupted = Thread.interrupted();
        try {
            List<String> errors = new ArrayList<>();
            for (String name : List.copyOf(containers)) {
                var r = docker(List.of("rm", "--force", name), 4096, 5000);
                if (r.exitCode() != 0)
                    errors.add(name);
                else
                    containers.remove(name);
            }
            if (volume != null) {
                var r = docker(List.of("volume", "rm", "--force", volume), 4096, 5000);
                if (r.exitCode() != 0)
                    errors.add(volume);
                else
                    volume = null;
            }
            if (errors.isEmpty()) {
                closed = true;
                try {
                    Runtime.getRuntime().removeShutdownHook(hook);
                } catch (IllegalStateException ignored) {
                }
            } else
                throw new IOException("SANDBOX_CLEANUP_FAILED " + errors);
        } finally {
            if (interrupted)
                Thread.currentThread().interrupt();
        }
    }
}
