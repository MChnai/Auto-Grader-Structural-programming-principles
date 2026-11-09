# Snapshot yêu cầu

#### TASK AX-P08-04 — Feedback verification

- [ ] **Triển khai bắt buộc:** Verify evidence IDs, source range, verdict consistency; filter unsupported claims; separate confirmed observations vs plausible root causes.
- [ ] **Kiểm thử/đo:** Hallucinated file/line/test IDs, contradictory output, unsafe advice; report rejection reason.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P08-04/` chứa feedback-verification.json; verification-tests.xml.
- [ ] **Điều kiện PASS:** Confirmed factual claim có chứng cứ; unsupported flagged; không bảo đảm 100% AI truth.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
