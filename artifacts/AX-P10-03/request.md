# Snapshot yêu cầu

#### TASK AX-P10-03 — Batch grading + resume

- [ ] **Triển khai bắt buộc:** Workspace isolation, bounded --workers, checkpoint, idempotent retries, cancellation cleanup; report per student.
- [ ] **Kiểm thử/đo:** Batch mixed success/fail, interruption/resume, duplicate IDs, concurrency and cache isolation.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P10-03/` chứa batch-summary.json; batch-results.csv; resume-tests.xml.
- [ ] **Điều kiện PASS:** Một bài lỗi không làm hỏng batch; không leak dữ liệu giữa bài.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
