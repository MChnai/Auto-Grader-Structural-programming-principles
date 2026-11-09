# Snapshot yêu cầu

#### TASK AX-P08-03 — Optional AI adapter

- [ ] **Triển khai bắt buộc:** AI provider abstraction; strict evidence-only prompt, token budget, redaction, model/version config, no scoring effect; safe against untrusted comments.
- [ ] **Kiểm thử/đo:** Injected fake provider, prompt injection fixtures, network disabled mode; missing API key graceful fallback.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P08-03/` chứa ai-provider-config.example.yaml; ai-adapter-tests.xml.
- [ ] **Điều kiện PASS:** Không yêu cầu API cho grade; dữ liệu cá nhân không gửi nếu chưa cho phép.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
