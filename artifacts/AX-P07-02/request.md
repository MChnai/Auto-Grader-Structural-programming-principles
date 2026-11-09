# Snapshot yêu cầu

#### TASK AX-P07-02 — AST similarity

- [ ] **Triển khai bắt buộc:** Canonical AST, subtree features, approximate tree distance, handling parse failure/cost limits.
- [ ] **Kiểm thử/đo:** Unit pairs: rename/split functions/control structure changes; negative independent same-task samples.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P07-02/` chứa similarity-ast.json; ast-similarity-tests.xml.
- [ ] **Điều kiện PASS:** Score 0..1, provenance model version; unsupported không bị coi 0.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
