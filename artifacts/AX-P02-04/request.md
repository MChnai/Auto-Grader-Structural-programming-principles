# Snapshot yêu cầu

#### TASK AX-P02-04 — Docker security profile

- [ ] **Triển khai bắt buộc:** Non-root, --network none, cap-drop ALL, no-new-privileges, rootfs read-only, tmpfs size, cpu/memory/pids limits, seccomp/AppArmor khả dụng; không mount socket/host secrets.
- [ ] **Kiểm thử/đo:** Chạy thử giới hạn network, RAM, fork, fs readonly, PID, container kill và kiểm tra inspect config; ghi giới hạn WSL2.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P02-04/` chứa security-tests.json; docker-inspect-redacted.json; docs/security-model.md.
- [ ] **Điều kiện PASS:** Tất cả policy áp dụng đúng hoặc tính năng báo UNSUPPORTED/BLOCKED; không tuyên bố cách ly tuyệt đối.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
