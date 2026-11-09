# Snapshot yêu cầu

#### TASK AX-P12-01 — Release packaging

- [ ] **Triển khai bắt buộc:** Signed/versioned artifacts nếu có quy trình, SHA256, launcher PowerShell/sh, Java 21 setup, Docker images pin digest; offline instructions.
- [ ] **Kiểm thử/đo:** Install clean Windows+WSL2 and Linux; verify jar help, doctor, sample grade.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P12-01/` chứa dist/; release-manifest.json; release-smoke.json.
- [ ] **Điều kiện PASS:** Các bản phát hành hash khớp, fail-closed và có compatibility notes.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
