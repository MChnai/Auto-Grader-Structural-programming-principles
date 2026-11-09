# Snapshot yêu cầu

#### TASK AX-P04-04 — Diagnostic rules và taxonomy

- [ ] **Triển khai bắt buộc:** Rule checks proof vs possible: divide-by-zero, uninitialized, out-of-bounds, missing return, complexity/structure; mỗi finding có evidence ID và source span.
- [ ] **Kiểm thử/đo:** Precision fixtures gồm true/false positives và macros; check severity/confidence.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-04/` chứa static-findings.json; diagnostic-rules-tests.xml.
- [ ] **Điều kiện PASS:** CONFIRMED/POTENTIAL/STYLE rõ, có vị trí source; không tự biến style thành CE.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
