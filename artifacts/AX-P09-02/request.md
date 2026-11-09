# Snapshot yêu cầu

#### TASK AX-P09-02 — Performance calibration

- [ ] **Triển khai bắt buộc:** Tách startup, wall, CPU, peak RAM; release profile pinning, repeated measures, calibration tasks; bỏ 150ms magic constant.
- [ ] **Kiểm thử/đo:** Controlled runs idle/load; distribution and sensitivity around thresholds.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-02/` chứa calibration-manifest.json; performance-metrics.csv.
- [ ] **Điều kiện PASS:** Không so timing từ runner khác/ASan; overhead được công bố chứ không trừ tùy ý.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
