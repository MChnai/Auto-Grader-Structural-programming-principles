# Snapshot yêu cầu

#### TASK AX-P11-02 — Run baseline và ablation

- [ ] **Triển khai bắt buộc:** Chạy B0–B6, Regex vs AST, Winnowing/JPlag vs hybrid, feedback F0–F3, sandbox and grade reliability, sequential vs parallel.
- [ ] **Kiểm thử/đo:** Run IDs unique, hashes pinned, seed lists, repeated-run, infra failure not censored silently.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P11-02/` chứa experiments/RQ*/raw/*.jsonl; raw-manifest.json.
- [ ] **Điều kiện PASS:** Mỗi record có origin, missing reason, môi trường và supported flag.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
