# AutoGrader-X V2 — Nguyên lý lập trình cấu trúc

Bản **2.0.0** gom mã nguồn CLI Java 21, bộ bài LTCT và bộ điểm trung gian thành một dự án. Repository: [MChnai/Auto-Grader-Structural-programming-principles](https://github.com/MChnai/Auto-Grader-Structural-programming-principles).

| Nội dung đang dùng | Số lượng |
|---|---:|
| Bài LTCT | 40 |
| Cấu hình JSON / YAML | 40 / 40 |
| Testcase LTCT | 600 |
| File input / expected output | 600 `.in` / 600 `.out` |
| ZIP bài nộp trong manifest | 123 |
| Bài đúng / sai định dạng / lỗi biên dịch | 40 / 40 / 40 |
| Bài đúng một phần, điểm kỳ vọng 2 / 4 / 8 | 3 |

Các mẫu COUNT_DISTINCT, bộ thử archive A01–A03, mã legacy, báo cáo và evidence gốc được giữ riêng, không tính thêm vào 123 mẫu LTCT.

## Bắt đầu trên Windows

Giải nén bản phát hành, mở PowerShell tại thư mục có `pom.xml` và README này. Không cần giải nén từng ZIP bài nộp hoặc di chuyển thư mục.

```powershell
$ProjectRoot = (Get-Location).Path
Test-Path "$ProjectRoot/pom.xml"
python scripts/course.py check
```

Cần Java 21 và Python 3.10+. Nếu đã có `dist/autograder-x-cli.jar` trong gói phát hành, có thể dùng JAR đó ngay. Để build từ source hoặc sau khi clone Git:

```powershell
mvn -B -ntp clean verify
if ($LASTEXITCODE -ne 0) { throw "Build chưa thành công" }
java -jar target/autograder-x-cli.jar --version
```

Kiểm tra cả 80 cấu hình bằng Java, không cần Docker:

```powershell
python scripts/course.py validate --problem-format both
```

Mở Docker Desktop và chờ Linux Engine chạy. Chuẩn bị image một lần trên máy này:

```powershell
python scripts/prepare_sandbox.py
if ($LASTEXITCODE -ne 0) { throw "Chuẩn bị image chưa hoàn tất" }
$env:AUTOGRADER_SANDBOX_IMAGE = (Get-Content workspace/sandbox-image.txt -Raw).Trim()
```

Nếu đã có image sandbox dùng được từ dự án cũ trên cùng máy, xem cách dùng lại trong [hướng dẫn V2](docs/HUONG_DAN_V2.md). Không tự dùng ID lịch sử trong evidence như cấu hình hiện tại.

Chấm thử rồi chấm toàn bộ:

```powershell
python scripts/course.py grade --variants PARTIAL
python scripts/course.py grade --variants all
```

Runner tự tìm JAR trong `target/`, sau đó `dist/`; tự đọc `workspace/sandbox-image.txt` nếu không truyền image hoặc đặt biến môi trường. Mọi bài nộp được chấm qua JAR/Docker.

## Cấu trúc dữ liệu thống nhất

| Đường dẫn | Nội dung |
|---|---|
| `src/`, `pom.xml` | Mã nguồn và JUnit Java |
| `docker/`, `scripts/prepare_sandbox.py` | Docker sandbox |
| `problems/ltct/` | 40 cặp JSON/YAML; mỗi cấu hình chứa 15 input và đáp án |
| `testcases/ltct/ID/` | Các cặp `.in` / `.out` xuất từ chính cấu hình |
| `submissions/ltct/ID/` | 123 ZIP bài nộp; giữ nguyên ZIP khi chấm |
| `submission_sources/ltct/ID/` | Source đã giải nén để xem/sửa |
| `statements/ltct/` | 40 đề chuyển thể có hợp đồng stdin/stdout |
| `courses/ltct/manifest.json` | Danh sách thống nhất 123 mẫu và điểm kỳ vọng |
| `scripts/course.py` | Một runner cho AC, WA, CE, PARTIAL |
| `evidence/imported/` | Kết quả lịch sử đọc từ gói nguồn bạn cung cấp, giữ nguyên file |
| `reports/original/`, `baseline/`, `legacy/` | Tài liệu và bản gốc phục vụ truy vết |
| `workspace/` | Image ID và kết quả chạy mới, không đưa lên Git |

Không dùng `dataset import` cho `courses/ltct/manifest.json`: đây là manifest của runner môn học, không phải schema dataset nghiên cứu.

## Điểm và kết quả

Với rubric correctness-only, điểm = 10 × số testcase ACCEPTED / tổng testcase, làm tròn 2 chữ số. Một bài có verdict WRONG_ANSWER vẫn có thể được 2, 4, 8 điểm. NOT_GRADED có điểm null.

Kết quả mới ở `workspace/course-results/<timestamp>/`: summary JSON/CSV, logs, evidence từng lần chấm. PASS của runner nghĩa là khớp kỳ vọng; mẫu CE/WA có thể PASS nhưng điểm 0. Xem [hướng dẫn chi tiết](docs/HUONG_DAN_V2.md).

## Version, kiểm chứng và Git

- Version ứng dụng/Maven/CLI/provenance: **2.0.0**. Version problem/rubric/suite độc lập, giữ nguyên khi không sửa nội dung để bảo toàn hash.
- [Kết quả kiểm tra V2](docs/KIEM_CHUNG_V2.md) phân biệt kiểm tra chạy tại môi trường đóng gói và evidence lịch sử.
- [Gom dữ liệu và truy vết](docs/GOP_DU_LIEU_V2.md) mô tả cách hợp nhất ba ZIP.
- [Các lệnh đưa V2 lên GitHub](GIT_PUSH_V2.md) giữ lịch sử V1, push nhánh release và cập nhật main.
- Tài liệu trong `docs/archive/` mô tả cấu trúc cũ; dùng hướng dẫn V2 cho các lệnh hiện hành.
