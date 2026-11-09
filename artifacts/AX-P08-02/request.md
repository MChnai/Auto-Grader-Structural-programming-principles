# Snapshot yêu cầu

#### TASK AX-P08-02 — Rule-based feedback VI/EN

- [ ] **Triển khai bắt buộc:** Template cho compiler diagnostics, WA minimized counterexample, resource limits, sanitizer, AST findings; chính sách ẩn expected/secret tests.
- [ ] **Kiểm thử/đo:** Golden feedback snapshots; localization; privacy leakage checks.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P08-02/` chứa feedback-rules/; feedback-snapshots/.
- [ ] **Điều kiện PASS:** Chạy offline; chính xác và không tiết lộ test bí mật ngoài policy.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
