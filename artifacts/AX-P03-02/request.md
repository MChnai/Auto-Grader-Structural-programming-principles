# Snapshot yêu cầu

#### TASK AX-P03-02 — ExecutionEvidence schema

- [ ] **Triển khai bắt buộc:** Định nghĩa BuildEvidence, TestResult, ResourceUsage, AssessmentEvidence; tách result status khỏi infrastructure status, test origin và provenance; dùng bounded logs và content hash.
- [ ] **Kiểm thử/đo:** JSON schema roundtrip; thiếu SHA, image digest, bị sửa test expected; verify detect tampering.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-02/` chứa schemas/evidence-v1.schema.json; evidence-schema-tests.xml.
- [ ] **Điều kiện PASS:** Bằng chứng đủ tái dựng quyết định, không suy luận MLE từ exit code tùy tiện.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
