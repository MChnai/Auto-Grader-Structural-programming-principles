# Snapshot yêu cầu

#### TASK AX-P05-01 — Constraint-aware generators

- [ ] **Triển khai bắt buộc:** Integer, float, string, array, matrix, tree/graph theo schema; boundary/random/combinatorial/adversarial; deterministic seed.
- [ ] **Kiểm thử/đo:** 1000-case sample: constraints always true, distributions documented; same seed=>same generated test hashes.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-01/` chứa generated-tests/manifest.json; constraint-tests.xml.
- [ ] **Điều kiện PASS:** Không input invalid; generation có reason/seed và phân bố.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
