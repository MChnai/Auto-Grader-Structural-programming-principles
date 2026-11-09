# Snapshot yêu cầu

#### TASK AX-P09-03 — Reliability evaluation

- [ ] **Triển khai bắt buộc:** Replay same configs multiple times; detect flaky tests, near-boundary TLE, order effects, environment drift, compiler disagreement.
- [ ] **Kiểm thử/đo:** N ≥ number preregistered repeats, stability fraction, disagreement report and diagnostics.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-03/` chứa reliability-report.json; repeats.csv.
- [ ] **Điều kiện PASS:** Correctness variation được cảnh báo; không gộp INFRA errors thành fail.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
