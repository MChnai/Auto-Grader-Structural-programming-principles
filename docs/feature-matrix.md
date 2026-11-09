# Khả năng của bản triển khai

| Nhóm | Trạng thái | Chứng cứ và giới hạn |
|---|---|---|
| CLI packaging và domain contracts | VERIFIED trong phạm vi unit/CLI | Maven verify, JAR help/version, JSON roundtrip, architecture check |
| Archive security | VERIFIED cho bộ regression đã chạy | ZIP quotas/traversal/symlink/duplicate/CRC; không phải chứng nhận bảo mật tổng quát |
| Fail-closed khi thiếu Docker | VERIFIED | CLI run thực: NOT_GRADED, score null, manifest verify PASS |
| Sandbox compile/run C/C++ | EXPERIMENTAL, BLOCKED runtime | Có adapter và Docker integration tests; không có Docker/daemon/image trong môi trường đo |
| Evidence/rubric/export | VERIFIED cho bộ regression đã chạy | Hash/tamper/concurrent/no-overwrite; chưa có authenticity và power-loss proof |
| COUNT_DISTINCT generation/metamorphic | EXPERIMENTAL | 1000 ca/seed đã kiểm tra bằng Java dual oracle; chưa có sinh test generic cho mọi kiểu |
| Array shrinker và selectors | EXPERIMENTAL | Unit fixtures; secure shrink CLI chưa tích hợp; adaptive chưa đánh giá held-out |
| Clang AST/CFG | EXPERIMENTAL, BLOCKED runtime | C++ tool/CMake/Dockerfile có source; chưa build hay chạy analyzer |
| Token similarity | EXPERIMENTAL | Lexer hữu hạn, fingerprint SHA-256 + spans; chưa có benchmark corpus độc lập |
| AST/CFG/behavior fusion và JPlag | UNSUPPORTED | Không giả lập missing score bằng 0 |
| Rule feedback VI/EN | VERIFIED trong phạm vi rules hiện có | Whitelist observation, không suy luận root cause từ WA; chưa đủ compiler/sanitizer feedback |
| Optional AI SPI | VERIFIED bằng fake provider | Mặc định không gọi provider; dữ liệu chỉ có id/verdict/status; chưa có remote provider và expert evaluation |
| Mutation operators/kill matrix | UNSUPPORTED | Lệnh trả exit 4; không tạo số mutation score |
| Batch/resume/reliability | EXPERIMENTAL, BLOCKED E2E | Đã quan sát batch/retry lỗi Docker, chưa có mixed AC/WA thực và interrupt integration |
| RQ1–RQ8 | NOT EVALUATED | Protocol có, N quan sát nghiên cứu bằng 0; không tuyên bố ưu thế |
| Windows/Linux CI | CONFIGURED, NOT RUN | Có workflow; chưa có kết quả GitHub runners độc lập |
