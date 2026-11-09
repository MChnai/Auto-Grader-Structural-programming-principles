# Snapshot yêu cầu

#### TASK AX-P02-02 — Process I/O an toàn

- [ ] **Triển khai bắt buộc:** Đóng stdin cả input rỗng, stream stdout/stderr đồng thời, đọc bounded, kill process tree theo deadline; không giữ toàn bộ output trong RAM.
- [ ] **Kiểm thử/đo:** Fixtures EOF, stdout/stderr lớn đồng thời, timeout, cancel, zombie cleanup; đo bounded bytes.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-02/` chứa io-regression.json; run-logs/.
- [ ] **Điều kiện PASS:** Không deadlock; OLE riêng; không rò tiến trình.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
