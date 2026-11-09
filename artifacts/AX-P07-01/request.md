# Snapshot yêu cầu

#### TASK AX-P07-01 — Token similarity & Winnowing baseline

- [ ] **Triển khai bắt buộc:** Dùng tokenizer C++ có source spans, normalize identifiers, ignore instructor templates, preserve fingerprint locations và cấu hình k/w.
- [ ] **Kiểm thử/đo:** Test rename identifiers, comments/format, short code, multi-file and unrelated programs.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-01/` chứa similarity-token.json; winnowing-baseline.csv.
- [ ] **Điều kiện PASS:** Có highlighted spans và reproducible fingerprint hashes.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
