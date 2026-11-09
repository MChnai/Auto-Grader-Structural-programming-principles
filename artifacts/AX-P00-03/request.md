# Snapshot yêu cầu

#### TASK AX-P00-03 — Regression fixtures

- [ ] **Triển khai bắt buộc:** Tạo fixture C/C++ AC, WA, CE, TLE, RE, output lớn, EOF, nhiều file, ZIP bất thường và lặp lại; mỗi fixture có expected verdict và policy.
- [ ] **Kiểm thử/đo:** Chạy fixtures trong sandbox sau khi P02 có runner; trước đó unit-test các chức năng trusted không thực thi mã lạ trên host; đánh dấu pending cho E2E.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P00-03/` chứa fixtures/; fixtures/manifest.yaml; regression-results.json.
- [ ] **Điều kiện PASS:** Có fixture tối thiểu cho mọi verdict; kết quả bất thường có artifact và trạng thái minh bạch.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
