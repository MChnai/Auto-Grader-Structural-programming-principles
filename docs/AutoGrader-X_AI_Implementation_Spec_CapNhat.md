# AUTOGRADER-X — ĐẶC TẢ TRIỂN KHAI CHO AI, TIÊU CHÍ NGHIỆM THU & SỔ BẰNG CHỨNG

> **Loại tài liệu:** Implementation contract + acceptance protocol (không phải bằng chứng rằng hệ thống đã hoàn thành).  
> **Phiên bản:** 1.1-as-built · implementation 0.3.0 · **Ngày lập:** 08/11/2026 · **Nền tảng:** Java 21, Maven, Picocli, C/C++, Docker, Clang/LLVM.  
> **Phạm vi:** CLI-first, local/offline-compatible; sáu trụ cột R1–R6, 13 giai đoạn P00–P12, tám câu hỏi nghiên cứu RQ1–RQ8.  
> **Cách dùng:** Có thể giao nguyên phần `TASK AX-Pxx-yy` cho AI cùng ZIP source hiện hành. AI phải trả code/test/evidence và đối chiếu PASS/FAIL, không chỉ trả lời “đã làm xong”.

## 0. KẾT QUẢ ĐÃ XÁC MINH VÀ GIỚI HẠN BAN ĐẦU

### 0.1 Provenance và kiểm tra nguồn hiện hành

- Nguồn của lần triển khai này: Auto-Grader-Structural-programming-principles-main.zip.
- SHA-256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c.
- ZIP có 158 entries, 39 production Java files, 14 tệp *Test.java, không có target. Gitignore đã sạch marker. Số liệu AutoGraderv2.zip ở bản cũ là snapshot khác.
- Baseline local commit: e7966acc85030d715eaa88e548b874c6645e52b5; tag baseline/supplied-20261108. Không biết commit GitHub nguồn gốc.
- Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3; V2 giữ trong legacy, CLI mới chỉ build src.
- JDK 21 đầy đủ và Maven 3.9.9 đã được chuẩn bị. Maven clean verify đạt 75 test lõi, 0 failures, 0 errors, 0 skipped nhóm core. Baseline chạy 16 test tin cậy: OutputCheckerTest 7, ArchiveRegressionTest 5, SimilarityRegressionTest 4. CppCodeAnalyzerTest là lớp rỗng. Không chạy full suite native V2.
- JAR help/version, 26 CLI contracts, schema, export và nhánh thiếu Docker có evidence thực. Lỗi thiếu Docker tạo NOT_GRADED và total null, evidence integrity PASS.
- Docker CLI/daemon/image chưa có; integration profile báo skipped 1. Không diễn giải Maven exit 0 của lần bị skip thành E2E PASS.
- 67 task: 14 PASS, 31 PARTIAL, 12 BLOCKED, 10 NOT_RUN. Chưa có giai đoạn đạt trọn gate. RQ1–RQ8 có observed N = 0; không có benchmark/CI/effect size để báo cáo.
- Evidence: artifacts/verification, artifacts/AX-Pxx-yy và docs/acceptance.json. PASS chỉ áp dụng phạm vi kiểm thử đã ghi; chưa là research-ready release.

### 0.2 Quy ước trạng thái kiểm chứng

| Trạng thái | Ý nghĩa | Dùng khi |
|---|---|---|
| NOT_RUN | Chưa triển khai/chưa đo | Chưa có log thực thi |
| PASS | Đạt tất cả acceptance criteria | Có bằng chứng artifact + command + môi trường |
| FAIL | Đã kiểm thử nhưng không đạt | Có actual vs expected + log lỗi |
| BLOCKED | Không chạy được do dependency/môi trường | Ghi blocker/reproduction/owner |
| PARTIAL | Đạt một phần / có tính năng unsupported | Liệt kê các test đạt và chưa đạt |
| INCONCLUSIVE | Kết quả không cho phép kết luận | Ví dụ oracle disagreement/flaky/insufficient sample |

**Trạng thái hiện tại:** PARTIAL. Đã có code và kiểm chứng lõi ở 0.1; 0/13 full-stage gate, RQ measured N = 0. Yêu cầu bên dưới được giữ; phần ghi nhận từng task chỉ cập nhật điều đã quan sát.

## 1. HỢP ĐỒNG BẮT BUỘC CHO MỌI AI IMPLEMENTATION TASK

1. **Read-before-write:** đọc `pom.xml`, API public, service call graph, tests liên quan; nêu file/dòng thực tế. Không khẳng định file/lớp tồn tại nếu chưa kiểm tra archive/repo.
2. **Scope:** chỉ triển khai task được giao và dependency tối thiểu; giữ backward compatibility nếu chưa có migration; không tự thêm GUI/Spring REST hay dịch vụ bắt buộc.
3. **Security:** mã bài nộp là untrusted; tuyệt đối không compile/execute trên host. Không tự fallback native khi Docker không khả dụng. Thử nghiệm security chỉ ở môi trường dành riêng.
4. **Contracts trước code:** cập nhật schema/version/interfaces, error cases và design decision nếu API thay đổi. Core không phụ thuộc công nghệ infrastructure.
5. **Test-first/characterization:** thêm failing regression test hoặc contract test trước khi thay đổi, test unit + negative + integration khi cần; tránh “test” chỉ mock cả pipeline.
6. **Evidence thật:** ghi lệnh, exit code, log, machine/tool versions, commit, artifact hash, observed result; nếu không chạy được phải nói BLOCKED và nguyên nhân.
7. **Tách expected/observed:** Expected là yêu cầu thiết kế; Observed chỉ lấy từ command/test đã chạy. Không tạo log giả, số benchmark mô phỏng hay hình minh họa tự nhận là kết quả.
8. **Idempotence/cancellation:** ghi file atomic, cleanup cuối mọi nhánh; output nhất quán với seed + version; chính sách missing/partial rõ.
9. **Code review deliverable:** trả `git diff`, tệp đã sửa, tệp test, command tái hiện, kết quả PASS/FAIL/BLOCKED, lỗi còn lại, cách rollback/migration.
10. **Checkpoint nghiệm thu:** nhiệm vụ chỉ DONE khi evidence phù hợp gate. Với research task, thêm baseline, held-out protocol, seed, raw data, CI và threats to validity.

### 1.1 Template yêu cầu AI theo từng task (copy và điền)

```text
Vai trò: Senior Java 21 / Security / Research Engineer, không bỏ qua kiểm thử.
Source: [đính kèm AutoGrader-X ZIP hoặc repository commit].
TASK: AX-Pxx-yy — [tên task].
Ràng buộc: CLI-only; không chạy untrusted C/C++ ngoài sandbox; không dùng dữ liệu giả.
1) Kiểm kê file và call graph liên quan.
2) Đề xuất thiết kế tối thiểu + backward compatibility.
3) Sửa code, bổ sung unit/integration/negative tests và schemas nếu cần.
4) Chạy các lệnh phù hợp, lưu logs và kết quả trong artifacts/AX-Pxx-yy/.
5) Xuất cấu trúc kết quả: file changed; command; actual vs expected; status;
   evidence path + sha256; blockers; residual risks; commit suggestion.
6) Chỉ kết luận PASS khi tất cả điều kiện nghiệm thu trong roadmap đạt.
Nếu không có tool/runtime, dừng đo tại BLOCKED; không đoán số liệu.
```

### 1.2 Giao thức artifact cho mỗi task

```text
artifacts/AX-Pxx-yy/
  request.md             # Task spec snapshot và source commit
  implementation.md      # Quyết định thiết kế, các file đã sửa
  commands.log           # Lệnh đã chạy và exit codes
  test-results/          # Surefire/Failsafe/CLI logs thật
  observed-results.json  # status, expected, observed, blockers, metrics
  manifest.json          # version/hash/seed/env/evidence index
  conclusion.md          # PASS/FAIL/PARTIAL/BLOCKED; lý do và residual risks
```

**Result schema tối thiểu:** `taskId`, `phaseId`, `commit`, `sourceSha256`, `environment`, `commands[]`, `requirements[]` (id, expected, observed, status, evidenceUris), `metrics[]` (name, value, unit, method), `failures[]`, `limitations[]`, `reviewer`, `decision`. Mỗi measurement cần `sampleSize`, `datasetHash`, `seed`, `timestamp` khi liên quan.

### 1.3 Giao thức scoring / security / experiment

- **Hai trục verdict:** `executionStatus` (COMPLETED, BUILD_FAILED, TIMED_OUT, RESOURCE_EXCEEDED, INFRA_FAILURE, UNSUPPORTED, INCONCLUSIVE) khác với `assessmentStatus` (ACCEPTED, WRONG_ANSWER, COMPILE_ERROR, RUNTIME_ERROR, TLE, MLE, OLE, SANITIZER_FINDING, NOT_GRADED). Chỉ sinh status có evidence và policy mapping rõ; `SANDBOX_ERROR` là infrastructure finding, không phải điểm 0 do sinh viên.
- **Grade mode:** sử dụng *approved, frozen, versioned* tests + rubric; Research mode được dùng generators/mutants/selection để đánh giá; Audit mode replay/compare, không tự sửa điểm.
- **Policy khi lỗi:** Docker unavailable → BLOCKED/SANDBOX_ERROR; oracle bất đồng → ORACLE_ERROR/INCONCLUSIVE; missing analysis → PARTIAL, không “không có lỗi”.
- **Reproducibility:** correctness có thể lặp lại trong phạm vi xác định; wall-clock/perf không hoàn toàn deterministic; log distribution và drift thay vì ép giống nhau.
- **Dataset:** không rò rỉ code lineage/problem giữa train và test khi claim generalization; dữ liệu sinh viên cần quyền và privacy protection.

## 2. KIẾN TRÚC MỤC TIÊU & LUỒNG DỮ LIỆU

```mermaid
flowchart TD
 CLI[Picocli CLI] --> APP[Assessment Application / Orchestrator]
 APP --> SPEC[Versioned Problem + Dataset Registry]
 APP --> BUILD[Sandbox BuildService]
 BUILD --> RUN[SandboxRunner]
 APP --> AST[Clang AST/CFG Analyzer]
 APP --> GEN[Generators / Oracle / Metamorphic]
 GEN --> RUN
 APP --> SIM[Similarity Token/AST/CFG/Behavior]
 APP --> EV[Append-only Evidence Store]
 BUILD --> EV
 RUN --> EV
 AST --> EV
 GEN --> EV
 SIM --> EV
 EV --> RUBRIC[Versioned Rubric + Reliability]
 EV --> FB[Verified Feedback, AI optional]
 RUBRIC --> REPORT[CLI JSON/CSV/Markdown/SARIF]
 FB --> REPORT
 EV --> RQ[Research Benchmark + Audit]
```

**Phụ thuộc:** `domain` ← `application` ← `adapters`, `cli` = composition root. Sandbox/Clang/mutation/AI adapter không được import vào core domain. Mô hình dữ liệu, phiên bản schema và evidence IDs thống nhất xuyên R1–R6.

## 3. BẢNG ĐIỀU PHỐI P00–P12

| Giai đoạn | Mục tiêu nghiệm thu | Trụ cột | Trạng thái lúc lập tài liệu |
|---|---|---|---|
| P00 — Kiểm kê source và đóng băng baseline | Checkout sạch + đủ công cụ phải build/test; blocker được ghi minh bạch; không tự đánh dấu PASS chỉ do có source. | Nền tảng R1–R6 | PARTIAL — xem phiếu và evidence |
| P01 — CLI và kiến trúc lõi | mvn clean verify đạt trong môi trường chuẩn; grade/check-plagiarism còn dùng được; không load Swing/Spring cho unit test. | Nền tảng R1–R6 | PARTIAL — xem phiếu và evidence |
| P02 — Secure Sandbox & Reproducible Execution | Không có đường native chấm; sandbox unavailable trả SANDBOX_ERROR; RAM/CPU/pids/output limits, cleanup và repeat được chứng minh. | R5, R6 | PARTIAL — xem phiếu và evidence |
| P03 — Problem Schema, Dataset và Evidence Store | Mọi run có manifest/hash; thay đổi problem/test/rubric/compiler tạo khác biệt có thể phát hiện. | Nền tảng R1–R6 | PARTIAL — xem phiếu và evidence |
| P04 — AST, CFG & Semantic Static Analysis | Project C++ nhiều file phân tích được trong phạm vi hỗ trợ; đo precision/recall/F1/FPR trên nhãn độc lập. | R2 / RQ3 | PARTIAL — xem phiếu và evidence |
| P05 — Adaptive Test Generation | Cùng seed+version cho cùng test hashes; generated grading test chỉ được phê duyệt sau verification. | R1 / RQ1–RQ2 | PARTIAL — xem phiếu và evidence |
| P06 — Mutation-guided & Cost-aware Optimization | So sánh fixed/random/greedy/adaptive trên cùng ngân sách, seed và held-out problems; công bố surviving/equivalent/invalid mutants. | R1 / RQ1–RQ2 | PARTIAL — xem phiếu và evidence |
| P07 — Robust Multi-layer Code Similarity | Precision/recall/PR-AUC/FPR và cost trên positive/negative pairs độc lập; mỗi cảnh báo có evidence. | R3 / RQ4 | PARTIAL — xem phiếu và evidence |
| P08 — Evidence-grounded Feedback | Offline rule feedback hoạt động; 100% confirmed claims tham chiếu evidence hợp lệ hoặc bị gắn uncertain/rejected. | R4 / RQ5 | PARTIAL — xem phiếu và evidence |
| P09 — Fairness, Rubric & Reliability | Mỗi điểm có score breakdown/rubric ID; sandbox/oracle error không trừ điểm; kiểm chứng agreement với expert. | R6 / RQ7 | PARTIAL — xem phiếu và evidence |
| P10 — Unified CLI Integration | E2E COUNT_DISTINCT qua secure build→grade→evidence→feedback→export; batch không có GUI/server. | R1–R6 / RQ8 | PARTIAL — xem phiếu và evidence |
| P11 — Scientific Benchmark & Experimental Evaluation | Có dữ liệu nguồn và replay được ít nhất 1 experiment; mọi kết luận nối được với experiment IDs, CI và assumptions. | RQ1–RQ8 | PARTIAL — xem phiếu và evidence |
| P12 — Research Release, tài liệu và công bố | Máy sạch chạy doctor+sample grade+research reproduce; không phụ thuộc GUI/web server hoặc tài nguyên bí mật. | R1–R6 / RQ1–RQ8 | PARTIAL — xem phiếu và evidence |

**Milestones theo năng lực:** P00–P01→v0.1-core; P02→v0.2-secure; P03→v0.3-evidence; P04→v0.4-semantic; P05→v0.5-generator; P06→v0.6-adaptive; P07→v0.7-similarity; P08→v0.8-feedback; P09→v0.9-reliability; P10→v1.0-integrated; P11→v1.1-research; P12→v1.2-research-release. Không có mốc thời gian bắt buộc.

## 4. ĐẶC TẢ CỤ THỂ CHO TỪNG PHẦN (AI-READY)

### P00 — Kiểm kê source và đóng băng baseline

**Mục tiêu:** Chốt hiện trạng có thể kiểm toán; không dùng số liệu suy đoán để tuyên bố baseline đạt.  
**Điều kiện đầu vào:** Được quyền sử dụng source ZIP; workspace tách khỏi bản gốc.  
**Đầu ra giai đoạn:** Repository sạch, tag baseline, audit, regression fixtures và log build/test.  
**Stage gate:** Checkout sạch + đủ công cụ phải build/test; blocker được ghi minh bạch; không tự đánh dấu PASS chỉ do có source.

#### TASK AX-P00-01 — Làm sạch repository

- [x] **Triển khai bắt buộc:** Khởi tạo repo autograder-x, giữ bản gốc bất biến, bỏ target/, .class, JAR, marker Git; tổ chức main/develop/feature/research, CHANGELOG và docs. Không xóa source nghiệp vụ chưa kiểm toán.
- [x] **Kiểm thử/đo:** Kiểm tra git status, git diff --check, git ls-files không có target; verify commit hash/tag và so sánh archive checksum.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P00-01/` chứa git-log.txt; baseline-source.sha256; repo-tree.txt; clean-repo.patch.
- [x] **Điều kiện PASS:** Không còn artifact trong Git; tag tham chiếu đúng commit; tất cả thay đổi có diff.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Repository local có baseline tag, nhánh feature/develop/research và diff; original ZIP giữ nguyên.

**Chứng cứ:** Git hygiene, baseline tag, archive SHA. Hồ sơ artifacts/AX-P00-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P00-02 — Kiểm kê lớp hiện có

- [x] **Triển khai bắt buộc:** Đọc ZipExtractor, CompilerEngine, NativeProcessExecutor, SubmissionGrader, OutputChecker, Winnowing, CLI, POM; lập bảng mapping hiện trạng→mục tiêu và mức rủi ro, phân biệt lớp có thật với chức năng đã chạy.
- [x] **Kiểm thử/đo:** Đối chiếu đường gọi compile/run qua code search; kiểm tra unit tests; ghi file:dòng, commit và quy tắc phân loại issue.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P00-02/` chứa docs/baseline-audit.md; static-findings.json.
- [x] **Điều kiện PASS:** Mỗi nhận định thực trạng có tham chiếu source; không đánh đồng static audit với runtime proof.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Đã kiểm kê đúng source được đính kèm; mapping static ghi file và dòng.

**Chứng cứ:** baseline-audit.md; static-findings.json. Hồ sơ artifacts/AX-P00-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P00-03 — Regression fixtures

- [ ] **Triển khai bắt buộc:** Tạo fixture C/C++ AC, WA, CE, TLE, RE, output lớn, EOF, nhiều file, ZIP bất thường và lặp lại; mỗi fixture có expected verdict và policy.
- [ ] **Kiểm thử/đo:** Chạy fixtures trong sandbox sau khi P02 có runner; trước đó unit-test các chức năng trusted không thực thi mã lạ trên host; đánh dấu pending cho E2E.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P00-03/` chứa fixtures/; fixtures/manifest.yaml; regression-results.json.
- [ ] **Điều kiện PASS:** Có fixture tối thiểu cho mọi verdict; kết quả bất thường có artifact và trạng thái minh bạch.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Có 9 nhóm fixture C/C++ và manifest expected; chưa chạy chúng trong sandbox.

**Chứng cứ:** samples/manifest.json; archive tests. Hồ sơ artifacts/AX-P00-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P00-04 — Báo cáo baseline và build

- [ ] **Triển khai bắt buộc:** Ghi Java/Maven/OS/compiler/Docker, nguồn archive, SHA, công cụ thiếu, kết quả compile/test/package và các giới hạn đo. Baseline chưa build được vẫn được lưu ở trạng thái BLOCKED.
- [ ] **Kiểm thử/đo:** java -version; mvn -version; mvn -B -ntp clean verify; report Surefire; nếu thiếu lệnh ghi COMMAND_NOT_FOUND.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P00-04/` chứa docs/baseline-audit.md; logs/build.log; logs/test.log.
- [ ] **Điều kiện PASS:** Có bằng chứng thực cho build/test hoặc blocker có thể tái hiện; không bịa số test pass.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. V2 package và 16 test tin cậy đạt; full suite V2 chưa chạy vì có compile/run host. Lõi mới build đạt.

**Chứng cứ:** baseline-safe-tests-retry.log; final-core-build.log. Hồ sơ artifacts/AX-P00-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P00**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 2/4; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P00-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P01 — CLI và kiến trúc lõi

**Mục tiêu:** CLI chỉ làm adapter; nghiệp vụ nằm trong Java service/use case, các phụ thuộc được tiêm qua interface.  
**Điều kiện đầu vào:** P00 tối thiểu có source mapping và regression baseline; không phải hợp thức hóa lỗi build.  
**Đầu ra giai đoạn:** Domain/Application/CLI rõ ràng, hợp đồng interface và lệnh cũ tương thích.  
**Stage gate:** mvn clean verify đạt trong môi trường chuẩn; grade/check-plagiarism còn dùng được; không load Swing/Spring cho unit test.

#### TASK AX-P01-01 — Phân tách subcommands

- [ ] **Triển khai bắt buộc:** Tách GradeCommand, CheckSimilarityCommand; root Picocli, global options, help/version/doctor; giữ alias check-plagiarism tương thích.
- [ ] **Kiểm thử/đo:** CommandLine tests: help, thiếu tham số, path sai, version, error exit; snapshot stdout/stderr.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P01-01/` chứa cli-command-tests.xml; docs/cli-compatibility.md.
- [ ] **Điều kiện PASS:** Lệnh cũ không mất chức năng; CLI không chứa business logic; exit code ổn định.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Subcommands và alias được tách; help và cú pháp cũ đã thử. Grade thực tế còn bị chặn Docker.

**Chứng cứ:** CliTest; cli/commands.json. Hồ sơ artifacts/AX-P01-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P01-02 — Domain và interfaces

- [x] **Triển khai bắt buộc:** Tạo Submission, TestSuite, ProblemSpecification, ExecutionEvidence, AssessmentReport; cổng BuildService, SandboxRunner, TestGenerator, SimilarityAnalyzer, FeedbackProvider, GradingPolicy, EvidenceRepository; không import thư viện Docker vào domain.
- [x] **Kiểm thử/đo:** ArchUnit hoặc dependency tests kiểm tra hướng phụ thuộc; serialization round-trip; validation cho required fields.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P01-02/` chứa docs/domain-contracts.md; domain-contract-tests.xml.
- [x] **Điều kiện PASS:** Domain không phụ thuộc framework/CLI; models bất biến hoặc validated.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Records/ports có validation; roundtrip và dependency check domain đạt.

**Chứng cứ:** ContractTest; ProblemAndGeneratorTest. Hồ sơ artifacts/AX-P01-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P01-03 — Service orchestration

- [x] **Triển khai bắt buộc:** Tách SubmissionGrader thành use case; CommandContext/DI composition root; không static native call trong grader; error classification độc lập.
- [x] **Kiểm thử/đo:** Fake build/runner chứng minh runner injected được gọi với đủ test; lỗi timeout/sandbox được propagate đúng.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P01-03/` chứa application-usecase-tests.xml; execution-call-trace.json.
- [x] **Điều kiện PASS:** Một đường orchestration duy nhất, không có đường bypass runner.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. AssessmentService chỉ dùng builder/runner injected; 4 testcase đều được dispatch; native call vắng trong active source.

**Chứng cứ:** OrchestrationTest.everyTestUsesInjectedSandboxRunner. Hồ sơ artifacts/AX-P01-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P01-04 — Tổ chức Maven và đóng gói

- [x] **Triển khai bắt buộc:** Refactor package trước, module hóa sau khi API ổn; isolate GUI/Spring vào legacy; cấu hình Shade loại các META-INF signatures từ dependency nếu cần, quản lý dependency versions.
- [x] **Kiểm thử/đo:** mvn -B -ntp clean verify; java -jar ... --help; kiểm tra jar signature warning và không phụ thuộc webserver.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P01-04/` chứa maven-build.log; cli-smoke.log; dependency-tree.txt.
- [x] **Điều kiện PASS:** JAR chạy --help/version; không lẫn GUI/webserver; unit tests độc lập.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Maven clean verify và JAR help/version đạt; JAR không chứa Spring/UI/REST legacy.

**Chứng cứ:** final-core-build.log; jar-inventory.json. Hồ sơ artifacts/AX-P01-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P01-05 — Chuẩn hóa lỗi và log

- [ ] **Triển khai bắt buộc:** Global exception handler, stderr diagnostics, stdout JSON sạch, exit code 0/2/3/4/5/6; phân biệt lỗi lệnh với WA/CE của submission.
- [ ] **Kiểm thử/đo:** Unit test exception mapping, JSON parse stdout và masking của secrets/PII.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P01-05/` chứa docs/exit-codes.md; cli-error-tests.xml.
- [ ] **Điều kiện PASS:** Không để lỗi hạ tầng bị coi là WA; JSON parse được và không in debug ra stdout.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. JSON stdout và lỗi usage/infra/unsupported/integrity có mapping; chưa thử mọi nhánh cancellation qua CLI.

**Chứng cứ:** CliTest; cli logs; exit-codes.md. Hồ sơ artifacts/AX-P01-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P01**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 3/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P01-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P02 — Secure Sandbox & Reproducible Execution

**Mục tiêu:** Biên dịch/thực thi mã sinh viên trong isolation, không fallback host và thu evidence tài nguyên, security.  
**Điều kiện đầu vào:** P01 runner injection và API verdict; có host thử nghiệm riêng.  
**Đầu ra giai đoạn:** Sandbox Docker chính sách chặt, image digest, build/run manifest, security regression.  
**Stage gate:** Không có đường native chấm; sandbox unavailable trả SANDBOX_ERROR; RAM/CPU/pids/output limits, cleanup và repeat được chứng minh.

#### TASK AX-P02-01 — Loại native bypass

- [x] **Triển khai bắt buộc:** Thay NativeProcessExecutor.runWithTimeout trong SubmissionGrader bằng SandboxRunner; loại useDocker boolean khỏi policy quyết định an toàn; tách infrastructure verdict và bài làm verdict.
- [x] **Kiểm thử/đo:** Unit fake runner nhận đủ N test; static grep bảo đảm không direct native call; khi Docker lỗi chỉ SANDBOX_ERROR.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P02-01/` chứa runner-injection-tests.xml; sandbox-bypass-audit.md.
- [x] **Điều kiện PASS:** 100% đường chấm qua adapter cách ly; fail-closed.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Mọi đường chấm active qua BuildService/SandboxRunner; daemon off trả NOT_GRADED, total null.

**Chứng cứ:** OrchestrationTest; grade-blocked CLI. Hồ sơ artifacts/AX-P02-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P02-02 — Process I/O an toàn

- [ ] **Triển khai bắt buộc:** Đóng stdin cả input rỗng, stream stdout/stderr đồng thời, đọc bounded, kill process tree theo deadline; không giữ toàn bộ output trong RAM.
- [ ] **Kiểm thử/đo:** Fixtures EOF, stdout/stderr lớn đồng thời, timeout, cancel, zombie cleanup; đo bounded bytes.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-02/` chứa io-regression.json; run-logs/.
- [ ] **Điều kiện PASS:** Không deadlock; OLE riêng; không rò tiến trình.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. EOF, stream đồng thời, bounded bytes và kill deadline đạt trên Java fixture tin cậy; container I/O chưa chạy.

**Chứng cứ:** ProcessIoTest. Hồ sơ artifacts/AX-P02-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P02-03 — Biên dịch trong sandbox

- [ ] **Triển khai bắt buộc:** Thiết kế BuildService trả BuildEvidence; g++/clang chỉ gọi trong image compiler đã pin digest; xử lý nhiều translation unit, compiler stderr bounded, build timeout.
- [ ] **Kiểm thử/đo:** Compile AC/CE/TLE build, multiple-file/include; docker unavailable không local fallback.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-03/` chứa build-evidence.json; compiler-profile-manifest.json.
- [ ] **Điều kiện PASS:** Không host g++ cho untrusted source; compile result có digest và stderr.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Adapter compile đa translation unit nằm trong Docker; chưa có compiler image/daemon để chạy.

**Chứng cứ:** DockerSandbox.build; DockerIntegrationTest skipped. Hồ sơ artifacts/AX-P02-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P02-04 — Docker security profile

- [ ] **Triển khai bắt buộc:** Non-root, --network none, cap-drop ALL, no-new-privileges, rootfs read-only, tmpfs size, cpu/memory/pids limits, seccomp/AppArmor khả dụng; không mount socket/host secrets.
- [ ] **Kiểm thử/đo:** Chạy thử giới hạn network, RAM, fork, fs readonly, PID, container kill và kiểm tra inspect config; ghi giới hạn WSL2.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-04/` chứa security-tests.json; docker-inspect-redacted.json; docs/security-model.md.
- [ ] **Điều kiện PASS:** Tất cả policy áp dụng đúng hoặc tính năng báo UNSUPPORTED/BLOCKED; không tuyên bố cách ly tuyệt đối.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Có security flags và inspect guard; chưa inspect container thật hoặc đo network/RAM/pids.

**Chứng cứ:** DockerSandbox; doctor.stdout. Hồ sơ artifacts/AX-P02-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P02-05 — An toàn archive đầu vào

- [x] **Triển khai bắt buộc:** Giới hạn ZIP bytes, decompressed bytes, file count, path depth, per-file; chống Zip Slip, overwrite, symlink và path traversal; preflight trước extract.
- [x] **Kiểm thử/đo:** ZIP bomb mô phỏng an toàn, path ../, duplicate, encoding, nested sâu, oversize; kiểm tra không ghi ngoài workspace.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P02-05/` chứa archive-security-tests.xml; rejection-cases.json.
- [x] **Điều kiện PASS:** Mọi archive bất thường bị từ chối đúng mã lỗi, không tác động đường dẫn ngoài.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. 11 ca archive về quota, traversal, symlink, duplicate, depth, path collision và corrupt ZIP đạt.

**Chứng cứ:** ArchiveSecurityTest; ArchiveExtendedTest. Hồ sơ artifacts/AX-P02-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P02-06 — Sanitizer profiles

- [ ] **Triển khai bắt buộc:** Xây release/debug/asan/ubsan/lsan/coverage; xác định sanitizer support theo compiler/OS; tách correctness timings của release với instrumented profiles.
- [ ] **Kiểm thử/đo:** Fixtures lỗi memory/UB và control sạch; xác minh stderr finding có source location.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-06/` chứa sanitizer-fixtures.json; compiler-profiles.yaml.
- [ ] **Điều kiện PASS:** Finding chính xác trong phạm vi hỗ trợ; không cho 10% memory safety chỉ vì không cảnh báo.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chỉ release profile hoạt động; ASan/UBSan/LSan/coverage chưa triển khai hoặc đo.

**Chứng cứ:** feature-matrix.md. Hồ sơ artifacts/AX-P02-06/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P02-07 — Tái lập và cleanup

- [ ] **Triển khai bắt buộc:** Manifest toolchain/image digest, resource limits, seed, input hashes; cleanup idempotent kể cả cancel/crash; volume/workspace isolation.
- [ ] **Kiểm thử/đo:** Nhiều lần chạy AC/WA trên cùng image/test; thử interrupt/batch concurrent và liệt kê orphan resources.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-07/` chứa reproducibility-check.json; cleanup-audit.json.
- [ ] **Điều kiện PASS:** Correctness verdict nhất quán với dữ liệu xác định; sai khác timing được báo riêng; không orphan container.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Có image/input/source hashes, per-submission volume và cleanup code; chưa chứng minh orphan cleanup bằng Docker thực.

**Chứng cứ:** ProcessIoTest; security-model.md. Hồ sơ artifacts/AX-P02-07/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P02**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 2/7; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P02-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P03 — Problem Schema, Dataset và Evidence Store

**Mục tiêu:** Định dạng dữ liệu versioned và evidence thống nhất cho grade/research/audit.  
**Điều kiện đầu vào:** P01 contracts, P02 protocol sandbox thực dụng.  
**Đầu ra giai đoạn:** Problem loader/schema, oracle, dataset registry và evidence verification.  
**Stage gate:** Mọi run có manifest/hash; thay đổi problem/test/rubric/compiler tạo khác biệt có thể phát hiện.

#### TASK AX-P03-01 — ProblemSpecification schema

- [ ] **Triển khai bắt buộc:** Định nghĩa YAML/JSON schema: problem, language/standard, input constraints, tests, generators, metamorphic, oracle, limits, rubric. Version và migration.
- [ ] **Kiểm thử/đo:** Fixture COUNT_DISTINCT valid/invalid: unknown field, constraint không hợp lệ, unsupported language, invalid test path.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-01/` chứa schemas/problem-v1.schema.json; problems/COUNT_DISTINCT.yaml; validation-tests.xml.
- [ ] **Điều kiện PASS:** Config sai bị chặn trước build; thông báo định vị field.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. JSON/YAML strict và COUNT_DISTINCT valid/invalid đạt; schema hiện giới hạn integer-array và fixed suite.

**Chứng cứ:** ProblemAndGeneratorTest; schemas/problem-v1.schema.json. Hồ sơ artifacts/AX-P03-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P03-02 — ExecutionEvidence schema

- [ ] **Triển khai bắt buộc:** Định nghĩa BuildEvidence, TestResult, ResourceUsage, AssessmentEvidence; tách result status khỏi infrastructure status, test origin và provenance; dùng bounded logs và content hash.
- [ ] **Kiểm thử/đo:** JSON schema roundtrip; thiếu SHA, image digest, bị sửa test expected; verify detect tampering.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-02/` chứa schemas/evidence-v1.schema.json; evidence-schema-tests.xml.
- [ ] **Điều kiện PASS:** Bằng chứng đủ tái dựng quyết định, không suy luận MLE từ exit code tùy tiện.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Hai trục status, hashes và schema có; CPU/RSS null và chưa có compiler-version measurement thực.

**Chứng cứ:** EvidenceTest; schemas/evidence-v1.schema.json. Hồ sơ artifacts/AX-P03-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P03-03 — Oracle Verification

- [ ] **Triển khai bắt buộc:** ReferenceOracle + verified output/predicate, compare nhiều oracle độc lập khi khả thi; handling float epsilon, oracle divergence và non-deterministic sources.
- [ ] **Kiểm thử/đo:** Unit tests oracle agreement/disagreement/timeout; invalid generated tests bị quarantine.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-03/` chứa oracle-verification.json; oracle-provenance.json.
- [ ] **Điều kiện PASS:** Không dùng test expected chưa được xác minh vào grading chính.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. HashSet và sort-count oracle Java đồng thuận; chưa có oracle C++ sandbox, timeout/divergence corpus.

**Chứng cứ:** CountDistinct; ProblemAndGeneratorTest. Hồ sơ artifacts/AX-P03-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P03-04 — Evidence Store bất biến

- [ ] **Triển khai bắt buộc:** runId ổn định, append-only JSONL records, atomic write, index SQLite local tùy chọn, verify checksum; redaction cho PII/secret.
- [ ] **Kiểm thử/đo:** Giả lập crash giữa write, concurrent writes, replay, duplicate run IDs, path traversal.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-04/` chứa workspace/runs/<runId>/manifest.json; execution.jsonl; evidence-verify.json.
- [ ] **Điều kiện PASS:** Không ghi đè im lặng; chỉ ra file hash sai hoặc thiếu.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Ghi run mới, lock, hash chain và tamper/concurrent tests đạt; crash/power-loss durability chưa thử.

**Chứng cứ:** EvidenceTest; FileEvidenceRepository. Hồ sơ artifacts/AX-P03-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P03-05 — Dataset registry và split

- [x] **Triển khai bắt buộc:** DatasetImporter, Validator, Manifest, Deduplicator; license/provenance, train/validation/test problem-disjoint nếu nghiên cứu tổng quát hóa, tránh leak theo cùng problem/solution lineage.
- [x] **Kiểm thử/đo:** Dữ liệu trùng, nhãn thiếu, license unknown; split chạy lại cùng seed có hash như nhau.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P03-05/` chứa datasets/*/manifest.json; dataset-quality.json; split-report.json.
- [x] **Điều kiện PASS:** Mỗi dữ liệu có nguồn, license, checksum; split leakage check đạt.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Dataset validation/import và split theo component problem-lineage đạt trên fixture có license/provenance/hash.

**Chứng cứ:** DatasetRegistryTest. Hồ sơ artifacts/AX-P03-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P03-06 — CLI quản trị problem/dataset/evidence

- [ ] **Triển khai bắt buộc:** problem validate/list, dataset import/validate/split, evidence inspect/verify với output JSON và exit code rõ.
- [ ] **Kiểm thử/đo:** CLI integration tests valid/invalid; minh chứng không cần service server.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-06/` chứa cli-data-smoke.log; cli-data-tests.xml.
- [ ] **Điều kiện PASS:** Các lệnh hoạt động offline, output JSON hợp lệ.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Problem/evidence CLI đã chạy; dataset service đã kiểm thử, chưa chạy hết tổ hợp CLI dataset offline.

**Chứng cứ:** DataCommands; DatasetRegistryTest; cli logs. Hồ sơ artifacts/AX-P03-06/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P03**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 1/6; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P03-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P04 — AST, CFG & Semantic Static Analysis

**Mục tiêu:** Tạo analyzer C++ dựa Clang; đo hiệu quả so với Regex V2, không nhận diện quá mức độ chắc chắn.  
**Điều kiện đầu vào:** P03 schema/evidence; worker analyzer giới hạn tài nguyên như P02.  
**Đầu ra giai đoạn:** Clang adapter, đặc trưng AST/CFG và diagnostic có bằng chứng.  
**Stage gate:** Project C++ nhiều file phân tích được trong phạm vi hỗ trợ; đo precision/recall/F1/FPR trên nhãn độc lập.

#### TASK AX-P04-01 — Clang LibTooling adapter

- [ ] **Triển khai bắt buộc:** Tool C++ trong tools/clang-analyzer xuất JSON versioned từ compile_commands; compile flags, macro/template/TU errors, source range; chạy cách ly.
- [ ] **Kiểm thử/đo:** Fixtures function overload, macro, template, include, source invalid; JSON validation.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-01/` chứa ast-analysis.json; clang-adapter-tests.xml; compile_commands.json.
- [ ] **Điều kiện PASS:** Không crash với source lỗi; unsupported/partial có trạng thái và diagnostics.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Có LibTooling tool C++ và CMake/Dockerfile; chưa build hoặc chạy vì thiếu runtime/toolchain image.

**Chứng cứ:** tools/clang-analyzer; analyze-blocked CLI. Hồ sơ artifacts/AX-P04-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P04-02 — AST feature extractor

- [ ] **Triển khai bắt buộc:** Số hàm, kiểu, vòng lặp, nhánh, con trỏ, độ sâu lồng, complexity; canonicalize source paths; định nghĩa tính complexity.
- [ ] **Kiểm thử/đo:** Golden AST fixtures có expected counts từ người gán nhãn.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-02/` chứa ast-features.json; feature-golden-tests.xml.
- [ ] **Điều kiện PASS:** Các đặc trưng khớp gold labels theo tolerance đã công bố.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Source trích function/loop/branch/pointer/nesting/complexity; chưa đối chiếu golden labels bằng Clang.

**Chứng cứ:** tools/clang-analyzer/main.cpp. Hồ sơ artifacts/AX-P04-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P04-03 — CFG & call graph

- [ ] **Triển khai bắt buộc:** Basic block, edges, entry/exit, unreachable, missing return ở giới hạn Clang hỗ trợ, call graph một phần; DOT/JSON.
- [ ] **Kiểm thử/đo:** Golden graph fixtures có vòng lặp, exceptions, recursion, early return.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-03/` chứa cfg.json; cfg.dot; cfg-fixture-results.json.
- [ ] **Điều kiện PASS:** Đúng node/edge kỳ vọng; case partial không bị báo confirmed.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Source xây CFG block/edge và direct calls; chưa có graph runtime/golden proof.

**Chứng cứ:** tools/clang-analyzer/main.cpp. Hồ sơ artifacts/AX-P04-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P04-04 — Diagnostic rules và taxonomy

- [ ] **Triển khai bắt buộc:** Rule checks proof vs possible: divide-by-zero, uninitialized, out-of-bounds, missing return, complexity/structure; mỗi finding có evidence ID và source span.
- [ ] **Kiểm thử/đo:** Precision fixtures gồm true/false positives và macros; check severity/confidence.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-04/` chứa static-findings.json; diagnostic-rules-tests.xml.
- [ ] **Điều kiện PASS:** CONFIRMED/POTENTIAL/STYLE rõ, có vị trí source; không tự biến style thành CE.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Tool thu compiler diagnostics có source location, chưa có bộ diagnostic rules đầy đủ và precision fixtures.

**Chứng cứ:** DiagnosticCollector; feature-matrix.md. Hồ sơ artifacts/AX-P04-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P04-05 — Benchmark Regex vs AST

- [ ] **Triển khai bắt buộc:** Freeze benchmark gán nhãn, giữ Regex làm baseline; đánh giá trên held-out projects, có coverage/supported ratio và các nhóm macro/template.
- [ ] **Kiểm thử/đo:** Precision, recall, F1, FPR, 95% CI; lưu confusion matrix, case analysis.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-05/` chứa experiments/RQ3/raw.csv; RQ3-analysis.md.
- [ ] **Điều kiện PASS:** Có kết quả đo được và giới hạn; không chỉ demo vài file.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chưa có held-out projects gán nhãn để so Regex và AST.

**Chứng cứ:** experiments/RQ3/experiment.yaml. Hồ sơ artifacts/AX-P04-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P04**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 0/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P04-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P05 — Adaptive Test Generation

**Mục tiêu:** Sinh input hợp lệ và expected đã được kiểm chứng, tối giản test lỗi.  
**Điều kiện đầu vào:** P03 problem+oracle+evidence, P02 sandbox.  
**Đầu ra giai đoạn:** Generator, property/metamorphic engine, oracle verifier, shrinker.  
**Stage gate:** Cùng seed+version cho cùng test hashes; generated grading test chỉ được phê duyệt sau verification.

#### TASK AX-P05-01 — Constraint-aware generators

- [ ] **Triển khai bắt buộc:** Integer, float, string, array, matrix, tree/graph theo schema; boundary/random/combinatorial/adversarial; deterministic seed.
- [ ] **Kiểm thử/đo:** 1000-case sample: constraints always true, distributions documented; same seed=>same generated test hashes.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-01/` chứa generated-tests/manifest.json; constraint-tests.xml.
- [ ] **Điều kiện PASS:** Không input invalid; generation có reason/seed và phân bố.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. 1000 integer-array cases hợp lệ và lặp seed cùng hash; float/string/matrix/tree/graph chưa hỗ trợ.

**Chứng cứ:** ProblemAndGeneratorTest.oneThousandGeneratedCasesValidAndRepeatable. Hồ sơ artifacts/AX-P05-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P05-02 — Property-based testing

- [ ] **Triển khai bắt buộc:** Thư viện property theo problem và preconditions, ví dụ max, sorted multiset, permutation; chống property quá yếu.
- [ ] **Kiểm thử/đo:** Reference solutions đúng phải pass; seeded incorrect submissions vi phạm được phát hiện và lưu counterexample.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-02/` chứa property-evaluation.json; property-tests.xml.
- [ ] **Điều kiện PASS:** Mỗi property có proof/rationale hoặc review; không gắn nhãn proof of correctness.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Có properties/dual oracle cho COUNT_DISTINCT; chưa chạy incorrect C++ submissions trong sandbox.

**Chứng cứ:** CountDistinct; ProblemAndGeneratorTest. Hồ sơ artifacts/AX-P05-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P05-03 — Metamorphic engine

- [ ] **Triển khai bắt buộc:** Quan hệ per-problem, source/follow-up, điều kiện áp dụng và expected relation; versioning và chain depth limits.
- [ ] **Kiểm thử/đo:** COUNT_DISTINCT hoán vị và duplicate invariance; trường hợp invalid transform bị reject.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-03/` chứa metamorphic-run.json; relation-fixtures.xml.
- [ ] **Điều kiện PASS:** Relation verification chạy cả nguồn và follow-up; ghi evidence relation IDs.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Hoán vị và thêm duplicate giữ cardinality qua unit test; chưa chạy cả hai chương trình thực với relation evidence.

**Chứng cứ:** metamorphicRelationsPreserveDistinctCount. Hồ sơ artifacts/AX-P05-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P05-04 — Oracle validation gate

- [ ] **Triển khai bắt buộc:** Chạy oracle trong sandbox, so khớp output reference và independent reference nếu có; xử lý non-deterministic/floating cases.
- [ ] **Kiểm thử/đo:** Đối chiếu oracle sai có intentional bug, timeout, exception; generated test quarantine.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-04/` chứa verified-tests/; oracle-audit.json.
- [ ] **Điều kiện PASS:** Test chưa verify tuyệt đối không được đưa vào official test suite.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Generated tests research-only, suite hash approval được kiểm tra; external reference sandbox gate chưa có.

**Chứng cứ:** unapprovedSuiteRejected; generate-1000 CLI. Hồ sơ artifacts/AX-P05-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P05-05 — Shrinker và failure replay

- [ ] **Triển khai bắt buộc:** Delta debugging/shrinker cho integer/array/string; kiểm tra constraints sau từng biến đổi và giữ cùng failure predicate.
- [ ] **Kiểm thử/đo:** WA input lớn được rút gọn và phát lại; failure không tái hiện thì từ chối output minimized.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-05/` chứa minimized-failures.json; shrink-replay-tests.xml.
- [ ] **Điều kiện PASS:** Đầu ra nhỏ hơn theo metric được định nghĩa; lỗi vẫn tái hiện và có original/minimized hashes.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Array shrinker giữ failure predicate/constraints/attempt budget; secure CLI replay, integer/string shrink chưa hoàn tất.

**Chứng cứ:** shrinkRetainsFailureAndConstraint; flakyFailureCannotBeMinimized. Hồ sơ artifacts/AX-P05-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P05**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 0/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P05-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P06 — Mutation-guided & Cost-aware Optimization

**Mục tiêu:** Tối ưu lựa chọn test theo ngân sách khi không biết trước lỗi thật; đánh giá bằng mutants/held-out faults.  
**Điều kiện đầu vào:** P05 sinh test, P03 registry, P02 runner, dữ liệu đúng đã kiểm chứng.  
**Đầu ra giai đoạn:** Mutant engine, kill matrix, test selectors, ablation định lượng.  
**Stage gate:** So sánh fixed/random/greedy/adaptive trên cùng ngân sách, seed và held-out problems; công bố surviving/equivalent/invalid mutants.

#### TASK AX-P06-01 — Mutation operators

- [ ] **Triển khai bắt buộc:** Arithmetic, relational, logical, constant, boundary, statement; sinh mutant từ source đúng; capture mutant provenance, compile status; Mull nếu môi trường hỗ trợ.
- [ ] **Kiểm thử/đo:** Kiểm tra operator fixtures, 0 mutants, non-compiling mutant, duplicate mutant và equivalence suspicion.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-01/` chứa mutants/manifest.json; mutation-generator-tests.xml.
- [ ] **Điều kiện PASS:** Mutant được phân loại COMPILED/INVALID/POSSIBLY_EQUIVALENT; không tính invalid vào denominator.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chưa có mutation operators và phân loại mutant sau compile; lệnh trả UNSUPPORTED.

**Chứng cứ:** unsupported-mutation CLI. Hồ sơ artifacts/AX-P06-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P06-02 — Kill matrix và mutation score

- [ ] **Triển khai bắt buộc:** Test × mutant records dựa execution evidence; distinguish killed/survived/timeout/infra/error; track setup/run cost.
- [ ] **Kiểm thử/đo:** Ma trận fixture biết trước kết quả; hash test-mutant match; fail-closed với missing data.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-02/` chứa mutation-matrix.jsonl; mutation-score.json.
- [ ] **Điều kiện PASS:** Không biến infrastructure error thành mutant killed; score định nghĩa rõ denominator.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chưa có kill matrix dựa trên execution evidence; không tính mutation score giả.

**Chứng cứ:** mutation matrix help; feature-matrix.md. Hồ sơ artifacts/AX-P06-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P06-03 — Baseline selectors

- [x] **Triển khai bắt buộc:** Random, fixed, boundary-first, greedy kill coverage, cost-aware greedy; deterministic tie-break và avoid test leakage.
- [x] **Kiểm thử/đo:** Unit tests ví dụ nhỏ có optimal greedy kiểm được; budget enforcement.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P06-03/` chứa test-selection.json; selector-tests.xml.
- [x] **Điều kiện PASS:** Không vượt budget được định nghĩa; mỗi test selected có reason.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. 5 baseline selectors có budget và tie-break/seed; ca nhỏ kiểm tra coverage và chi phí đạt.

**Chứng cứ:** SelectionSimilarityTest. Hồ sơ artifacts/AX-P06-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P06-04 — Adaptive selector nâng cao

- [ ] **Triển khai bắt buộc:** Online update sau mỗi quan sát, diversity/cost features, optional bandit chỉ khi justified; tách estimated reward khỏi held-out fault labels.
- [ ] **Kiểm thử/đo:** Simulated replay với stationary/nonstationary cases; seed consistency, no training/test leakage.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-04/` chứa selection-trace.jsonl; adaptive-selector-tests.xml.
- [ ] **Điều kiện PASS:** Đánh giá trên data chưa dùng tune; uncertainty được ghi và policy tái lập.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Online family posterior/update có unit test; chưa đánh giá stationary/nonstationary hoặc held-out faults.

**Chứng cứ:** AdaptiveSelector; adaptiveUpdatesOnlyDispatchedArm. Hồ sơ artifacts/AX-P06-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P06-05 — Ablation và significance

- [ ] **Triển khai bắt buộc:** Run B0–B6/A0–A5 trên budgets, seeds, problem categories; đánh giá fault recall, time-to-first-failure, mutation score và runtime overhead.
- [ ] **Kiểm thử/đo:** Paired comparison, CI, effect size, failure cases, per-problem aggregation.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-05/` chứa experiments/RQ1-RQ2/raw/; RQ1-RQ2-report.md.
- [ ] **Điều kiện PASS:** Có bảng thực nghiệm định lượng; kết luận chỉ trong phạm vi dữ liệu đo.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Ablations và significance chưa có raw runs, CI hoặc effect size.

**Chứng cứ:** experiments/RQ1; experiments/RQ2. Hồ sơ artifacts/AX-P06-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P06**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 1/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P06-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P07 — Robust Multi-layer Code Similarity

**Mục tiêu:** Gợi ý cặp mã cần xem xét với evidence, không kết luận đạo văn hoặc áp dụng trừ điểm.  
**Điều kiện đầu vào:** P04 AST/CFG, P02 sandbox, dataset lineage P03.  
**Đầu ra giai đoạn:** Winnowing baseline, token/AST/CFG/behavior similarity, fusion có benchmark.  
**Stage gate:** Precision/recall/PR-AUC/FPR và cost trên positive/negative pairs độc lập; mỗi cảnh báo có evidence.

#### TASK AX-P07-01 — Token similarity & Winnowing baseline

- [ ] **Triển khai bắt buộc:** Dùng tokenizer C++ có source spans, normalize identifiers, ignore instructor templates, preserve fingerprint locations và cấu hình k/w.
- [ ] **Kiểm thử/đo:** Test rename identifiers, comments/format, short code, multi-file and unrelated programs.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-01/` chứa similarity-token.json; winnowing-baseline.csv.
- [ ] **Điều kiện PASS:** Có highlighted spans và reproducible fingerprint hashes.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Token Winnowing SHA-256 có spans, raw string/comment/rename/short-code tests; lexer hữu hạn, chưa benchmark corpus.

**Chứng cứ:** TokenSimilarity; SelectionSimilarityTest. Hồ sơ artifacts/AX-P07-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P07-02 — AST similarity

- [ ] **Triển khai bắt buộc:** Canonical AST, subtree features, approximate tree distance, handling parse failure/cost limits.
- [ ] **Kiểm thử/đo:** Unit pairs: rename/split functions/control structure changes; negative independent same-task samples.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-02/` chứa similarity-ast.json; ast-similarity-tests.xml.
- [ ] **Điều kiện PASS:** Score 0..1, provenance model version; unsupported không bị coi 0.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chưa có canonical AST distance; score giữ null.

**Chứng cứ:** TokenSimilarity.compareFiles. Hồ sơ artifacts/AX-P07-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P07-03 — CFG similarity

- [ ] **Triển khai bắt buộc:** Graph signatures and structural distance, robust to formatting; explain when equivalent algorithms cause similarity.
- [ ] **Kiểm thử/đo:** CFG pairs simple loops/recursion/refactoring; test false positives.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-03/` chứa similarity-cfg.json; cfg-similarity-tests.xml.
- [ ] **Điều kiện PASS:** Bằng chứng structural features, supported status rõ.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chưa có graph signature distance; score giữ null.

**Chứng cứ:** TokenSimilarity.compareFiles. Hồ sơ artifacts/AX-P07-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P07-04 — Behavioral probes

- [ ] **Triển khai bắt buộc:** Generate verified common inputs; sandbox run pairs and record trace signatures; không dùng output similarity làm plagiarism proof.
- [ ] **Kiểm thử/đo:** Independent correct solutions same behavior vs transformed source; resource limits.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-04/` chứa behavioral-similarity.jsonl; probe-manifest.json.
- [ ] **Điều kiện PASS:** Có caveat functional equivalence; missing probe does not imply different.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Behavioral probes cần hai chương trình chạy sandbox; chưa có runtime.

**Chứng cứ:** feature-matrix.md. Hồ sơ artifacts/AX-P07-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P07-05 — Fusion và calibration

- [ ] **Triển khai bắt buộc:** Weighted baseline + calibrated fusion; train split giữ problem/lineage disjoint, threshold selection trên validation, freeze trước test.
- [ ] **Kiểm thử/đo:** Score distributions, calibration analysis, threshold sensitivity, bootstrapped CI.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-05/` chứa fusion-model.json; calibration-report.md.
- [ ] **Điều kiện PASS:** Không tune trên test; audit weights/model version.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chưa huấn luyện hoặc calibration fusion, không tạo fusion score.

**Chứng cứ:** experiments/RQ4/experiment.yaml. Hồ sơ artifacts/AX-P07-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P07-06 — Benchmark vs JPlag

- [ ] **Triển khai bắt buộc:** Positive lineage pairs, independent negative pairs same task; JPlag/Winnowing/AST/hybrid; track FPR và processing cost.
- [ ] **Kiểm thử/đo:** PR-AUC, precision, recall, F1, FPR, held-out transformation groups và false-positive case study.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-06/` chứa experiments/RQ4/raw.csv; RQ4-report.md.
- [ ] **Điều kiện PASS:** Có comparison hợp lệ; không gắn nhãn đạo văn tự động.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Chưa có JPlag và positive/negative lineage benchmark độc lập.

**Chứng cứ:** experiments/RQ4/experiment.yaml. Hồ sơ artifacts/AX-P07-06/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P07**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 0/6; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P07-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P08 — Evidence-grounded Feedback

**Mục tiêu:** Đưa ra phản hồi có bằng chứng, phân biệt lỗi quan sát được với giả thuyết nguyên nhân; AI tùy chọn.  
**Điều kiện đầu vào:** P03 evidence; P04 diagnostic; P05 failure minimization.  
**Đầu ra giai đoạn:** Error taxonomy, rule feedback VI/EN, AI adapter optional, verification and expert evaluation.  
**Stage gate:** Offline rule feedback hoạt động; 100% confirmed claims tham chiếu evidence hợp lệ hoặc bị gắn uncertain/rejected.

#### TASK AX-P08-01 — Error taxonomy

- [ ] **Triển khai bắt buộc:** Phân loại CE/WA/TLE/MLE/OLE/UB/structural/IO/inconclusive, severity và evidence type; phân biệt observation, hypothesis và advice.
- [ ] **Kiểm thử/đo:** Test mapping status, overlapping diagnoses, missing evidence.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P08-01/` chứa schemas/feedback-v1.json; taxonomy-tests.xml.
- [ ] **Điều kiện PASS:** Không có root-cause claim khi chỉ có output mismatch.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Tách observation/verdict và không suy root cause từ WA; chưa đủ taxonomy structural/UB/IO chuyên sâu.

**Chứng cứ:** RuleFeedback; fabricatedFeedbackRejected. Hồ sơ artifacts/AX-P08-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P08-02 — Rule-based feedback VI/EN

- [ ] **Triển khai bắt buộc:** Template cho compiler diagnostics, WA minimized counterexample, resource limits, sanitizer, AST findings; chính sách ẩn expected/secret tests.
- [ ] **Kiểm thử/đo:** Golden feedback snapshots; localization; privacy leakage checks.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P08-02/` chứa feedback-rules/; feedback-snapshots/.
- [ ] **Điều kiện PASS:** Chạy offline; chính xác và không tiết lộ test bí mật ngoài policy.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Rules VI/EN offline và privacy tests đạt; compiler/sanitizer/counterexample templates chưa đầy đủ.

**Chứng cứ:** RuleFeedback; EvidenceTest. Hồ sơ artifacts/AX-P08-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P08-03 — Optional AI adapter

- [x] **Triển khai bắt buộc:** AI provider abstraction; strict evidence-only prompt, token budget, redaction, model/version config, no scoring effect; safe against untrusted comments.
- [x] **Kiểm thử/đo:** Injected fake provider, prompt injection fixtures, network disabled mode; missing API key graceful fallback.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P08-03/` chứa ai-provider-config.example.yaml; ai-adapter-tests.xml.
- [x] **Điều kiện PASS:** Không yêu cầu API cho grade; dữ liệu cá nhân không gửi nếu chưa cho phép.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Optional AI SPI mặc định không gọi provider; whitelist dữ liệu, fake provider, hallucination rejection và fallback đạt.

**Chứng cứ:** AiAdapterTest. Hồ sơ artifacts/AX-P08-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P08-04 — Feedback verification

- [x] **Triển khai bắt buộc:** Verify evidence IDs, source range, verdict consistency; filter unsupported claims; separate confirmed observations vs plausible root causes.
- [x] **Kiểm thử/đo:** Hallucinated file/line/test IDs, contradictory output, unsafe advice; report rejection reason.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P08-04/` chứa feedback-verification.json; verification-tests.xml.
- [x] **Điều kiện PASS:** Confirmed factual claim có chứng cứ; unsupported flagged; không bảo đảm 100% AI truth.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Confirmed observation chỉ nhận ID/verdict/message whitelist khớp evidence; claim bịa bị từ chối.

**Chứng cứ:** OrchestrationTest; AiAdapterTest. Hồ sơ artifacts/AX-P08-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P08-05 — Expert evaluation

- [ ] **Triển khai bắt buộc:** So F0–F3 theo factual accuracy, unsupported claim rate, actionability và usefulness có rubric đánh giá; double-review subset.
- [ ] **Kiểm thử/đo:** Blind independent reviewers, disagreement resolution, confidence intervals; consent/data protection.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P08-05/` chứa experiments/RQ5/reviews.csv; RQ5-report.md.
- [ ] **Điều kiện PASS:** Thống kê có mẫu/CI, không tự tuyên bố AI tốt hơn trước khi thử nghiệm.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Chưa có blind expert review, người đánh giá hoặc usefulness labels.

**Chứng cứ:** experiments/RQ5/experiment.yaml. Hồ sơ artifacts/AX-P08-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P08**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 2/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P08-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P09 — Fairness, Rubric & Reliability

**Mục tiêu:** Rubric versioned, minh bạch, chấm ổn định và so sánh với điểm người chấm.  
**Điều kiện đầu vào:** P03 evidence, P02 benchmark isolation, P05 verified tests.  
**Đầu ra giai đoạn:** Scoring engine, calibration, reliability/fairness analysis và audit commands.  
**Stage gate:** Mỗi điểm có score breakdown/rubric ID; sandbox/oracle error không trừ điểm; kiểm chứng agreement với expert.

#### TASK AX-P09-01 — Rubric Engine

- [ ] **Triển khai bắt buộc:** RubricDefinition/Validator/ScoreBreakdown/ScoringPolicy; weights, max score, caps, penalty policy, rounding; exclude unsupported criteria.
- [ ] **Kiểm thử/đo:** Unit tests weights invalid/sum, max, correctness=0, rubric version change, missing evidence.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-01/` chứa rubric-v1.yaml; rubric-tests.xml; score-breakdown.json.
- [ ] **Điều kiện PASS:** Trọng số thay config là điểm đổi như quy tắc; không hardcode 60/15/15/10.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Weights/max/rounding/missing-policy cấu hình được; cap/penalty engine mở rộng chưa hoàn tất.

**Chứng cứ:** ContractTest; OrchestrationTest. Hồ sơ artifacts/AX-P09-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P09-02 — Performance calibration

- [ ] **Triển khai bắt buộc:** Tách startup, wall, CPU, peak RAM; release profile pinning, repeated measures, calibration tasks; bỏ 150ms magic constant.
- [ ] **Kiểm thử/đo:** Controlled runs idle/load; distribution and sensitivity around thresholds.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-02/` chứa calibration-manifest.json; performance-metrics.csv.
- [ ] **Điều kiện PASS:** Không so timing từ runner khác/ASan; overhead được công bố chứ không trừ tùy ý.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Đã bỏ trừ 150 ms và không suy CPU/RSS; chưa đo startup calibration trên Docker thật.

**Chứng cứ:** everyTestUsesInjectedSandboxRunner; report limitations. Hồ sơ artifacts/AX-P09-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P09-03 — Reliability evaluation

- [ ] **Triển khai bắt buộc:** Replay same configs multiple times; detect flaky tests, near-boundary TLE, order effects, environment drift, compiler disagreement.
- [ ] **Kiểm thử/đo:** N ≥ number preregistered repeats, stability fraction, disagreement report and diagnostics.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-03/` chứa reliability-report.json; repeats.csv.
- [ ] **Điều kiện PASS:** Correctness variation được cảnh báo; không gộp INFRA errors thành fail.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Repeat CLI ghi 0 supported khi Docker thiếu; chưa có N correctness repeats thực.

**Chứng cứ:** reliability-observed/reliability.json. Hồ sơ artifacts/AX-P09-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P09-04 — Human grader agreement

- [ ] **Triển khai bắt buộc:** Rubric calibration with at least two experts on subset if possible, adjudicated reference; measure MAE, rank agreement, weighted kappa appropriately.
- [ ] **Kiểm thử/đo:** Blind samples and confidentiality; bootstrap CI, subgroup error, false penalties.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-04/` chứa grade-reference.csv; RQ7-analysis.md.
- [ ] **Điều kiện PASS:** Có signed reference provenance; không chỉ báo correlation để kết luận fairness.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Chưa có điểm reference từ người chấm độc lập; chưa đo MAE/kappa/fairness.

**Chứng cứ:** experiments/RQ7/experiment.yaml. Hồ sơ artifacts/AX-P09-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P09-05 — Grade explain/replay/compare

- [ ] **Triển khai bắt buộc:** Commands explain/replay/compare; evidence diff và rubric/test/compiler drift; audit authorization constraints.
- [ ] **Kiểm thử/đo:** Tampered evidence, changed problem and rubric, missing compiler digest produce mismatch.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-05/` chứa audit-diff.json; cli-audit-tests.xml.
- [ ] **Điều kiện PASS:** Có lý do thay đổi điểm; replay bất khả thi nói rõ nguyên nhân.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Explain/compare/verified replay có code và hash guards; replay actual image còn bị chặn.

**Chứng cứ:** GradeCommand; grade-explain CLI; EvidenceTest. Hồ sơ artifacts/AX-P09-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P09**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 0/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P09-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P10 — Unified CLI Integration

**Mục tiêu:** Điều phối tất cả chức năng trong một CLI offline, hỗ trợ batch, resume và report exporters.  
**Điều kiện đầu vào:** P04–P09 tối thiểu L2 cho những lệnh công bố sẵn sàng.  
**Đầu ra giai đoạn:** Lệnh doctor/config/problem/dataset/grade/analyze/test/mutation/similarity/feedback/reliability/research/evidence/report.  
**Stage gate:** E2E COUNT_DISTINCT qua secure build→grade→evidence→feedback→export; batch không có GUI/server.

#### TASK AX-P10-01 — Complete command tree

- [ ] **Triển khai bắt buộc:** Implement toàn bộ subcommands theo spec; feature capabilities AVAILABLE/EXPERIMENTAL/UNSUPPORTED; backwards-compatible aliases.
- [ ] **Kiểm thử/đo:** CLI help smoke, parser tests, valid and invalid args, stdout/stderr separation.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-01/` chứa docs/cli-reference.md; command-contract-tests.xml.
- [ ] **Điều kiện PASS:** Mọi advertised command có help & exit; không silently no-op.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Toàn bộ nhánh quảng bá có help/status/exit; nhiều capability nghiên cứu trả UNSUPPORTED rõ ràng.

**Chứng cứ:** CliTest.everyAdvertisedSubcommandHasWorkingHelp. Hồ sơ artifacts/AX-P10-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P10-02 — Secure grade vertical slice

- [ ] **Triển khai bắt buộc:** COUNT_DISTINCT from ZIP→schema→sandbox compile→fixed/generated authorized→rubric→feedback→evidence.
- [ ] **Kiểm thử/đo:** Fixtures AC/WA/CE/TLE/RE/MLE/OLE; verify run manifest and grade.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-02/` chứa samples/count-distinct-run/; e2e-results.json.
- [ ] **Điều kiện PASS:** End-to-end được chứng minh bằng run evidence thực; không dùng mock để nghiệm thu E2E.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. COUNT_DISTINCT chỉ chứng minh nhánh daemon off, chưa có secure compile-run E2E AC/WA/CE/TLE.

**Chứng cứ:** DockerIntegrationTest skipped; observed-daemon-off. Hồ sơ artifacts/AX-P10-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P10-03 — Batch grading + resume

- [ ] **Triển khai bắt buộc:** Workspace isolation, bounded --workers, checkpoint, idempotent retries, cancellation cleanup; report per student.
- [ ] **Kiểm thử/đo:** Batch mixed success/fail, interruption/resume, duplicate IDs, concurrency and cache isolation.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-03/` chứa batch-summary.json; batch-results.csv; resume-tests.xml.
- [ ] **Điều kiện PASS:** Một bài lỗi không làm hỏng batch; không leak dữ liệu giữa bài.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Batch workers/resume có code; 2 bài daemon-off và retry được ghi riêng, chưa có mixed verdict/interrupt Docker.

**Chứng cứ:** batch-observed; LocalBatchFacade. Hồ sơ artifacts/AX-P10-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P10-04 — Exporters and formats

- [x] **Triển khai bắt buộc:** JSON/JSONL/Markdown/CSV/SARIF hợp lệ, HTML tĩnh tùy chọn; schema version, privacy masking, quiet/debug.
- [x] **Kiểm thử/đo:** Schema validation; CSV escaping; SARIF location structure; unicode paths.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P10-04/` chứa export-fixtures/; report-export-tests.xml.
- [x] **Điều kiện PASS:** Kết quả CLI machine-readable, Markdown dễ đọc, không phụ thuộc Excel/core.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. JSON/JSONL/Markdown/CSV/SARIF exporters đã kiểm tra cấu trúc và privacy, không phụ thuộc Excel.

**Chứng cứ:** EvidenceTest; export CLI logs. Hồ sơ artifacts/AX-P10-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P10-05 — Operational doctor/CI

- [ ] **Triển khai bắt buộc:** Doctor Java, Docker, Clang, image digest, seccomp/cgroup support; dry-run and config validation, Windows PowerShell/Linux CI.
- [ ] **Kiểm thử/đo:** Run doctor with daemon off, missing compiler, valid env; CI pipeline on supported runners.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-05/` chứa doctor-report.json; ci-smoke.log.
- [ ] **Điều kiện PASS:** Thiếu dependency trả đúng code; không giả vờ security policy đang active.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Doctor báo đúng BLOCKED; có CI Linux/Windows, chưa chạy GitHub runners hoặc inspect đầy đủ security thực.

**Chứng cứ:** doctor.stdout; .github/workflows/ci.yml. Hồ sơ artifacts/AX-P10-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P10**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 1/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P10-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P11 — Scientific Benchmark & Experimental Evaluation

**Mục tiêu:** Đánh giá 8 RQ có baseline, hold-out, CI/effect size, ablation và raw evidence tái lập.  
**Điều kiện đầu vào:** P10 stable integrated CLI; cố định protocol trước khóa dữ liệu test.  
**Đầu ra giai đoạn:** Experiment configs, raw data, tables, figures và các kết luận kèm giới hạn.  
**Stage gate:** Có dữ liệu nguồn và replay được ít nhất 1 experiment; mọi kết luận nối được với experiment IDs, CI và assumptions.

#### TASK AX-P11-01 — Preregister RQs và metrics

- [x] **Triển khai bắt buộc:** RQ1–RQ8 xác định hypothesis, primary/secondary metric, baseline, dataset split, sample size rationale và decision rule trước chạy.
- [x] **Kiểm thử/đo:** Review protocol: prereg version, evidence schema, treatment consistency.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P11-01/` chứa experiments/protocol-v1.md; experiments/RQ*/experiment.yaml.
- [x] **Điều kiện PASS:** Không thay primary metric hậu nghiệm mà không ghi amendment.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Có protocol 8 RQ, hypotheses/metrics/baselines/split/planned N/CI và seed trước thu dữ liệu nghiên cứu.

**Chứng cứ:** experiments/protocol-v1.md; RQ*/experiment.yaml. Hồ sơ artifacts/AX-P11-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P11-02 — Run baseline và ablation

- [ ] **Triển khai bắt buộc:** Chạy B0–B6, Regex vs AST, Winnowing/JPlag vs hybrid, feedback F0–F3, sandbox and grade reliability, sequential vs parallel.
- [ ] **Kiểm thử/đo:** Run IDs unique, hashes pinned, seed lists, repeated-run, infra failure not censored silently.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P11-02/` chứa experiments/RQ*/raw/*.jsonl; raw-manifest.json.
- [ ] **Điều kiện PASS:** Mỗi record có origin, missing reason, môi trường và supported flag.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Chưa có Docker, external corpus/labels/expert reference; không có raw research records.

**Chứng cứ:** RQ1-RQ8 experiment.yaml. Hồ sơ artifacts/AX-P11-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P11-03 — Statistical analysis

- [ ] **Triển khai bắt buộc:** Effect size, 95% CI, paired comparisons when appropriate, multiple testing plan, FPR denominators, bootstrap over independent units.
- [ ] **Kiểm thử/đo:** Recompute metrics from raw files; independent scripts and sanity checks, no data leakage.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P11-03/` chứa experiments/RQ*/processed/*.csv; statistical-analysis.ipynb-or-py.
- [ ] **Điều kiện PASS:** Có script tái lập bảng; plots không mâu thuẫn numbers.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** NOT_RUN. Có script paired analysis nhưng chưa có raw data độc lập để tính kết quả RQ.

**Chứng cứ:** scripts/analyze_paired.py. Hồ sơ artifacts/AX-P11-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P11-04 — Threats and negative results

- [ ] **Triển khai bắt buộc:** Phân tích construct/internal/external/conclusion validity; unsupported/timeout/oracle errors, selection bias, portability; công bố cases tệ hơn baseline.
- [ ] **Kiểm thử/đo:** Trace limitations to RQ and sensitivity analysis.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P11-04/` chứa docs/research/threats-to-validity.md; failure-casebook.md.
- [ ] **Điều kiện PASS:** Không kết luận quá phạm vi mẫu; không bỏ negative findings.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Đã phân tích threats, unsupported và negative environment findings; sensitivity study chưa chạy.

**Chứng cứ:** docs/research/threats-to-validity.md. Hồ sơ artifacts/AX-P11-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P11-05 — Reproduction package

- [ ] **Triển khai bắt buộc:** research reproduce đọc manifest, verify digest and availability, rerun benchmark representative; document external datasets/license.
- [ ] **Kiểm thử/đo:** Clean environment reproduce one sample run and compare deterministic verdict; explain non-deterministic timings.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P11-05/` chứa docs/reproducibility.md; reproduction-check.json.
- [ ] **Điều kiện PASS:** Người khác chạy được một RQ mẫu hoặc nhận blocker kiểm chứng được.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** BLOCKED. Core reproduction có hướng dẫn; chưa replay được RQ bằng sandbox/image/dataset thực.

**Chứng cứ:** docs/reproducibility.md. Hồ sơ artifacts/AX-P11-05/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P11**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 1/5; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P11-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


### P12 — Research Release, tài liệu và công bố

**Mục tiêu:** Đóng gói CLI và hồ sơ nghiên cứu sử dụng được ngoài máy phát triển.  
**Điều kiện đầu vào:** P11 results và implementation đã sign-off các capability công bố.  
**Đầu ra giai đoạn:** JAR/scripts, docs, SBOM, sample E2E, scientific report/release artifacts.  
**Stage gate:** Máy sạch chạy doctor+sample grade+research reproduce; không phụ thuộc GUI/web server hoặc tài nguyên bí mật.

#### TASK AX-P12-01 — Release packaging

- [ ] **Triển khai bắt buộc:** Signed/versioned artifacts nếu có quy trình, SHA256, launcher PowerShell/sh, Java 21 setup, Docker images pin digest; offline instructions.
- [ ] **Kiểm thử/đo:** Install clean Windows+WSL2 and Linux; verify jar help, doctor, sample grade.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P12-01/` chứa dist/; release-manifest.json; release-smoke.json.
- [ ] **Điều kiện PASS:** Các bản phát hành hash khớp, fail-closed và có compatibility notes.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Có JAR/hash/launchers và smoke Linux; chưa clean install Windows/WSL2 hoặc grade thực.

**Chứng cứ:** dist; jar-inventory.json; cli logs. Hồ sơ artifacts/AX-P12-01/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P12-02 — Security/privacy supply-chain

- [ ] **Triển khai bắt buộc:** SBOM, dependencies license, vulnerability audit with reviewed exceptions, dataset distribution permissions, PII scrub, no API keys.
- [ ] **Kiểm thử/đo:** Secret scanner, archive inventory, policy tests and artifact diff.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P12-02/` chứa sbom.json; release-security-review.md.
- [ ] **Điều kiện PASS:** Không phát hành dữ liệu hạn chế hoặc secrets; issues minh bạch.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Có runtime SBOM, notices và kiểm tra secrets heuristic; chưa vulnerability audit hoặc license sign-off độc lập.

**Chứng cứ:** sbom.json; release-security-review.md. Hồ sơ artifacts/AX-P12-02/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P12-03 — Tài liệu sử dụng/thiết kế

- [x] **Triển khai bắt buộc:** Getting started, install, CLI reference, schema, algorithms, security limits, testing methodology, feature matrix.
- [x] **Kiểm thử/đo:** Thực hiện từng hướng dẫn trong clean workspace; link/file/path checks.
- [x] **Bằng chứng phải xuất:** `artifacts/AX-P12-03/` chứa docs/*.md; docs/algorithms/*.md.
- [x] **Điều kiện PASS:** Lệnh minh họa chạy được ở version tương ứng, hoặc ghi rõ future/experimental.
- [x] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PASS. Tài liệu as-built ghi commands, schema, algorithms, feature matrix và blockers phù hợp bản hiện hành.

**Chứng cứ:** README.md; docs/*.md. Hồ sơ artifacts/AX-P12-03/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

#### TASK AX-P12-04 — Báo cáo nghiên cứu hoàn chỉnh

- [ ] **Triển khai bắt buộc:** Tổng hợp RQ1–RQ8, baseline, ablations, statistical analysis, threats, traceability và giáo dục; mọi phát biểu đo đạc phải có run IDs/citations.
- [ ] **Kiểm thử/đo:** Cross-check tables with raw results and code SHA; independent peer review.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P12-04/` chứa report/AutoGrader-X-Research.docx; artifact-index.md.
- [ ] **Điều kiện PASS:** Kết luận dựa evidence, không tự động công bố bài báo nếu chưa qua đánh giá.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


**Ghi nhận thực tế ngày 08/11/2026:** PARTIAL. Báo cáo đã được cập nhật theo evidence; RQ1–RQ8 và independent peer review chưa hoàn tất.

**Chứng cứ:** report/AutoGrader-X_BaoCao_CapNhat.docx. Hồ sơ artifacts/AX-P12-04/observed-results.json; commit 5f329d715680a0820e3fd9c038d71f337df697e3.

**PHIẾU NGHIỆM THU P12**

| Thuộc tính | Ghi nhận |
|---|---|
| Commit / version | 5f329d715680a0820e3fd9c038d71f337df697e3 / 0.3.0 |
| Số task PASS / tổng | 1/4; PASS cục bộ, không phải stage PASS |
| Stage gate actual | PARTIAL, chưa đủ toàn bộ điều kiện |
| Lệnh và môi trường | Maven/JDK 21; xem artifacts/verification và từng task |
| Evidence manifest | artifacts/AX-P12-xx/manifest.json |
| Blocker | Docker/Clang, corpus/labels và expert reference tùy task |
| Kết luận | PARTIAL; không tuyên bố nghiên cứu hoàn tất |


## 5. VERTICAL SLICE COUNT_DISTINCT (BUỘC CHỨNG MINH TRƯỚC KHI SCALE)

1. `problem validate` chặn schema sai, `COUNT_DISTINCT` hợp lệ được nhận.
2. `grade run` giải nén với archive limit; compiler và executable chạy trong sandbox, image digest ghi trong manifest.
3. Reference oracle độc lập xác minh expected; fixed suite version được duyệt; generated suite chỉ dùng grade nếu có phê duyệt.
4. AC/WA/CE/TLE/RE/MLE/OLE/INFRA fixtures tạo observed verdict và evidence đúng; grader không áp dụng host native fallback.
5. `evidence verify` kiểm tra hash và history; `grade explain` tái dựng component score; `feedback generate --provider rules` offline.
6. `report export --format markdown` xuất full score breakdown và provenance; replay cùng input/config thu correctness verdict ổn định hoặc báo drift.

### 5.1 Ví dụ output định dạng mong đợi (KHÔNG PHẢI RUN THỰC TẾ)

```json
{
  "runId": "example-not-executed",
  "status": "NOT_RUN",
  "problemId": "COUNT_DISTINCT",
  "expectedBehaviors": ["sandbox_compile", "evidence_verified", "rubric_explained"],
  "observedBehaviors": [],
  "validated": false,
  "reason": "Example contract only; no execution recorded"
}
```

## 6. NGHIÊN CỨU RQ1–RQ8: PROTOCOL VÀ ĐẦU RA BẮT BUỘC

| RQ | Baseline | Metrics phải thu | Điều kiện thiết kế công bằng | Evidence |
|---|---|---|---|---|
| RQ1 — Adaptive test selection | Fixed test, seeded random | Fault recall, time-to-first-failure; cost và test count | Pairs theo problem/submission; budgets định trước; repeated seeds | Bảng recall theo B; curve recall/cost; CI; failure cases |
| RQ2 — Đóng góp của mutation/metamorphic/cost-aware | A0–A5; mutation-guided alone | Mutation score (exclude invalid/equivalent uncertain), fault recall; runtime | Paired ablations cùng tập lỗi và ngân sách; frozen mutants | Ablation table; paired delta; overhead; interaction analysis |
| RQ3 — AST/CFG so với Regex | CppCodeAnalyzer Regex V2 | Precision, recall, F1, FPR, support rate | Ground truth manual; macro/template strata; report parser failures | Confusion matrix, FPR casebook, covered/unsupported counts |
| RQ4 — Hybrid similarity | Winnowing V2, JPlag | PR-AUC, recall@FPR target, precision, processing cost | Problem/lineage split; true origin pairs; independent same-task negatives | PR curves; thresholds frozen; false alarms; runtime |
| RQ5 — Verified Feedback | F0 status-only, F1 rules, F2 AI unverified | Factual accuracy, unsupported claims, expert usefulness | Blinded review; privacy; same evidence/known model and prompts | Expert rating table, error taxonomy, CI, bad-case analysis |
| RQ6 — Sandbox isolation/reproducibility | Trusted local fixture for cost ONLY; sandbox configurations | Security test pass rate, repeat consistency, startup/CPU/RAM overhead | Dedicated host; distinct environments; no hostile code host | Security checklist, cleanup table, performance distribution, limits |
| RQ7 — Grading fairness/reliability | Rubric V2, adjudicated instructor scores | MAE, agreement, weighted kappa if ordinal; flip/flaky rate | Diverse problem groups, blind experts, repeat runs | Score breakdown, subgroup MAE, agreement CI, false penalties |
| RQ8 — Scalability | Sequential grade, bounded parallel variants | Throughput, p50/p95/p99, peak RSS, failure rate | Controlled CPU/RAM/image warmup, N submissions, concurrency levels | Scalability curves; bottlenecks; tail latency; CI |

### RQ1: Adaptive test selection

- **Giả thuyết không (H0):** H0: Không cải thiện fault recall dưới cùng B so với fixed/random.
- **Đối chứng:** Fixed test, seeded random.
- **Metric:** Fault recall, time-to-first-failure; cost và test count.
- **Thiết kế:** Pairs theo problem/submission; budgets định trước; repeated seeds.
- **Cần viết trong Word:** Bảng recall theo B; curve recall/cost; CI; failure cases; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ1; không được tự kết luận H0 bị bác bỏ.

### RQ2: Đóng góp của mutation/metamorphic/cost-aware

- **Giả thuyết không (H0):** H0: Mỗi thành phần không cải thiện metric chính so với ablation tương ứng.
- **Đối chứng:** A0–A5; mutation-guided alone.
- **Metric:** Mutation score (exclude invalid/equivalent uncertain), fault recall; runtime.
- **Thiết kế:** Paired ablations cùng tập lỗi và ngân sách; frozen mutants.
- **Cần viết trong Word:** Ablation table; paired delta; overhead; interaction analysis; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ2; không được tự kết luận H0 bị bác bỏ.

### RQ3: AST/CFG so với Regex

- **Giả thuyết không (H0):** H0: Không cải thiện F1/FPR trên held-out C++ labeled corpus.
- **Đối chứng:** CppCodeAnalyzer Regex V2.
- **Metric:** Precision, recall, F1, FPR, support rate.
- **Thiết kế:** Ground truth manual; macro/template strata; report parser failures.
- **Cần viết trong Word:** Confusion matrix, FPR casebook, covered/unsupported counts; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ3; không được tự kết luận H0 bị bác bỏ.

### RQ4: Hybrid similarity

- **Giả thuyết không (H0):** H0: Hybrid không tốt hơn Winnowing/JPlag tại FPR mục tiêu.
- **Đối chứng:** Winnowing V2, JPlag.
- **Metric:** PR-AUC, recall@FPR target, precision, processing cost.
- **Thiết kế:** Problem/lineage split; true origin pairs; independent same-task negatives.
- **Cần viết trong Word:** PR curves; thresholds frozen; false alarms; runtime; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ4; không được tự kết luận H0 bị bác bỏ.

### RQ5: Verified Feedback

- **Giả thuyết không (H0):** H0: Verification không giảm unsupported claim rate/hữu ích so với baselines.
- **Đối chứng:** F0 status-only, F1 rules, F2 AI unverified.
- **Metric:** Factual accuracy, unsupported claims, expert usefulness.
- **Thiết kế:** Blinded review; privacy; same evidence/known model and prompts.
- **Cần viết trong Word:** Expert rating table, error taxonomy, CI, bad-case analysis; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ5; không được tự kết luận H0 bị bác bỏ.

### RQ6: Sandbox isolation/reproducibility

- **Giả thuyết không (H0):** H0: Sandbox không cải thiện isolation/replay hoặc có overhead vượt mức chấp nhận.
- **Đối chứng:** Trusted local fixture for cost ONLY; sandbox configurations.
- **Metric:** Security test pass rate, repeat consistency, startup/CPU/RAM overhead.
- **Thiết kế:** Dedicated host; distinct environments; no hostile code host.
- **Cần viết trong Word:** Security checklist, cleanup table, performance distribution, limits; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ6; không được tự kết luận H0 bị bác bỏ.

### RQ7: Grading fairness/reliability

- **Giả thuyết không (H0):** H0: Automated grades không đạt agreement/stability threshold đăng ký trước.
- **Đối chứng:** Rubric V2, adjudicated instructor scores.
- **Metric:** MAE, agreement, weighted kappa if ordinal; flip/flaky rate.
- **Thiết kế:** Diverse problem groups, blind experts, repeat runs.
- **Cần viết trong Word:** Score breakdown, subgroup MAE, agreement CI, false penalties; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ7; không được tự kết luận H0 bị bác bỏ.

### RQ8: Scalability

- **Giả thuyết không (H0):** H0: Parallel CLI không cải thiện throughput trong resource budget.
- **Đối chứng:** Sequential grade, bounded parallel variants.
- **Metric:** Throughput, p50/p95/p99, peak RSS, failure rate.
- **Thiết kế:** Controlled CPU/RAM/image warmup, N submissions, concurrency levels.
- **Cần viết trong Word:** Scalability curves; bottlenecks; tail latency; CI; kèm N, unit of analysis, mean/median tùy metric, CI95%, effect size, missing/timeout/unsupported counts, analysis giới hạn, link đến raw data.
- **Kết quả hiện tại:** `NOT_RUN` — chưa có data đo thực cho RQ8; không được tự kết luận H0 bị bác bỏ.

### 6.1 Quy tắc báo cáo số liệu nghiên cứu

- Trình bày `N_total`, `N_supported`, `N_excluded` và lý do cho mọi thí nghiệm; không chỉ báo số thành công.
- `time-to-first-failure` trên các runs không lỗi là right-censored; tránh trung bình đơn giản không điều chỉnh.
- Fault recall phải dựa nhãn lỗi/ground truth được xác minh; mutation score không đồng nhất với fault recall thực.
- CI bootstrap nên resample theo unit độc lập (problem/submission lineage), không chỉ theo test chạy lại cùng source.
- Với FPR ở similarity, negative pairs phải độc lập; threshold chốt từ validation trước test.
- Với RQ6, sandbox isolation là tập phép thử có giới hạn, không là chứng nhận bảo mật tuyệt đối; đánh đổi CPU/RAM phải đo trên cùng điều kiện.
- `fairness` gồm phân nhóm và phân tích false penalties; chỉ MAE/correlation không đủ.
- Với kết quả âm tính/không ý nghĩa thống kê, ghi rõ; không tự chọn seed tốt nhất.

## 7. MẪU BẢNG GHI NHẬN EXPECTED VS OBSERVED

| Requirement ID | Test/command | Expected | Observed | Evidence URI | Status |
|---|---|---|---|---|---|
| AX-P02-01-R1 | Test fake-runner dispatch | Mỗi testcase đi qua SandboxRunner | CHƯA CHẠY | — | NOT_RUN |
| AX-P02-03-R2 | Docker daemon off | SANDBOX_ERROR, không host fallback | CHƯA CHẠY | — | NOT_RUN |
| AX-P09-01-R1 | Change rubric weights | Score components đổi đúng policy | CHƯA CHẠY | — | NOT_RUN |

### 7.1 Mẫu `observed-results.json` chuẩn cho AI

```json
{
  "schemaVersion": 1,
  "taskId": "AX-P02-01",
  "status": "NOT_RUN",
  "commit": null,
  "environment": {"java": null, "maven": null, "docker": null},
  "requirements": [
    {"id": "AX-P02-01-R1", "expected": "All tests use SandboxRunner",
     "observed": null, "status": "NOT_RUN", "evidenceUris": []}
  ],
  "metrics": [],
  "limitations": ["This example is a template, not experimental evidence"]
}
```

### 7.2 Cách cập nhật báo cáo Word

Sau khi AI hoàn thành một task, chỉ chép số liệu từ `observed-results.json`, Surefire/Failsafe, `manifest.json` và raw `experiments/` vào đúng chương của báo cáo Word. **Không chép output mô phỏng**, không đổi `NOT_RUN` sang `PASS` chỉ do README nêu “implemented”. Trích source file:line, commit và testcase ID trong mỗi nhận định.

## 8. RESEARCH TRACEABILITY MATRIX

| Requirement | RQ | Code/module | Test | Experiment | Written conclusion |
|---|---|---|---|---|---|
| AX-P05/06 | RQ1, RQ2 | test-generation, mutation, selection | generator/selector & E2E | RQ1/RQ2 | Khi có data |
| AX-P04 | RQ3 | clang-analyzer, ast/cfg | AST golden fixtures | RQ3 | Khi có data |
| AX-P07 | RQ4 | similarity/fusion | pair benchmarks | RQ4 | Khi có data |
| AX-P08 | RQ5 | feedback/verification | hallucination/AI adapter | RQ5 | Khi có data |
| AX-P02 | RQ6 | sandbox/build/IO | security & replay | RQ6 | Khi có data |
| AX-P09 | RQ7 | rubric/reliability | rubric/evaluator | RQ7 | Khi có data |
| AX-P10 | RQ8 | batch orchestration | E2E/batch/concurrency | RQ8 | Khi có data |

## 9. GATE ĐỊNH NGHĨA HOÀN THÀNH CỦA TOÀN DỰ ÁN

- [ ] Full E2E multi-file C/C++ sandbox, không native fallback
- [ ] Generated/property/metamorphic/mutation/adaptive tests reproducible
- [ ] AST/CFG diagnostics có source spans và supported statuses
- [ ] Similarity multi-layer đánh giá độc lập, không trừng phạt tự động
- [ ] Feedback VI/EN offline và verified AI tùy chọn
- [ ] Rubric/audit/reliability kiểm toán được
- [ ] Evidence integrity, schema versions, source hashes, seed/image digests
- [ ] CLI Windows PowerShell/Linux CI, batch/resume, no GUI/server
- [ ] RQ1–RQ8 có measured raw data, baselines, CI, ablations, negative findings
- [ ] Independent clean-machine reproducibility và tài liệu có lệnh kiểm chứng

**Quyết định đóng gói:** Chỉ phát hành capability ở cấp `Verified` trở lên. Tuyên bố đóng góp nghiên cứu cần tối thiểu `Evaluated` và phân tích tính mới/giới hạn ở `Research-ready`. Chưa có dữ liệu đo thực → không tuyên bố AutoGrader-X hoàn thiện hay vượt baseline.

## 10. LỆNH LÀM VIỆC MẪU TRÊN WINDOWS / LINUX

Các lệnh `autograder ...` dưới đây là **target contract**, chưa xác minh tồn tại trên ZIP gốc. Chỉ chạy sau khi implement đúng giai đoạn.

```powershell
# Windows PowerShell (sau khi môi trường có Maven và Docker)
java -version
mvn -version
mvn -B -ntp clean verify
java -jar target/autograder-x-cli.jar doctor --format json
java -jar target/autograder-x-cli.jar problem validate problems/COUNT_DISTINCT.yaml
java -jar target/autograder-x-cli.jar grade run --submission samples/count-distinct.zip --problem problems/COUNT_DISTINCT.yaml --output workspace/runs/sample/
java -jar target/autograder-x-cli.jar evidence verify --run workspace/runs/sample/
```

```bash
# Linux shell: ví dụ sau khi đã build CLI và pin sandbox images
set -euo pipefail
mvn -B -ntp clean verify
java -jar target/autograder-x-cli.jar doctor --format json
java -jar target/autograder-x-cli.jar research reproduce --manifest experiments/RQ1/run-001/manifest.json
```

**Quản trị tiến độ:** P00→P03 tuần tự (có thể giao song song unit tests độc lập); P04–P09 phát triển từng adapter nhưng phải dùng chung P03; P10 chỉ tích hợp feature đã qua gate; P11 scientific evaluation; P12 release. Mọi task được ghi nhận bằng `AX-Pxx-yy`.

## 11 Sổ nghiệm thu cập nhật

Bảng đối chiếu đủ 67 task. Unit, CLI contract và E2E là ba loại chứng cứ khác nhau. 26 CLI contract checks đạt bao gồm expected errors, không phải 26 bài C++ được chấm. 1000 generated cases không phải 1000 submission nghiên cứu độc lập.

| Task | Trạng thái | Kết quả quan sát |
|---|---|---|
| AX-P00-01 | PASS | Repository local có baseline tag, nhánh feature/develop/research và diff; original ZIP giữ nguyên. |
| AX-P00-02 | PASS | Đã kiểm kê đúng source được đính kèm; mapping static ghi file và dòng. |
| AX-P00-03 | PARTIAL | Có 9 nhóm fixture C/C++ và manifest expected; chưa chạy chúng trong sandbox. |
| AX-P00-04 | PARTIAL | V2 package và 16 test tin cậy đạt; full suite V2 chưa chạy vì có compile/run host. Lõi mới build đạt. |
| AX-P01-01 | PARTIAL | Subcommands và alias được tách; help và cú pháp cũ đã thử. Grade thực tế còn bị chặn Docker. |
| AX-P01-02 | PASS | Records/ports có validation; roundtrip và dependency check domain đạt. |
| AX-P01-03 | PASS | AssessmentService chỉ dùng builder/runner injected; 4 testcase đều được dispatch; native call vắng trong active source. |
| AX-P01-04 | PASS | Maven clean verify và JAR help/version đạt; JAR không chứa Spring/UI/REST legacy. |
| AX-P01-05 | PARTIAL | JSON stdout và lỗi usage/infra/unsupported/integrity có mapping; chưa thử mọi nhánh cancellation qua CLI. |
| AX-P02-01 | PASS | Mọi đường chấm active qua BuildService/SandboxRunner; daemon off trả NOT_GRADED, total null. |
| AX-P02-02 | PARTIAL | EOF, stream đồng thời, bounded bytes và kill deadline đạt trên Java fixture tin cậy; container I/O chưa chạy. |
| AX-P02-03 | BLOCKED | Adapter compile đa translation unit nằm trong Docker; chưa có compiler image/daemon để chạy. |
| AX-P02-04 | BLOCKED | Có security flags và inspect guard; chưa inspect container thật hoặc đo network/RAM/pids. |
| AX-P02-05 | PASS | 11 ca archive về quota, traversal, symlink, duplicate, depth, path collision và corrupt ZIP đạt. |
| AX-P02-06 | NOT_RUN | Chỉ release profile hoạt động; ASan/UBSan/LSan/coverage chưa triển khai hoặc đo. |
| AX-P02-07 | PARTIAL | Có image/input/source hashes, per-submission volume và cleanup code; chưa chứng minh orphan cleanup bằng Docker thực. |
| AX-P03-01 | PARTIAL | JSON/YAML strict và COUNT_DISTINCT valid/invalid đạt; schema hiện giới hạn integer-array và fixed suite. |
| AX-P03-02 | PARTIAL | Hai trục status, hashes và schema có; CPU/RSS null và chưa có compiler-version measurement thực. |
| AX-P03-03 | PARTIAL | HashSet và sort-count oracle Java đồng thuận; chưa có oracle C++ sandbox, timeout/divergence corpus. |
| AX-P03-04 | PARTIAL | Ghi run mới, lock, hash chain và tamper/concurrent tests đạt; crash/power-loss durability chưa thử. |
| AX-P03-05 | PASS | Dataset validation/import và split theo component problem-lineage đạt trên fixture có license/provenance/hash. |
| AX-P03-06 | PARTIAL | Problem/evidence CLI đã chạy; dataset service đã kiểm thử, chưa chạy hết tổ hợp CLI dataset offline. |
| AX-P04-01 | BLOCKED | Có LibTooling tool C++ và CMake/Dockerfile; chưa build hoặc chạy vì thiếu runtime/toolchain image. |
| AX-P04-02 | BLOCKED | Source trích function/loop/branch/pointer/nesting/complexity; chưa đối chiếu golden labels bằng Clang. |
| AX-P04-03 | BLOCKED | Source xây CFG block/edge và direct calls; chưa có graph runtime/golden proof. |
| AX-P04-04 | PARTIAL | Tool thu compiler diagnostics có source location, chưa có bộ diagnostic rules đầy đủ và precision fixtures. |
| AX-P04-05 | NOT_RUN | Chưa có held-out projects gán nhãn để so Regex và AST. |
| AX-P05-01 | PARTIAL | 1000 integer-array cases hợp lệ và lặp seed cùng hash; float/string/matrix/tree/graph chưa hỗ trợ. |
| AX-P05-02 | PARTIAL | Có properties/dual oracle cho COUNT_DISTINCT; chưa chạy incorrect C++ submissions trong sandbox. |
| AX-P05-03 | PARTIAL | Hoán vị và thêm duplicate giữ cardinality qua unit test; chưa chạy cả hai chương trình thực với relation evidence. |
| AX-P05-04 | PARTIAL | Generated tests research-only, suite hash approval được kiểm tra; external reference sandbox gate chưa có. |
| AX-P05-05 | PARTIAL | Array shrinker giữ failure predicate/constraints/attempt budget; secure CLI replay, integer/string shrink chưa hoàn tất. |
| AX-P06-01 | NOT_RUN | Chưa có mutation operators và phân loại mutant sau compile; lệnh trả UNSUPPORTED. |
| AX-P06-02 | NOT_RUN | Chưa có kill matrix dựa trên execution evidence; không tính mutation score giả. |
| AX-P06-03 | PASS | 5 baseline selectors có budget và tie-break/seed; ca nhỏ kiểm tra coverage và chi phí đạt. |
| AX-P06-04 | PARTIAL | Online family posterior/update có unit test; chưa đánh giá stationary/nonstationary hoặc held-out faults. |
| AX-P06-05 | NOT_RUN | Ablations và significance chưa có raw runs, CI hoặc effect size. |
| AX-P07-01 | PARTIAL | Token Winnowing SHA-256 có spans, raw string/comment/rename/short-code tests; lexer hữu hạn, chưa benchmark corpus. |
| AX-P07-02 | NOT_RUN | Chưa có canonical AST distance; score giữ null. |
| AX-P07-03 | NOT_RUN | Chưa có graph signature distance; score giữ null. |
| AX-P07-04 | BLOCKED | Behavioral probes cần hai chương trình chạy sandbox; chưa có runtime. |
| AX-P07-05 | NOT_RUN | Chưa huấn luyện hoặc calibration fusion, không tạo fusion score. |
| AX-P07-06 | NOT_RUN | Chưa có JPlag và positive/negative lineage benchmark độc lập. |
| AX-P08-01 | PARTIAL | Tách observation/verdict và không suy root cause từ WA; chưa đủ taxonomy structural/UB/IO chuyên sâu. |
| AX-P08-02 | PARTIAL | Rules VI/EN offline và privacy tests đạt; compiler/sanitizer/counterexample templates chưa đầy đủ. |
| AX-P08-03 | PASS | Optional AI SPI mặc định không gọi provider; whitelist dữ liệu, fake provider, hallucination rejection và fallback đạt. |
| AX-P08-04 | PASS | Confirmed observation chỉ nhận ID/verdict/message whitelist khớp evidence; claim bịa bị từ chối. |
| AX-P08-05 | BLOCKED | Chưa có blind expert review, người đánh giá hoặc usefulness labels. |
| AX-P09-01 | PARTIAL | Weights/max/rounding/missing-policy cấu hình được; cap/penalty engine mở rộng chưa hoàn tất. |
| AX-P09-02 | PARTIAL | Đã bỏ trừ 150 ms và không suy CPU/RSS; chưa đo startup calibration trên Docker thật. |
| AX-P09-03 | BLOCKED | Repeat CLI ghi 0 supported khi Docker thiếu; chưa có N correctness repeats thực. |
| AX-P09-04 | BLOCKED | Chưa có điểm reference từ người chấm độc lập; chưa đo MAE/kappa/fairness. |
| AX-P09-05 | PARTIAL | Explain/compare/verified replay có code và hash guards; replay actual image còn bị chặn. |
| AX-P10-01 | PARTIAL | Toàn bộ nhánh quảng bá có help/status/exit; nhiều capability nghiên cứu trả UNSUPPORTED rõ ràng. |
| AX-P10-02 | BLOCKED | COUNT_DISTINCT chỉ chứng minh nhánh daemon off, chưa có secure compile-run E2E AC/WA/CE/TLE. |
| AX-P10-03 | PARTIAL | Batch workers/resume có code; 2 bài daemon-off và retry được ghi riêng, chưa có mixed verdict/interrupt Docker. |
| AX-P10-04 | PASS | JSON/JSONL/Markdown/CSV/SARIF exporters đã kiểm tra cấu trúc và privacy, không phụ thuộc Excel. |
| AX-P10-05 | PARTIAL | Doctor báo đúng BLOCKED; có CI Linux/Windows, chưa chạy GitHub runners hoặc inspect đầy đủ security thực. |
| AX-P11-01 | PASS | Có protocol 8 RQ, hypotheses/metrics/baselines/split/planned N/CI và seed trước thu dữ liệu nghiên cứu. |
| AX-P11-02 | BLOCKED | Chưa có Docker, external corpus/labels/expert reference; không có raw research records. |
| AX-P11-03 | NOT_RUN | Có script paired analysis nhưng chưa có raw data độc lập để tính kết quả RQ. |
| AX-P11-04 | PARTIAL | Đã phân tích threats, unsupported và negative environment findings; sensitivity study chưa chạy. |
| AX-P11-05 | BLOCKED | Core reproduction có hướng dẫn; chưa replay được RQ bằng sandbox/image/dataset thực. |
| AX-P12-01 | PARTIAL | Có JAR/hash/launchers và smoke Linux; chưa clean install Windows/WSL2 hoặc grade thực. |
| AX-P12-02 | PARTIAL | Có runtime SBOM, notices và kiểm tra secrets heuristic; chưa vulnerability audit hoặc license sign-off độc lập. |
| AX-P12-03 | PASS | Tài liệu as-built ghi commands, schema, algorithms, feature matrix và blockers phù hợp bản hiện hành. |
| AX-P12-04 | PARTIAL | Báo cáo đã được cập nhật theo evidence; RQ1–RQ8 và independent peer review chưa hoàn tất. |

### Bước đóng gate tiếp theo

1. Trên máy Docker Linux containers, chạy python scripts/prepare_sandbox.py, lấy image ID thực, đặt AUTOGRADER_SANDBOX_IMAGE và chạy doctor.
2. Chạy mvn -B -ntp -Pdocker-integration clean verify; giữ raw runs và docker inspect, không chuyển gate khi tests bị skip.
3. Hoàn tất sanitizer, mutation/kill matrix, AST/CFG/behavior similarity và secure shrink replay; hiện giữ UNSUPPORTED/BLOCKED theo bảng.
4. Thu corpus có license và nhãn độc lập, reference/expert reviews theo protocol; sau đó đo RQ1–RQ8 và tính CI/effect size từ raw data.
5. Kiểm tra Windows/WSL2, clean-machine reproduction, dependency/licenses trước research release.

Mã nguồn, JAR, fixtures, schemas, logs và báo cáo nằm trong gói bàn giao. Lệnh as-built dùng POM ở root, không có module autograder-cli riêng.
