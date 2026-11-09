# Snapshot yêu cầu

#### TASK AX-P06-03 — Baseline selectors

- [ ] **Triển khai bắt buộc:** Random, fixed, boundary-first, greedy kill coverage, cost-aware greedy; deterministic tie-break và avoid test leakage.
- [ ] **Kiểm thử/đo:** Unit tests ví dụ nhỏ có optimal greedy kiểm được; budget enforcement.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-03/` chứa test-selection.json; selector-tests.xml.
- [ ] **Điều kiện PASS:** Không vượt budget được định nghĩa; mỗi test selected có reason.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
