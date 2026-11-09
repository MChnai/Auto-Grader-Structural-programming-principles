# Snapshot yêu cầu

#### TASK AX-P01-01 — Phân tách subcommands

- [ ] **Triển khai bắt buộc:** Tách GradeCommand, CheckSimilarityCommand; root Picocli, global options, help/version/doctor; giữ alias check-plagiarism tương thích.
- [ ] **Kiểm thử/đo:** CommandLine tests: help, thiếu tham số, path sai, version, error exit; snapshot stdout/stderr.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P01-01/` chứa cli-command-tests.xml; docs/cli-compatibility.md.
- [ ] **Điều kiện PASS:** Lệnh cũ không mất chức năng; CLI không chứa business logic; exit code ổn định.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
