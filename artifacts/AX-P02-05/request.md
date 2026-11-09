# Snapshot yêu cầu

#### TASK AX-P02-05 — An toàn archive đầu vào

- [ ] **Triển khai bắt buộc:** Giới hạn ZIP bytes, decompressed bytes, file count, path depth, per-file; chống Zip Slip, overwrite, symlink và path traversal; preflight trước extract.
- [ ] **Kiểm thử/đo:** ZIP bomb mô phỏng an toàn, path ../, duplicate, encoding, nested sâu, oversize; kiểm tra không ghi ngoài workspace.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-05/` chứa archive-security-tests.xml; rejection-cases.json.
- [ ] **Điều kiện PASS:** Mọi archive bất thường bị từ chối đúng mã lỗi, không tác động đường dẫn ngoài.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
