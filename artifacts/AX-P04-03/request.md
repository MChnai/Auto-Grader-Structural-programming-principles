# Snapshot yêu cầu

#### TASK AX-P04-03 — CFG & call graph

- [ ] **Triển khai bắt buộc:** Basic block, edges, entry/exit, unreachable, missing return ở giới hạn Clang hỗ trợ, call graph một phần; DOT/JSON.
- [ ] **Kiểm thử/đo:** Golden graph fixtures có vòng lặp, exceptions, recursion, early return.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-03/` chứa cfg.json; cfg.dot; cfg-fixture-results.json.
- [ ] **Điều kiện PASS:** Đúng node/edge kỳ vọng; case partial không bị báo confirmed.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
