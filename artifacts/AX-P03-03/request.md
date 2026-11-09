# Snapshot yêu cầu

#### TASK AX-P03-03 — Oracle Verification

- [ ] **Triển khai bắt buộc:** ReferenceOracle + verified output/predicate, compare nhiều oracle độc lập khi khả thi; handling float epsilon, oracle divergence và non-deterministic sources.
- [ ] **Kiểm thử/đo:** Unit tests oracle agreement/disagreement/timeout; invalid generated tests bị quarantine.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-03/` chứa oracle-verification.json; oracle-provenance.json.
- [ ] **Điều kiện PASS:** Không dùng test expected chưa được xác minh vào grading chính.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
