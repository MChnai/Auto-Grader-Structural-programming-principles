# Hướng dẫn sử dụng bản 2.0.0

## 1. Mở đúng thư mục

Sau khi giải nén, thư mục gốc phải có `pom.xml`, `src`, `scripts`, `problems`, `submissions`, `testcases`, `courses`. Đặt terminal tại đó:

```powershell
$ProjectRoot = (Get-Location).Path
if (-not (Test-Path "$ProjectRoot/pom.xml")) { throw "Hãy mở terminal tại thư mục gốc V2" }
java -version
python --version
python scripts/course.py check
```

Maven chỉ cần khi build source; JAR đóng gói đã kèm dependency. Chấm cần Docker Linux. Python runner chỉ dùng thư viện chuẩn. Không cần API key AI.

## 2. Build và chọn JAR

```powershell
mvn -B -ntp clean verify
if ($LASTEXITCODE -ne 0) { throw "Build chưa thành công" }
$Jar = "$ProjectRoot/target/autograder-x-cli.jar"
java -jar $Jar --version
```

Kỳ vọng `AutoGrader-X 2.0.0`. Runner mặc định ưu tiên target vừa build, sau đó dist. Muốn chỉ rõ:

```powershell
python scripts/course.py validate --jar "$ProjectRoot/target/autograder-x-cli.jar" --problem-format both
```

## 3. Cấu hình Docker và dùng lại image cũ

Mở Docker Desktop, chờ Engine running, kiểm tra:

```powershell
docker info
```

Nếu đã có dự án trước trên cùng máy, dùng lại image bằng cách kiểm tra ID thật trước khi ghi cấu hình mới:

```powershell
$OldProject = "G:/STUDY/HKI_3Year/DACN/AutoGrader-X_Source_CapNhat/AutoGrader-X"
$Image = (Get-Content "$OldProject/workspace/sandbox-image.txt" -Raw).Trim()
docker image inspect $Image --format '{{.Id}}'
if ($LASTEXITCODE -ne 0) { throw "Image cũ không có trên máy này" }
New-Item -ItemType Directory -Path "$ProjectRoot/workspace" -Force | Out-Null
$Image | Set-Content "$ProjectRoot/workspace/sandbox-image.txt" -Encoding ascii
$env:AUTOGRADER_SANDBOX_IMAGE = $Image
```

Nếu chưa có image, chạy:

```powershell
python scripts/prepare_sandbox.py
if ($LASTEXITCODE -ne 0) { throw "Chuẩn bị image chưa thành công" }
$Image = (Get-Content workspace/sandbox-image.txt -Raw).Trim()
$env:AUTOGRADER_SANDBOX_IMAGE = $Image
```

Kiểm tra trước khi chấm:

```powershell
java -jar $Jar --image $Image doctor
```

Doctor cần PASS. `imageConfigured=true` chỉ nói ID hợp lệ; Docker chưa kết nối hoặc image không có thì vẫn BLOCKED. Mở terminal mới có thể để runner tự đọc file workspace/sandbox-image.txt.

## 4. Kiểm tra dữ liệu và validate

```powershell
python scripts/course.py check
python scripts/course.py list --only T01_TIME
python scripts/course.py validate --problem-format both
```

Check kiểm tra 40 suite hash, file in/out, ZIP/source, checksum dữ liệu. Validate gọi Java cho cả JSON/YAML và yêu cầu approval APPROVED. Check và validate không cần Docker. JSON/YAML biểu diễn cùng 40 bài, không tính thành 80 đề.

## 5. Chạy theo nhóm

```powershell
# Một bài, cả mẫu đúng/sai/CE và mẫu đúng một phần
python scripts/course.py grade --only T01_TIME

# Ba mức điểm trung gian 2, 4, 8
python scripts/course.py grade --variants PARTIAL

# 40 bài đúng
python scripts/course.py grade --variants AC

# Toàn bộ 123 bài nộp
python scripts/course.py grade --variants all

# Chỉ chủ đề chuỗi và struct
python scripts/course.py grade --only T07 T08 --variants AC,WA,CE

# Chỉ một mẫu điểm 8
python scripts/course.py grade --only TIME_PARTIAL_08
```

`--only` nhận ID/prefix của bài hoặc case. Các mẫu PARTIAL đều thuộc T01_TIME. `--problem-format both` chỉ dùng cho validate; grade chọn json hoặc yaml để không chấm một đề hai lần.

Có thể gọi wrapper:

```powershell
& ./scripts/run_v2.ps1 -Mode grade -Variants PARTIAL
```

Nếu chính sách máy chặn .ps1, dùng lệnh Python. Runner không gọi compiler hoặc executable sinh viên trên host; mọi bài chấm đều gọi CLI Java.

## 6. Đọc kết quả

Mỗi lần có thư mục mới `workspace/course-results/<timestamp>/` gồm:

| File/thư mục | Nội dung |
|---|---|
| `summary.csv` / `summary.json` | Điểm kỳ vọng, điểm thực, số test đúng, verdict, PASS/FAIL/BLOCKED |
| `logs/doctor.stdout.json` | Nguyên nhân kiểm tra môi trường |
| `logs/<case>.*` | Stdout/stderr của CLI, ở ngoài evidence |
| `runs/<case>/report.json` | Báo cáo chấm thực tế |
| Các file khác trong run | Bộ bằng chứng gốc do hệ thống tạo |

Với mặc định JSON: 40 hàng VALIDATE + 123 hàng grade; số hàng summary không phải số sinh viên. Khi validate both, có 80 hàng validate.

```powershell
$Latest = Get-ChildItem "$ProjectRoot/workspace/course-results" -Directory |
    Sort-Object Name -Descending | Select-Object -First 1
Import-Csv "$($Latest.FullName)/summary.csv" |
    Format-Table problem,caseId,status,expectedScore,score,actual
```

Điểm đúng một phần là 2, 4, 8 nếu số test ACCEPTED lần lượt 3/15, 6/15, 12/15. Verdict là WRONG_ANSWER vì còn test sai. CE và WA định dạng toàn bộ có 0 điểm. Lỗi hạ tầng là NOT_GRADED, điểm null.

Runner exit 0 khi mọi kiểm tra đạt; exit 1 khi có FAIL; exit 3 khi có BLOCKED mà không FAIL. Không suy ra điểm sinh viên từ exit của lệnh grade Java.

Kết quả lịch sử trong `evidence/imported` không phải kết quả mới của bản 2.0.0. Một số lần lịch sử bị BLOCKED vẫn được giữ nguyên.

## 7. Chấm bài thật

Runner course chỉ chạy mẫu có expected trong manifest. Với bài sinh viên thật, chọn đúng đề, dùng grade run hoặc batch:

```powershell
$Run = "$ProjectRoot/workspace/runs/real-" + (Get-Date -Format "yyyyMMdd-HHmmss-fff")
java -jar $Jar --image $Image grade run `
  --submission "G:/SUBMISSIONS/student-001.zip" `
  --problem "$ProjectRoot/problems/ltct/T01_TIME.json" `
  --output $Run
```

```powershell
$StudentZips = @(Get-ChildItem "G:/SUBMISSIONS/T01_TIME/*.zip" -File | ForEach-Object { $_.FullName })
if ($StudentZips.Count -eq 0) { throw "Chưa có ZIP" }
$Batch = "$ProjectRoot/workspace/batches/real-" + (Get-Date -Format "yyyyMMdd-HHmmss-fff")
java -jar $Jar --image $Image grade batch @StudentZips `
  --problem "$ProjectRoot/problems/ltct/T01_TIME.json" --workers 1 --output $Batch
```

Một batch chỉ có một đề. ZIP trùng nội dung bị từ chối dù tên file khác nhau. Để tiếp tục batch cũ, dùng cùng đường dẫn output và --resume theo CLI.

## 8. Sửa test hoặc bài nộp

ZIP trong submissions mới là đầu vào thật. Sửa source trong submission_sources phải nén lại ZIP. Nếu sửa test, đồng bộ JSON/YAML và in/out, đóng suite hash, tăng version problem/suite rồi cập nhật manifest/checksum. Check sẽ phát hiện khác biệt. Bộ phát hành này không tự sửa đáp án hoặc thay expected theo bài sai.

Rubric correctness-only chỉ đo kết quả chạy. Yêu cầu tổ chức hàm, dùng struct/con trỏ, menu, đặt tên cần xem mã. Đề đã chuyển thể hợp đồng stdin/stdout theo statements; chuỗi dùng ASCII như bản mẫu trước. Giữ test SECRET và đáp án cho người chấm khi dùng thật.
