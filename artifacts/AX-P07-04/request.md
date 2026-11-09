# Snapshot yêu cầu

#### TASK AX-P07-04 — Behavioral probes

- [ ] **Triển khai bắt buộc:** Generate verified common inputs; sandbox run pairs and record trace signatures; không dùng output similarity làm plagiarism proof.
- [ ] **Kiểm thử/đo:** Independent correct solutions same behavior vs transformed source; resource limits.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-04/` chứa behavioral-similarity.jsonl; probe-manifest.json.
- [ ] **Điều kiện PASS:** Có caveat functional equivalence; missing probe does not imply different.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
