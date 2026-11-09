# Snapshot yêu cầu

#### TASK AX-P00-02 — Kiểm kê lớp hiện có

- [ ] **Triển khai bắt buộc:** Đọc ZipExtractor, CompilerEngine, NativeProcessExecutor, SubmissionGrader, OutputChecker, Winnowing, CLI, POM; lập bảng mapping hiện trạng→mục tiêu và mức rủi ro, phân biệt lớp có thật với chức năng đã chạy.
- [ ] **Kiểm thử/đo:** Đối chiếu đường gọi compile/run qua code search; kiểm tra unit tests; ghi file:dòng, commit và quy tắc phân loại issue.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P00-02/` chứa docs/baseline-audit.md; static-findings.json.
- [ ] **Điều kiện PASS:** Mỗi nhận định thực trạng có tham chiếu source; không đánh đồng static audit với runtime proof.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
