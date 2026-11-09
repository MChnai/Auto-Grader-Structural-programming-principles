# Snapshot yêu cầu

#### TASK AX-P10-01 — Complete command tree

- [ ] **Triển khai bắt buộc:** Implement toàn bộ subcommands theo spec; feature capabilities AVAILABLE/EXPERIMENTAL/UNSUPPORTED; backwards-compatible aliases.
- [ ] **Kiểm thử/đo:** CLI help smoke, parser tests, valid and invalid args, stdout/stderr separation.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-01/` chứa docs/cli-reference.md; command-contract-tests.xml.
- [ ] **Điều kiện PASS:** Mọi advertised command có help & exit; không silently no-op.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
