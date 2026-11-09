# Snapshot yêu cầu

#### TASK AX-P06-02 — Kill matrix và mutation score

- [ ] **Triển khai bắt buộc:** Test × mutant records dựa execution evidence; distinguish killed/survived/timeout/infra/error; track setup/run cost.
- [ ] **Kiểm thử/đo:** Ma trận fixture biết trước kết quả; hash test-mutant match; fail-closed với missing data.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-02/` chứa mutation-matrix.jsonl; mutation-score.json.
- [ ] **Điều kiện PASS:** Không biến infrastructure error thành mutant killed; score định nghĩa rõ denominator.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
