# Kiểm tra điểm trung gian 2, 4, 8

Gói bổ sung cho AutoGrader-X 0.3.0, dùng nguyên cấu hình T01_TIME (15 test, thang 10, correctness-only) của bộ LTCT trước. Không sửa code Java, không sửa test hoặc đáp án để ép điểm. Ba bài nộp có lỗi logic thường gặp; số test đúng được tính từ hành vi của chương trình.

| ZIP bài nộp | Lỗi | Test đúng kỳ vọng | Điểm kỳ vọng |
|---|---|---:|---:|
| SV004_TIME_02.zip | Lấy n làm phần giây thay vì n % 60 | 3/15 | 2 |
| SV005_TIME_04.zip | Lấy n / 60 làm phần phút thay vì (n % 3600) / 60 | 6/15 | 4 |
| SV006_TIME_08.zip | Lấy phần giờ modulo 24 | 12/15 | 8 |

Cả ba đều có verdict toàn bài WRONG_ANSWER. Điểm vẫn khác 0 vì mỗi bài đúng một phần test.

## Chạy

1. Giải nén gói vào một thư mục riêng, ví dụ `G:/STUDY/HKI_3Year/DACN/AutoGrader-X_DiemThanhPhan`.
2. Mở Docker Desktop, chờ Engine running.
3. Trong PowerShell tại thư mục có `run_partial.py`, chạy:

```powershell
$ProjectRoot = "G:/STUDY/HKI_3Year/DACN/AutoGrader-X_Source_CapNhat/AutoGrader-X"
$Jar = "$ProjectRoot/target/autograder-x-cli.jar"
$Image = (Get-Content "$ProjectRoot/workspace/sandbox-image.txt" -Raw).Trim()
python ./run_partial.py --jar $Jar --image $Image
```

Runner validate cấu hình, chạy doctor, chấm qua JAR/Docker, đọc `score.total` và đếm test ACCEPTED từ report thực, rồi verify evidence. Mỗi lần tạo thư mục results mới; không chạy bài nộp trên host. Python chỉ cần thư viện chuẩn.

Kỳ vọng:

```text
TIME_PARTIAL_02: PASS; verdict=WRONG_ANSWER; accepted=3/15; score=2.0
TIME_PARTIAL_04: PASS; verdict=WRONG_ANSWER; accepted=6/15; score=4.0
TIME_PARTIAL_08: PASS; verdict=WRONG_ANSWER; accepted=12/15; score=8.0
```

Đây là expected output, chưa phải kết quả Docker quan sát trong môi trường tạo gói. Kết quả thật nằm trong results/<timestamp>/summary.csv, summary.json và runs/<id>/report.json.

Muốn chấm riêng bằng CLI:

```powershell
$Run = "./time-partial-08-" + (Get-Date -Format "yyyyMMdd-HHmmss-fff")
java -jar $Jar --image $Image grade run --submission ./submissions/SV006_TIME_08.zip --problem ./problems/T01_TIME.json --output $Run
$Report = Get-Content "$Run/report.json" -Raw | ConvertFrom-Json
$Report.assessmentStatus
$Report.score.total
$Report.tests | Select-Object testId, assessmentStatus
```

Không đưa các ZIP mới vào runner cũ với nhãn AC; runner cũ kỳ vọng AC=10 và chỉ biết 120 bài trong manifest cũ. Dùng runner trong gói này hoặc grade run.

## Phạm vi đã kiểm tra khi tạo

- Biên dịch cả 3 mã nguồn C++17 bằng GCC; chạy mỗi mẫu trên 15 input gốc và so sánh expected: đạt lần lượt 3, 6, 12 test.
- Tính điểm theo công thức hiện có: 10 * accepted / total, làm tròn 2 chữ số: 2, 4, 8.
- Giữ nguyên JSON cấu hình, hash phê duyệt và đáp án của T01_TIME.
- Chưa thực thi Java/Docker ở môi trường tạo gói; cần chạy lệnh trên máy người dùng để xác minh report thực tế.
- Mã nguồn mẫu đã giải nén nằm trong sources/. Kết quả native riêng từng test nằm trong VERIFICATION.json.

Bộ này kiểm tra điểm cho bài đúng một phần, không dùng làm bằng chứng toàn bộ hệ thống đã được nghiệm thu.
