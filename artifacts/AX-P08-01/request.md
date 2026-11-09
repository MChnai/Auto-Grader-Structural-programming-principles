# Snapshot yêu cầu

#### TASK AX-P08-01 — Error taxonomy

- [ ] **Triển khai bắt buộc:** Phân loại CE/WA/TLE/MLE/OLE/UB/structural/IO/inconclusive, severity và evidence type; phân biệt observation, hypothesis và advice.
- [ ] **Kiểm thử/đo:** Test mapping status, overlapping diagnoses, missing evidence.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P08-01/` chứa schemas/feedback-v1.json; taxonomy-tests.xml.
- [ ] **Điều kiện PASS:** Không có root-cause claim khi chỉ có output mismatch.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
