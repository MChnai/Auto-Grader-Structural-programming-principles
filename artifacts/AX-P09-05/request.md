# Snapshot yêu cầu

#### TASK AX-P09-05 — Grade explain/replay/compare

- [ ] **Triển khai bắt buộc:** Commands explain/replay/compare; evidence diff và rubric/test/compiler drift; audit authorization constraints.
- [ ] **Kiểm thử/đo:** Tampered evidence, changed problem and rubric, missing compiler digest produce mismatch.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-05/` chứa audit-diff.json; cli-audit-tests.xml.
- [ ] **Điều kiện PASS:** Có lý do thay đổi điểm; replay bất khả thi nói rõ nguyên nhân.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
