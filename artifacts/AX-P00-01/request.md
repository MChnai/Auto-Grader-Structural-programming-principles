# Snapshot yêu cầu

#### TASK AX-P00-01 — Làm sạch repository

- [ ] **Triển khai bắt buộc:** Khởi tạo repo autograder-x, giữ bản gốc bất biến, bỏ target/, .class, JAR, marker Git; tổ chức main/develop/feature/research, CHANGELOG và docs. Không xóa source nghiệp vụ chưa kiểm toán.
- [ ] **Kiểm thử/đo:** Kiểm tra git status, git diff --check, git ls-files không có target; verify commit hash/tag và so sánh archive checksum.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P00-01/` chứa git-log.txt; baseline-source.sha256; repo-tree.txt; clean-repo.patch.
- [ ] **Điều kiện PASS:** Không còn artifact trong Git; tag tham chiếu đúng commit; tất cả thay đổi có diff.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
