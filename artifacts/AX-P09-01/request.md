# Snapshot yêu cầu

#### TASK AX-P09-01 — Rubric Engine

- [ ] **Triển khai bắt buộc:** RubricDefinition/Validator/ScoreBreakdown/ScoringPolicy; weights, max score, caps, penalty policy, rounding; exclude unsupported criteria.
- [ ] **Kiểm thử/đo:** Unit tests weights invalid/sum, max, correctness=0, rubric version change, missing evidence.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P09-01/` chứa rubric-v1.yaml; rubric-tests.xml; score-breakdown.json.
- [ ] **Điều kiện PASS:** Trọng số thay config là điểm đổi như quy tắc; không hardcode 60/15/15/10.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
