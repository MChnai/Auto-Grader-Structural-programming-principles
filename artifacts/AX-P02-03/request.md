# Snapshot yêu cầu

#### TASK AX-P02-03 — Biên dịch trong sandbox

- [ ] **Triển khai bắt buộc:** Thiết kế BuildService trả BuildEvidence; g++/clang chỉ gọi trong image compiler đã pin digest; xử lý nhiều translation unit, compiler stderr bounded, build timeout.
- [ ] **Kiểm thử/đo:** Compile AC/CE/TLE build, multiple-file/include; docker unavailable không local fallback.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-03/` chứa build-evidence.json; compiler-profile-manifest.json.
- [ ] **Điều kiện PASS:** Không host g++ cho untrusted source; compile result có digest và stderr.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
