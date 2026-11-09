# Snapshot yêu cầu

#### TASK AX-P05-04 — Oracle validation gate

- [ ] **Triển khai bắt buộc:** Chạy oracle trong sandbox, so khớp output reference và independent reference nếu có; xử lý non-deterministic/floating cases.
- [ ] **Kiểm thử/đo:** Đối chiếu oracle sai có intentional bug, timeout, exception; generated test quarantine.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P05-04/` chứa verified-tests/; oracle-audit.json.
- [ ] **Điều kiện PASS:** Test chưa verify tuyệt đối không được đưa vào official test suite.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
