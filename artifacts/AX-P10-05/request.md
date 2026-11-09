# Snapshot yêu cầu

#### TASK AX-P10-05 — Operational doctor/CI

- [ ] **Triển khai bắt buộc:** Doctor Java, Docker, Clang, image digest, seccomp/cgroup support; dry-run and config validation, Windows PowerShell/Linux CI.
- [ ] **Kiểm thử/đo:** Run doctor with daemon off, missing compiler, valid env; CI pipeline on supported runners.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-05/` chứa doctor-report.json; ci-smoke.log.
- [ ] **Điều kiện PASS:** Thiếu dependency trả đúng code; không giả vờ security policy đang active.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
