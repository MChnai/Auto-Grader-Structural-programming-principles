# Kết quả đối chiếu 67 nhiệm vụ

Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3

75 core tests PASS; 26 CLI contract checks PASS; 16 trusted baseline tests PASS. Docker integration skipped và giữ BLOCKED. RQ observed N = 0. Không có giai đoạn nào được xác nhận PASS toàn bộ gate.

| Task | Status | Observed |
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
