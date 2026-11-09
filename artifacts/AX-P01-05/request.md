# Snapshot yêu cầu

#### TASK AX-P01-05 — Chuẩn hóa lỗi và log

- [ ] **Triển khai bắt buộc:** Global exception handler, stderr diagnostics, stdout JSON sạch, exit code 0/2/3/4/5/6; phân biệt lỗi lệnh với WA/CE của submission.
- [ ] **Kiểm thử/đo:** Unit test exception mapping, JSON parse stdout và masking của secrets/PII.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P01-05/` chứa docs/exit-codes.md; cli-error-tests.xml.
- [ ] **Điều kiện PASS:** Không để lỗi hạ tầng bị coi là WA; JSON parse được và không in debug ra stdout.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
