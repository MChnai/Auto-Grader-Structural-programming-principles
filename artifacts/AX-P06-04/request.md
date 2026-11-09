# Snapshot yêu cầu

#### TASK AX-P06-04 — Adaptive selector nâng cao

- [ ] **Triển khai bắt buộc:** Online update sau mỗi quan sát, diversity/cost features, optional bandit chỉ khi justified; tách estimated reward khỏi held-out fault labels.
- [ ] **Kiểm thử/đo:** Simulated replay với stationary/nonstationary cases; seed consistency, no training/test leakage.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-04/` chứa selection-trace.jsonl; adaptive-selector-tests.xml.
- [ ] **Điều kiện PASS:** Đánh giá trên data chưa dùng tune; uncertainty được ghi và policy tái lập.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
