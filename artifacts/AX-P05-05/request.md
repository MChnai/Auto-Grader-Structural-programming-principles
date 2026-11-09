# Snapshot yêu cầu

#### TASK AX-P05-05 — Shrinker và failure replay

- [ ] **Triển khai bắt buộc:** Delta debugging/shrinker cho integer/array/string; kiểm tra constraints sau từng biến đổi và giữ cùng failure predicate.
- [ ] **Kiểm thử/đo:** WA input lớn được rút gọn và phát lại; failure không tái hiện thì từ chối output minimized.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-05/` chứa minimized-failures.json; shrink-replay-tests.xml.
- [ ] **Điều kiện PASS:** Đầu ra nhỏ hơn theo metric được định nghĩa; lỗi vẫn tái hiện và có original/minimized hashes.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
