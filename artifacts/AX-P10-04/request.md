# Snapshot yêu cầu

#### TASK AX-P10-04 — Exporters and formats

- [ ] **Triển khai bắt buộc:** JSON/JSONL/Markdown/CSV/SARIF hợp lệ, HTML tĩnh tùy chọn; schema version, privacy masking, quiet/debug.
- [ ] **Kiểm thử/đo:** Schema validation; CSV escaping; SARIF location structure; unicode paths.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-04/` chứa export-fixtures/; report-export-tests.xml.
- [ ] **Điều kiện PASS:** Kết quả CLI machine-readable, Markdown dễ đọc, không phụ thuộc Excel/core.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
