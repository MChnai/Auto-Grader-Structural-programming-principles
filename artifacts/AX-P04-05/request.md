# Snapshot yêu cầu

#### TASK AX-P04-05 — Benchmark Regex vs AST

- [ ] **Triển khai bắt buộc:** Freeze benchmark gán nhãn, giữ Regex làm baseline; đánh giá trên held-out projects, có coverage/supported ratio và các nhóm macro/template.
- [ ] **Kiểm thử/đo:** Precision, recall, F1, FPR, 95% CI; lưu confusion matrix, case analysis.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-05/` chứa experiments/RQ3/raw.csv; RQ3-analysis.md.
- [ ] **Điều kiện PASS:** Có kết quả đo được và giới hạn; không chỉ demo vài file.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
