# Snapshot yêu cầu

#### TASK AX-P01-03 — Service orchestration

- [ ] **Triển khai bắt buộc:** Tách SubmissionGrader thành use case; CommandContext/DI composition root; không static native call trong grader; error classification độc lập.
- [ ] **Kiểm thử/đo:** Fake build/runner chứng minh runner injected được gọi với đủ test; lỗi timeout/sandbox được propagate đúng.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P01-03/` chứa application-usecase-tests.xml; execution-call-trace.json.
- [ ] **Điều kiện PASS:** Một đường orchestration duy nhất, không có đường bypass runner.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
