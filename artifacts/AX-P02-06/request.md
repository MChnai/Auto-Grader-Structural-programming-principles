# Snapshot yêu cầu

#### TASK AX-P02-06 — Sanitizer profiles

- [ ] **Triển khai bắt buộc:** Xây release/debug/asan/ubsan/lsan/coverage; xác định sanitizer support theo compiler/OS; tách correctness timings của release với instrumented profiles.
- [ ] **Kiểm thử/đo:** Fixtures lỗi memory/UB và control sạch; xác minh stderr finding có source location.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-06/` chứa sanitizer-fixtures.json; compiler-profiles.yaml.
- [ ] **Điều kiện PASS:** Finding chính xác trong phạm vi hỗ trợ; không cho 10% memory safety chỉ vì không cảnh báo.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
