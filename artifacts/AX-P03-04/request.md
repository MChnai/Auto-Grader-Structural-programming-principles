# Snapshot yêu cầu

#### TASK AX-P03-04 — Evidence Store bất biến

- [ ] **Triển khai bắt buộc:** runId ổn định, append-only JSONL records, atomic write, index SQLite local tùy chọn, verify checksum; redaction cho PII/secret.
- [ ] **Kiểm thử/đo:** Giả lập crash giữa write, concurrent writes, replay, duplicate run IDs, path traversal.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-04/` chứa workspace/runs/<runId>/manifest.json; execution.jsonl; evidence-verify.json.
- [ ] **Điều kiện PASS:** Không ghi đè im lặng; chỉ ra file hash sai hoặc thiếu.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
