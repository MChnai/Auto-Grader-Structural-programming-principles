# Đưa AutoGrader-X V2 lên GitHub

Repository đích: https://github.com/MChnai/Auto-Grader-Structural-programming-principles.git

Bản V2 được chuẩn bị trên lịch sử main V1 tại commit `03e147520bdb9da5f5137c9e7e1048aa210a56b9`, trên nhánh `release/v2.0.0`. Không cần tạo repository mới, không dùng `git push --force` hoặc `--allow-unrelated-histories`.

Gói phát hành chứa source, dữ liệu và `git/AutoGrader-X-v2.bundle` chứa lịch sử Git V1 cùng commit tích hợp V2. File bundle chỉ đi kèm ZIP phát hành, không được commit ngược vào repository. JAR trong dist là tiện ích đóng gói; sau clone Git có thể build từ source.

## Cách 1 — Khôi phục commit V2 đã chuẩn bị, rồi push

Dùng PowerShell. Ví dụ giải nén gói phát hành thành `G:/STUDY/HKI_3Year/DACN/AutoGrader-X_V2`. Thư mục checkout mới phải chưa tồn tại.

### Bước 1. Khai báo đường dẫn

```powershell
$ErrorActionPreference = "Stop"
$Package = "G:/STUDY/HKI_3Year/DACN/AutoGrader-X_V2"
$Repo = "G:/STUDY/HKI_3Year/DACN/Auto-Grader-Structural-programming-principles-v2"
$Remote = "https://github.com/MChnai/Auto-Grader-Structural-programming-principles.git"

if (-not (Test-Path "$Package/git/AutoGrader-X-v2.bundle")) {
    throw "Không thấy bundle; kiểm tra đường dẫn giải nén"
}
if (Test-Path $Repo) {
    throw "Thư mục checkout đã tồn tại; chọn một tên thư mục mới"
}
```

### Bước 2. Khôi phục lịch sử và nhánh V2

```powershell
git clone --branch release/v2.0.0 "$Package/git/AutoGrader-X-v2.bundle" $Repo
if ($LASTEXITCODE -ne 0) { throw "Clone bundle chưa thành công" }
Set-Location $Repo
```

### Bước 3. Trỏ origin đến repository GitHub

```powershell
git remote set-url origin $Remote
git remote -v
git fetch origin
if ($LASTEXITCODE -ne 0) { throw "Chưa fetch được repository GitHub" }
```

### Bước 4. Kiểm tra nội dung và quan hệ lịch sử

```powershell
git branch --show-current
git log --oneline -5
git status
python scripts/course.py check
git log --oneline origin/main..HEAD
```

Nhánh hiện hành phải là release/v2.0.0. V2 đã có commit; không cần chạy git add/commit lại khi chưa sửa gì.

Kiểm tra main có cập nhật mới kể từ lúc tạo gói không:

```powershell
git merge-base --is-ancestor origin/main HEAD
$HistoryCheck = $LASTEXITCODE
```

Nếu `$HistoryCheck` bằng 0, có thể push ở bước 5. Nếu bằng 1, main có commit mới cần đưa vào nhánh V2 trước:

```powershell
git merge origin/main
```

Nếu có conflict, đọc từng file, sửa rồi `git add` các file đã xử lý và `git commit`. Muốn quay lại trạng thái trước merge chưa hoàn tất, dùng `git merge --abort`. Chỉ push sau khi merge hoàn tất và kiểm tra lại. Không dùng force để bỏ qua thay đổi của main.

### Bước 5. Push nhánh V2

```powershell
git push -u origin release/v2.0.0
if ($LASTEXITCODE -ne 0) { throw "Push nhánh V2 chưa thành công; đọc lỗi Git phía trên" }
```

Git có thể mở trình duyệt qua Git Credential Manager để đăng nhập tài khoản có quyền ghi repository. Nếu dùng GitHub CLI trên máy bạn, có thể đăng nhập trước bằng `gh auth login`. Không đặt token vào URL hoặc ghi token vào file dự án.

### Bước 6. Đưa V2 vào main

Nếu bạn muốn main chuyển sang bản V2 ngay, sau khi đã hoàn tất bước kiểm tra lịch sử:

```powershell
git push origin release/v2.0.0:main
if ($LASTEXITCODE -ne 0) { throw "Main chưa được cập nhật; đọc lỗi Git hoặc quy tắc bảo vệ nhánh" }
```

Lệnh push thông thường chỉ chấp nhận fast-forward. Nếu main được bảo vệ, mở Pull Request từ release/v2.0.0 sang main trên GitHub để merge theo quy tắc của repository. Nếu main vừa có commit mới, fetch rồi merge origin/main vào nhánh V2 như bước 4, kiểm tra lại, sau đó push lại.

### Bước 7. Đánh dấu phiên bản

Sau khi nhánh V2 được push thành công, kiểm tra tag chưa có:

```powershell
git ls-remote --tags origin refs/tags/v2.0.0
```

Nếu lệnh trên không trả tag nào:

```powershell
git tag v2.0.0
git push origin v2.0.0
```

Nếu tag đã tồn tại, giữ nguyên tag cũ và kiểm tra nó trỏ tới bản nào; không force tag. Lightweight tag không cần tạo commit mới.

### Bước 8. Build sau clone và chấm thử

```powershell
mvn -B -ntp clean verify
if ($LASTEXITCODE -ne 0) { throw "Build chưa thành công" }
java -jar target/autograder-x-cli.jar --version
python scripts/course.py validate --problem-format both
```

Chuẩn bị image theo `docs/HUONG_DAN_V2.md`, sau đó:

```powershell
python scripts/course.py grade --variants PARTIAL
python scripts/course.py grade --variants all
```

Workspace và image không được mang theo trong Git. Các kết quả lịch sử đính kèm ở evidence/imported đã được lưu như dữ liệu đối chiếu; kết quả mới ở workspace/course-results sẽ không xuất hiện trong git status.

## Cách 2 — Tự tạo commit V2 từ ZIP, không dùng bundle

Cách này phù hợp nếu bạn muốn commit tích hợp mang thông tin Git của chính bạn.

1. Clone GitHub vào một thư mục mới và tạo nhánh.
2. Chép toàn bộ source V2 từ gói đã giải nén vào checkout; không chép thư mục git/ đi kèm, workspace/ hoặc target/.
3. Kiểm tra, commit và push.

Các lệnh:

```powershell
$Package = "G:/STUDY/HKI_3Year/DACN/AutoGrader-X_V2"
$Repo = "G:/STUDY/HKI_3Year/DACN/AutoGrader-X-v2-own-commit"
$Remote = "https://github.com/MChnai/Auto-Grader-Structural-programming-principles.git"
git clone $Remote $Repo
if ($LASTEXITCODE -ne 0) { throw "Clone chưa thành công" }
Set-Location $Repo
git switch -c release/v2.0.0

# Di chuyển phần src và scripts V1 để tránh để lẫn lớp cũ vào build V2.
# Bản sao V1 đầy đủ cũng đã có trong baseline/github-v1-03e1475.zip.
New-Item -ItemType Directory -Path legacy/github-checkout-v1 -Force | Out-Null
if (Test-Path src) { Move-Item src legacy/github-checkout-v1/src }
if (Test-Path scripts) { Move-Item scripts legacy/github-checkout-v1/scripts }

robocopy $Package $Repo /E /XD .git git target workspace __pycache__ /XF SHA256SUMS.txt
$CopyExit = $LASTEXITCODE
if ($CopyExit -ge 8) { throw "Sao chép thất bại: robocopy exit $CopyExit" }

python scripts/course.py check
git add -A
git status
git diff --cached --stat
git commit -m "[V2] Integrate CLI, LTCT corpus and partial scoring fixtures"
if ($LASTEXITCODE -ne 0) { throw "Commit chưa thành công; kiểm tra cấu hình user.name/user.email" }
git push -u origin release/v2.0.0
```

Nếu Git yêu cầu danh tính, đặt user.name và user.email bằng thông tin GitHub của chính bạn rồi chạy lại commit. Không cần dùng --global nếu chỉ muốn cấu hình trong repository này.

Sau đó áp dụng bước cập nhật main/tag của cách 1. Các file legacy ở cách 2 có thể nhiều hơn commit chuẩn bị sẵn; runtime V2 vẫn chỉ build src hiện hành.

## Những nội dung được Git quản lý

Source Java/Python, POM, Dockerfile, 40 đề, 600 cặp test, 123 ZIP mẫu, source mẫu, manifest/checksum, tài liệu và evidence lịch sử đã nhập. `.gitignore` chỉ loại build outputs, workspace cục bộ, môi trường/IDE và gói Git bundle sinh sau commit. Không loại các ZIP submission hoặc file expected output khỏi Git.

Phiên làm việc tạo gói này đã đọc được repository công khai nhưng không có đăng nhập GitHub để push. Các lệnh trên thực hiện bước xuất bản từ máy bạn có quyền ghi; không có tuyên bố rằng remote đã được cập nhật trước đó.
