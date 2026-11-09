# Snapshot yêu cầu

#### TASK AX-P01-04 — Tổ chức Maven và đóng gói

- [ ] **Triển khai bắt buộc:** Refactor package trước, module hóa sau khi API ổn; isolate GUI/Spring vào legacy; cấu hình Shade loại các META-INF signatures từ dependency nếu cần, quản lý dependency versions.
- [ ] **Kiểm thử/đo:** mvn -B -ntp clean verify; java -jar ... --help; kiểm tra jar signature warning và không phụ thuộc webserver.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P01-04/` chứa maven-build.log; cli-smoke.log; dependency-tree.txt.
- [ ] **Điều kiện PASS:** JAR chạy --help/version; không lẫn GUI/webserver; unit tests độc lập.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
