# Snapshot yêu cầu

#### TASK AX-P02-07 — Tái lập và cleanup

- [ ] **Triển khai bắt buộc:** Manifest toolchain/image digest, resource limits, seed, input hashes; cleanup idempotent kể cả cancel/crash; volume/workspace isolation.
- [ ] **Kiểm thử/đo:** Nhiều lần chạy AC/WA trên cùng image/test; thử interrupt/batch concurrent và liệt kê orphan resources.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-07/` chứa reproducibility-check.json; cleanup-audit.json.
- [ ] **Điều kiện PASS:** Correctness verdict nhất quán với dữ liệu xác định; sai khác timing được báo riêng; không orphan container.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
