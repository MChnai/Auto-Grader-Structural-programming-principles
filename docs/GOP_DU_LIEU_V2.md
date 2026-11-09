# Quy tắc gom dữ liệu V2

Ba đầu vào chính được ghi SHA-256 và dung lượng trong release.json:

1. AutoGrader-X_Source_CapNhat(2).zip: source Java mới nhất, build scripts, Docker, fixture lõi, report, legacy và kết quả chạy từ máy người dùng.
2. AutoGrader-X_LTCT_Pack(1).zip: 40 đề, 600 test, 120 ZIP mẫu; trong ZIP có nhiều bản sao lồng nhau do các lần giải nén trước.
3. AutoGrader-X_DiemThanhPhan(1).zip: ba ZIP mẫu đúng một phần cho T01_TIME.

## Một bản dữ liệu đang dùng

Đã đối chiếu byte của problems/submissions/testcases/statements giữa bản ở gốc, bản workspace trong source và các bản trong LTCT ZIP: chúng giống nhau. Chỉ giữ một bản canonical ở các thư mục gốc V2. Không chép các ZIP gói LTCT bao ngoài vào thư mục submission.

T01_TIME.json trong gói điểm thành phần giống hệt T01_TIME.json của bộ LTCT. Ba bài mới dùng cùng suite 15 test; không tạo bản sao testcase và không sửa expected để có điểm trung gian.

Manifest thống nhất có 123 entry và ID riêng: 120 mẫu gốc cùng TIME_PARTIAL_02/04/08. Các file ZIP là đầu vào chấm; submission_sources là bản đã giải nén có byte khớp ZIP.

## Bảo toàn dữ liệu lịch sử

- Các run và logs nhập từ source nằm ở evidence/imported/ltct-results và evidence/imported/standalone-runs. Giữ nguyên report/provenance/manifest để có thể verify hash. Đường dẫn Windows trong file lịch sử vẫn là đường dẫn của lần chạy cũ.
- Image ID/mô tả máy cũ ở evidence/imported/environment; không tự nạp thành cấu hình máy hiện tại.
- Báo cáo Word gốc ở reports/original.
- Bản GitHub V1 trước nâng cấp ở baseline/github-v1-03e1475.zip và còn trong lịch sử Git.
- Review bundle và supplied-source.zip gốc được giữ ở baseline.
- A01.zip, A02.zip, A03.zip là ZIP kịch bản kiểm thử archive có ZIP con; chuyển vào testkits/archive-fixtures. Không coi chúng là ba bài nộp C++ thông thường.
- Tài liệu và công cụ runner cũ ở docs/archive, được giữ để truy vết; runner hiện hành là scripts/course.py.

Không đưa lại target/classes, thư mục IDE, bản sao gói ZIP lồng nhau và cấu hình workspace cục bộ vào source hiện hành. Đây là các phần tái tạo được hoặc trùng lặp; dữ liệu chấm, source, testcase, expected và evidence hữu ích được giữ.

## Version độc lập

Maven/CLI/provenance/SARIF dùng 2.0.0. Các version 1.0.0 của problem/suite/rubric giữ nguyên khi nội dung không đổi. Đổi version dự án không cần thay hash của toàn bộ suite và không được sửa evidence lịch sử.

V2 chủ yếu hợp nhất đóng gói, runner và quy trình sử dụng. Không tuyên bố bổ sung AI, chấm struct/con trỏ tự động hay hoàn thành các nhánh nghiên cứu chưa được triển khai.
