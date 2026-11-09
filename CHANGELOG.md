# AutoGrader-X changelog

## 2.0.0 — 2026-11-09

- Hợp nhất source CLI đã cập nhật, 40 bài LTCT và ba mẫu điểm trung gian trong một dự án.
- Một manifest quản lý 123 ZIP và điểm kỳ vọng; một runner chấm AC/WA/CE/PARTIAL qua Docker.
- Chuẩn hóa đường dẫn problems/submissions/submission_sources/testcases/statements/courses; loại bản sao lồng nhau.
- Nâng version Maven/CLI/provenance/SARIF lên 2.0.0; giữ version/hash dữ liệu không thay đổi.
- Bổ sung hướng dẫn PowerShell, hướng dẫn GitHub giữ lịch sử V1 và Git bundle cho nhánh release.
- Lưu nguyên evidence lịch sử; ghi rõ hai run cũ không qua kiểm tra hash.
- Kiểm chứng: 75 JUnit lõi đạt, 80 cấu hình Java đạt, integrity dữ liệu đạt. Docker E2E V2 cần chạy trên máy có Docker.

## Changelog kế thừa

# Changelog

## 0.3.0 2026 11 08

- Tách CLI Java 21 khỏi Spring/Swing; bảo toàn mã V2 trong legacy.
- Thêm domain/ports, Docker-only build/run, fail-closed verdict, safe archive và bounded I/O.
- Thêm problem/evidence/feedback schemas, approved suite, dual Java oracle và immutable run store.
- Thêm rubric, exporters, COUNT_DISTINCT generator/metamorphic/shrinker và selectors.
- Thêm token fingerprints/spans, offline feedback và optional AI SPI mặc định tắt.
- Thêm source Clang tool, Docker build helper, fixtures và integration profile chưa được chạy trong Docker.
- Bổ sung evidence thật, protocol RQ1–RQ8, báo cáo và traceability theo 67 task.

Không tuyên bố scientific release, Windows portability hoặc Docker E2E đã nghiệm thu.
