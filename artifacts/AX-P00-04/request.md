# Snapshot yêu cầu

#### TASK AX-P00-04 — Báo cáo baseline và build

- [ ] **Triển khai bắt buộc:** Ghi Java/Maven/OS/compiler/Docker, nguồn archive, SHA, công cụ thiếu, kết quả compile/test/package và các giới hạn đo. Baseline chưa build được vẫn được lưu ở trạng thái BLOCKED.
- [ ] **Kiểm thử/đo:** java -version; mvn -version; mvn -B -ntp clean verify; report Surefire; nếu thiếu lệnh ghi COMMAND_NOT_FOUND.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P00-04/` chứa docs/baseline-audit.md; logs/build.log; logs/test.log.
- [ ] **Điều kiện PASS:** Có bằng chứng thực cho build/test hoặc blocker có thể tái hiện; không bịa số test pass.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
