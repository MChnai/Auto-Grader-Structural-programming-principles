# Nạp và chạy bộ bài thực hành Nguyên lý lập trình cấu trúc

Bộ mẫu dành cho AutoGrader-X 0.3.0, Java 21, Python 3.10+, Windows PowerShell và Docker Desktop dùng Linux containers. Các đường dẫn dưới đây là ví dụ; thay bằng đường dẫn trên máy bạn.

## 1. Bộ này có những gì?

| Thành phần | Số lượng | Vai trò |
|---|---:|---|
| Bài toán | 40 | Chọn lọc và chuyển thể từ cả 9 chủ đề giáo trình |
| JSON | 40 | Cấu hình dùng trực tiếp với `--problem` |
| YAML | 40 | Nội dung tương đương JSON, dùng thay thế |
| Testcase | 600 | Mỗi bài 15 test, có input và expected |
| ZIP bài nộp | 120 | Mỗi bài gồm AC, WA do in dư lời nhắc, CE |
| Mã nguồn đã giải nén | 120 thư mục | Để xem và sửa mẫu; ZIP là đầu vào được chấm |
| Đề bài chuyển thể | 40 Markdown | Quy ước stdin/stdout, giới hạn, nguồn/trang |
| Script chạy | Python và PowerShell | Kiểm tra cấu hình, chấm nhiều bài, tổng hợp kết quả |

`DANH_MUC_BAI.md` liệt kê từng bài. `VERIFICATION.md` nêu chính xác phần đã kiểm tra trước khi bàn giao.

Các file AC là lời giải tham chiếu do tạo mới; AC/WA/CE đều là bài nộp tổng hợp, không phải bài của sinh viên thật. Nhãn AC/WA/CE là **kỳ vọng**, phải chạy trên máy chấm để có kết quả quan sát thực tế.

## 2. Cách chuyển giáo trình thành bài chấm

Giáo trình có bài nhập/xuất tương tác, nhiều chức năng và yêu cầu viết hàm, menu, thư viện, struct hoặc con trỏ. Bộ này chọn các chức năng có đầu ra xác định; quy ước lại stdin/stdout và bổ sung miền dữ liệu, vị trí bắt đầu từ 0, cách xử lý hòa, chuỗi rỗng, số thập phân.

- Bốn bài chủ đề 4 giữ giao thức menu: nhập n, các mã lựa chọn và cuối cùng 0. Test có thể gọi nhiều chức năng trong cùng một lần chạy. Không in hình menu hoặc lời nhắc.
- Các chức năng mảng/ma trận/chuỗi/struct/con trỏ được tách thành bài độc lập, không yêu cầu in menu. Đây là chuyển thể để kiểm tra từng chức năng; không đại diện cho nghiệm thu toàn bộ chương trình menu trong giáo trình.
- Ma trận được chọn trên miền số nguyên để đầu ra duy nhất và dễ kiểm tra; đây là miền con của bài toán ma trận số thực.
- Chuỗi và tên dùng ASCII, không dùng tiếng Việt có dấu. Sinh viên biết chính xác miền này qua đề bài.
- Bài quản lý sinh viên chọn chức năng sắp điểm/xếp loại, không xây dựng toàn bộ hệ quản lý trong sách.
- Các yêu cầu dùng hàm/con trỏ/struct, cách tổ chức mã và không dùng thư viện bị cấm vẫn cần người chấm xem mã. Grade hiện chỉ tính điểm đúng đắn.

Mỗi file `statements/ID.md` là hợp đồng chấm chính xác. Giảng viên cần công bố quy ước này cho sinh viên trước khi chấm. Không đem chương trình tương tác theo sách, còn `Nhap n:`, `_getch()`, `system("pause")`, vào chấm mà chưa sửa cho tương thích.

## 3. Giải nén và kiểm tra môi trường

Ví dụ dự án nằm ở `G:/STUDY/AutoGrader-X`, gói vừa tải là `G:/Downloads/AutoGrader-X_LTCT_Pack.zip`:

```powershell
$ProjectRoot = "G:/STUDY/AutoGrader-X"
Expand-Archive -LiteralPath "G:/Downloads/AutoGrader-X_LTCT_Pack.zip" -DestinationPath "$ProjectRoot/workspace/course-packs"
$Pack = "$ProjectRoot/workspace/course-packs/AutoGrader-X_LTCT"
$Jar = "$ProjectRoot/target/autograder-x-cli.jar"
Test-Path "$Pack/manifest.json"
Test-Path $Jar
java -version
python --version
docker info
$env:AUTOGRADER_SANDBOX_IMAGE = (Get-Content "$ProjectRoot/workspace/sandbox-image.txt" -Raw).Trim()
java -jar $Jar doctor
if ($LASTEXITCODE -ne 0) { throw "Docker/image chua san sang; doc ket qua doctor" }
```

Giải nén vào thư mục mới nếu đã có bản cũ. Hai lệnh Test-Path phải trả True; Java phải là 21 trở lên; doctor cần `status=PASS` và exit 0. Chỉ build lại JAR nếu đang sửa source hoặc chưa có JAR; không cần build chỉ vì thêm bộ bài này. Image cần được chuẩn bị theo hướng dẫn hệ thống gốc. Không phải mua API AI cho luồng này.

## 4. Nạp cấu hình: không cần import vào cơ sở dữ liệu

AutoGrader-X hiện là CLI, chưa có màn hình upload hay CSDL quản lý khóa học. “Nạp” nghĩa là đặt file ở một đường dẫn và truyền file đó bằng `--problem`. Bài nộp được truyền bằng `--submission`.

**Cách khuyến nghị:** giữ nguyên cả gói trong `$Pack`. Script đã dùng đường dẫn tuyệt đối và ghép đúng từng bài với từng cấu hình. Không cần sao chép thêm.

**Nếu muốn đưa vào thư mục problems của dự án:** chỉ sao chép một định dạng, ví dụ JSON:

```powershell
New-Item -ItemType Directory -Path "$ProjectRoot/problems/LTCT" -Force | Out-Null
Copy-Item -Path "$Pack/problems/*.json" -Destination "$ProjectRoot/problems/LTCT"
```

Không cần sao chép đồng thời JSON và YAML: đó là hai cách biểu diễn cùng 40 bài, không phải 80 bài khác nhau. Script trong gói vẫn đọc cấu hình trong `$Pack/problems`; nếu sửa bản đã sao chép, lệnh tự chạy của bạn phải trỏ tới bản đó.

## 5. Kiểm tra tất cả cấu hình trước khi chấm

Không cần Docker cho bước validate:

```powershell
python "$Pack/tools/run_all.py" --jar $Jar --mode validate
if ($LASTEXITCODE -ne 0) { throw "Co cau hinh khong hop le; xem summary va logs" }
```

Lệnh trên kiểm tra 40 file JSON bằng **chính AutoGrader-X**. Muốn kiểm tra cả bản YAML:

```powershell
python "$Pack/tools/run_all.py" --jar $Jar --mode validate --problem-format yaml
```

Mỗi bài cần cả `status=PASS` và `approval=APPROVED`. Script không chỉ nhìn exit code 0.

Các suite đã đóng hash theo quy tắc trong source hệ thống. `approvedBy=AUTO_GENERATED_DEMO_VERIFIED_LOCAL_NOT_TEACHER_APPROVAL` là nhãn mẫu, không phải tên giảng viên hoặc chữ ký số. Hệ thống chấp nhận cấu hình theo hash; điều này không thay thế việc giảng viên duyệt chất lượng đề và test trước khi dùng chính thức.

## 6. Chấm một bài đúng để thử trước

Dùng bài đổi thời gian, n=3770 cho kết quả 1:2:50:

```powershell
$Id = "T01_TIME"
$Run = "$ProjectRoot/workspace/runs/ltct-time-" + (Get-Date -Format "yyyyMMdd-HHmmss-fff")
java -jar $Jar grade run `
  --submission "$Pack/submissions/$Id/SV001_AC.zip" `
  --problem "$Pack/problems/$Id.json" `
  --output $Run
$GradeExit = $LASTEXITCODE
Get-Content "$Run/report.json" -Raw
java -jar $Jar evidence verify --run $Run
java -jar $Jar grade explain --run $Run
```

Kỳ vọng: `assessmentStatus=ACCEPTED`, `score.total=10`, 15 testcase. `$Run` phải chưa tồn tại. Không tạo thư mục `$Run` trước lệnh grade. Nếu không dùng `--output`, hệ thống tự tạo thư mục; dùng đường dẫn rõ ràng thuận tiện hơn để đọc kết quả.

## 7. Thử mẫu sai và lỗi biên dịch

Đổi `--submission` tương ứng và dùng tên run mới:

| Bài nộp | Nội dung | Verdict kỳ vọng | Điểm |
|---|---|---|---:|
| `SV001_AC.zip` | Đúng quy ước và thuật toán | ACCEPTED | 10 |
| `SV002_WA.zip` | Thuật toán đúng nhưng thêm `Ket qua: ` | WRONG_ANSWER | 0 |
| `SV003_CE.zip` | Thiếu dấu `;` trong main | COMPILE_ERROR | 0 |

WA trong gói này minh họa lỗi định dạng phổ biến; không phải 40 biến thể lỗi thuật toán. CE và WA được hệ thống chấm thành công thì CLI vẫn có thể trả exit 0. Luôn đọc verdict/score, không suy ra điểm từ `$LASTEXITCODE`.

`NOT_GRADED`, điểm null hoặc lỗi Docker là chưa chấm được; không được coi đó là 0 điểm sinh viên.

## 8. Chạy toàn bộ 40 bài đúng

```powershell
python "$Pack/tools/run_all.py" --jar $Jar --mode grade --variants AC
```

Script sẽ:

1. Validate tất cả cấu hình được chọn và kiểm tra approval.
2. Chạy doctor; nếu không PASS thì ghi BLOCKED.
3. Gọi grade run cho từng bài với đúng JSON/YAML tương ứng.
4. Kiểm tra verdict, điểm, 15 test AC và verify evidence.
5. Ghi `summary.json`, `summary.csv`, logs và các run trong một thư mục kết quả mới.

Không có thao tác biên dịch/chạy bài sinh viên trực tiếp trên máy host trong script này; mọi lần chấm đều gọi JAR để chạy Docker.

## 9. Chạy toàn bộ 120 bài nộp mẫu

```powershell
python "$Pack/tools/run_all.py" --jar $Jar --mode grade --variants AC,WA,CE
```

Lệnh chạy tuần tự để dễ theo dõi. Đây là 120 lần chấm; ngoài 600 lượt test của 40 mẫu AC, còn chạy test cho mẫu WA và kiểm tra biên dịch CE. Không đặt kỳ vọng thời gian cố định vì mỗi lần khởi động Docker và biên dịch có chi phí.

`summary` có cả hàng VALIDATE và hàng bài nộp; với toàn gói sẽ có 40 hàng validate + 120 hàng grade, không phải 160 bài sinh viên.

Chọn từng chủ đề hoặc một vài bài:

```powershell
python "$Pack/tools/run_all.py" --jar $Jar --variants AC,WA,CE --only T01
python "$Pack/tools/run_all.py" --jar $Jar --variants AC --only T07 T08
python "$Pack/tools/run_all.py" --jar $Jar --variants AC --only T06_SPIRAL T09_CIRCULAR_SUM
```

Mỗi lần tự tạo thư mục riêng trong `$Pack/results`. Có thể chọn chỗ khác nhưng đường dẫn phải chưa tồn tại:

```powershell
$Results = "$ProjectRoot/workspace/ltct-results-" + (Get-Date -Format "yyyyMMdd-HHmmss-fff")
python "$Pack/tools/run_all.py" --jar $Jar --variants AC,WA,CE --results $Results
```

Hoặc dùng wrapper PowerShell (gọi từ PowerShell, không cần đổi chính sách thực thi toàn máy):

```powershell
& "$Pack/CHAY_NHANH.ps1" -ProjectRoot $ProjectRoot -Mode validate
& "$Pack/CHAY_NHANH.ps1" -ProjectRoot $ProjectRoot -Variants "AC,WA,CE" -Only T01_TIME
```

Nếu máy chặn file .ps1 do chính sách thực thi, dùng lệnh `python ...run_all.py` phía trên.

## 10. Chấm nhiều sinh viên cho cùng một bài bằng grade batch

Lệnh batch chỉ nhận **một problem cho toàn bộ ZIP trong lần gọi**. Không gom ZIP của 40 đề khác nhau vào một batch. Script run_all ở trên xử lý việc ghép đúng đề cho bạn.

Ví dụ ba sinh viên cùng bài T05_FIND:

```powershell
$Id = "T05_FIND"
$BatchOut = "$ProjectRoot/workspace/batches/ltct-find-" + (Get-Date -Format "yyyyMMdd-HHmmss-fff")
java -jar $Jar grade batch `
  "$Pack/submissions/$Id/SV001_AC.zip" `
  "$Pack/submissions/$Id/SV002_WA.zip" `
  "$Pack/submissions/$Id/SV003_CE.zip" `
  --problem "$Pack/problems/$Id.json" `
  --workers 1 `
  --output $BatchOut
```

Có thể dùng workers 2 trên máy đủ tài nguyên; giới hạn hiện tại 1..4. Mỗi bài có thư mục evidence riêng. Hệ thống đặt thư mục theo hash; tìm `report.json` trong cây batch để đọc verdict/điểm và hash nhận dạng. Batch summary có trạng thái tổng hợp.

Nếu tác vụ bị gián đoạn, gọi lại **đúng các ZIP, cấu hình, image và `$BatchOut` cũ**, thêm `--resume`. Không dùng timestamp mới khi muốn tiếp tục batch cũ. Batch từ chối ZIP trùng nội dung; không sao chép nguyên một ZIP rồi chỉ đổi tên thành hai sinh viên trong cùng batch.

## 11. Đọc kết quả và xuất báo cáo

```powershell
$Report = Get-Content "$Run/report.json" -Raw | ConvertFrom-Json
$Report.assessmentStatus
$Report.score.total
$Report.tests | Select-Object testId, assessmentStatus, wallMs, reason
java -jar $Jar report export --run $Run --format markdown --output "$Run-report.md"
java -jar $Jar feedback generate --run $Run --provider rules --language vi
```

Xuất báo cáo ra **ngoài thư mục run**, như `$Run-report.md`; thêm file vào trong run có thể làm verify evidence thất bại.

Với run_all, mở `summary.csv` bằng Excel hoặc đọc:

```powershell
Import-Csv "$Results/summary.csv" | Format-Table problem,variant,status,actual,score
```

Biến `$Results` chỉ có giá trị khi bạn đã đặt nó ở bước trước. Nếu dùng thư mục tự sinh, lấy đường dẫn script in ở cuối.

- PASS: kết quả đúng kỳ vọng của mẫu (WA/CE cũng PASS nếu trả đúng loại lỗi và điểm).
- FAIL: lệch verdict/điểm/test hoặc verify evidence không đạt; đọc logs tương ứng.
- BLOCKED: môi trường/pipeline chưa chấm được.
- Exit script 0: không FAIL/BLOCKED; 1: có FAIL; 3: có BLOCKED mà không có FAIL.

## 12. Thay mẫu bằng bài sinh viên thật

1. Chọn đề, phát file statement tương ứng; giữ JSON/YAML và các test SECRET cho người chấm.
2. Mỗi sinh viên nộp ZIP mã nguồn C++17. Đọc stdin, xuất stdout đúng hợp đồng; không nộp `.exe`, thư viện host hoặc project cần CMake chưa được hỗ trợ.
3. Đặt tất cả bài của cùng đề vào một thư mục riêng.
4. Giữ ZIP gốc để đối chiếu hash; truyền chúng cho grade batch hoặc grade run.

Ví dụ với thư mục nhận bài thật:

```powershell
$Id = "T01_TIME"
$StudentZips = @(Get-ChildItem "$ProjectRoot/submissions/real/$Id/*.zip" -File | ForEach-Object { $_.FullName })
if ($StudentZips.Count -eq 0) { throw "Chua co ZIP bai nop" }
$BatchOut = "$ProjectRoot/workspace/batches/real-time-" + (Get-Date -Format "yyyyMMdd-HHmmss-fff")
java -jar $Jar grade batch @StudentZips --problem "$Pack/problems/$Id.json" --workers 1 --output $BatchOut
```

Runner mẫu chỉ biết 120 bài trong manifest và điểm kỳ vọng; để chấm bài thật, dùng grade run/batch như trên. Không dùng kỳ vọng AC=10 để đánh giá PASS/FAIL bài thật.

## 13. Sửa đề, test hoặc duyệt lại suite

Chỉnh file JSON bản nháp và giữ các khóa đúng schema. Không thêm title/description/sourcePage vào JSON vì loader bật FAIL_ON_UNKNOWN_PROPERTIES; thông tin này nằm trong statements/catalog.

Sau khi **tự xem lại input và đáp án**, đóng hash với tên người duyệt và version mới:

```powershell
python "$Pack/tools/reapprove.py" `
  --input "$Pack/problems/T01_TIME.json" `
  --output "$Pack/problems/T01_TIME_reviewed_v2.json" `
  --reviewed-by "Tran Ngoc Nhu Y" `
  --version "2.0.0"
java -jar $Jar problem validate "$Pack/problems/T01_TIME_reviewed_v2.json"
```

`reapprove.py` chỉ tính hash và ghi metadata; không kiểm chứng đáp án, không sửa lỗi đề, không tạo chữ ký số. File output phải chưa tồn tại. Muốn chạy bản mới, truyền chính đường dẫn bản mới vào --problem. Runner mẫu vẫn trỏ các ID bản gốc; sửa manifest/runner chỉ khi bạn chủ động tạo bộ mẫu phiên bản mới.

Không dùng hash SHA256 của toàn file JSON làm approvalHash: hệ thống hash danh sách tests được canonical hóa. Sửa bất kỳ input/expected/origin/visibility nào phải đóng hash lại. JSON và YAML là hai file độc lập; sửa một file không tự cập nhật file kia. `testcases/*.in`/`*.out` là bản xuất để kiểm tra; sửa ở đó cũng không tự đổi suite trong JSON/YAML.

## 14. Lỗi thường gặp

| Hiện tượng | Hướng xử lý |
|---|---|
| Không thấy JAR | Chỉnh ProjectRoot, kiểm tra target; build lại nếu chưa package |
| Doctor BLOCKED | Mở Docker Desktop, chuyển Linux containers, nạp đúng image ID |
| SUITE_NOT_APPROVED | Bộ test đã bị sửa hoặc approvedBy trống; duyệt rồi reapprove |
| Mẫu AC bị WA | Kiểm tra ghép đúng problem, giữ nguyên ZIP và expected; xem comparison |
| Mẫu AC bị TLE | Đọc từng test/log Docker; timeMs đang 5000 gồm chi phí Docker, cần hiệu chỉnh trên máy chấm nếu có bằng chứng quá tải |
| Run đã tồn tại | Dùng đường dẫn mới; với batch cũ muốn tiếp tục thì thêm --resume |
| Chỉnh main.cpp nhưng kết quả không đổi | Bạn vẫn truyền ZIP cũ; phải nén lại bài nộp |
| Compiler báo nhiều main | ZIP chứa nhiều lời giải, mỗi lời giải có main; mỗi bài nộp chỉ để một chương trình |
| Chuỗi có dấu bị sai | Bộ đề chuỗi quy định ASCII; không dùng làm bộ kiểm tra Unicode |
| Sửa `.in/.out` nhưng chấm không đổi | Grade đang đọc suite trong JSON/YAML, cần cập nhật đúng file problem |
| Runner PASS ở WA/CE | PASS nghĩa đúng kỳ vọng kiểm thử, không phải sinh viên được điểm cao |

## 15. Phạm vi kiểm tra trước khi bàn giao

Xem `VERIFICATION.md` và `VERIFICATION.json`. Đã dùng GCC C++17 trên các mẫu do tạo mới để đối chiếu 600 đầu ra AC, 600 đầu ra WA và 40 lỗi biên dịch CE; đã kiểm tra JSON/YAML tương đương và hash theo quy tắc source. Đây không phải kết quả chạy Docker của AutoGrader-X.

Hãy bắt đầu bằng validate toàn bộ, chấm riêng T01_TIME, rồi chạy 40 AC và cuối cùng 120 mẫu. Dữ liệu trong gói dành cho luyện tập/khởi tạo ngân hàng bài; 15 test mỗi bài không chứng minh chương trình đúng với mọi input và không thay thế bộ test giảng viên duyệt cho kỳ thi.
