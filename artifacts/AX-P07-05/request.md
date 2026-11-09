# Snapshot yêu cầu

#### TASK AX-P07-05 — Fusion và calibration

- [ ] **Triển khai bắt buộc:** Weighted baseline + calibrated fusion; train split giữ problem/lineage disjoint, threshold selection trên validation, freeze trước test.
- [ ] **Kiểm thử/đo:** Score distributions, calibration analysis, threshold sensitivity, bootstrapped CI.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-05/` chứa fusion-model.json; calibration-report.md.
- [ ] **Điều kiện PASS:** Không tune trên test; audit weights/model version.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
