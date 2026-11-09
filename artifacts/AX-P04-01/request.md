# Snapshot yêu cầu

#### TASK AX-P04-01 — Clang LibTooling adapter

- [ ] **Triển khai bắt buộc:** Tool C++ trong tools/clang-analyzer xuất JSON versioned từ compile_commands; compile flags, macro/template/TU errors, source range; chạy cách ly.
- [ ] **Kiểm thử/đo:** Fixtures function overload, macro, template, include, source invalid; JSON validation.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P04-01/` chứa ast-analysis.json; clang-adapter-tests.xml; compile_commands.json.
- [ ] **Điều kiện PASS:** Không crash với source lỗi; unsupported/partial có trạng thái và diagnostics.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
