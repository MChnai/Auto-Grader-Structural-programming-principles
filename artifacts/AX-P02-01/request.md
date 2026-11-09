# Snapshot yêu cầu

#### TASK AX-P02-01 — Loại native bypass

- [ ] **Triển khai bắt buộc:** Thay NativeProcessExecutor.runWithTimeout trong SubmissionGrader bằng SandboxRunner; loại useDocker boolean khỏi policy quyết định an toàn; tách infrastructure verdict và bài làm verdict.
- [ ] **Kiểm thử/đo:** Unit fake runner nhận đủ N test; static grep bảo đảm không direct native call; khi Docker lỗi chỉ SANDBOX_ERROR.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-01/` chứa runner-injection-tests.xml; sandbox-bypass-audit.md.
- [ ] **Điều kiện PASS:** 100% đường chấm qua adapter cách ly; fail-closed.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
