# Kiểm chứng bản 2.0.0

Ngày đóng gói: 09/11/2026. Chi tiết máy đọc được ở evidence/v2/verification.json.

## Đã chạy trên source V2

| Hạng mục | Kết quả |
|---|---|
| Maven build và đóng gói | PASS, tạo JAR 2.0.0 |
| JUnit lõi | 75 test, 0 failure, 0 error, 0 skipped |
| Class target | Java 21, class major version 65 |
| Kiểm tra dữ liệu thống nhất | 40 problem, 600 testcase, 123 ZIP/source, suite hash và file in/out khớp |
| Validate Java JSON | 40/40 PASS, approval APPROVED |
| Validate Java YAML | 40/40 PASS, approval APPROVED |
| Runner khi không có Docker | Ghi đúng 3 PARTIAL là BLOCKED, không tạo điểm 0 giả |
| Verify evidence lịch sử sau di chuyển | 122/124 PASS; 2 run standalone có hash report không khớp từ trước |
| Docker E2E của toàn bộ 123 mẫu trên V2 | Chưa chạy ở môi trường đóng gói này |

Môi trường có Java 21.0.13 và module compiler nhưng thiếu ct.sym của bộ JDK đầy đủ. Build kiểm chứng dùng Maven 3.9.9 với source/target 21 thay cho --release 21; POM vẫn giữ release 21 để build bình thường trên JDK đầy đủ của máy người dùng và CI. Không hạ Java target để vượt kiểm tra.

Lệnh kiểm chứng tại môi trường đóng gói:

```text
mvn -B -ntp -Dmaven.compiler.release= -Dmaven.compiler.source=21 -Dmaven.compiler.target=21 clean verify
python scripts/course.py check
python scripts/course.py validate --problem-format both
```

Để chạy trên máy Windows/JDK 21 đầy đủ:

```powershell
mvn -B -ntp clean verify
python scripts/course.py check
python scripts/course.py validate --problem-format both
python scripts/course.py grade --variants all
```

## Hai evidence cũ không hợp lệ

Các run sau đã có `report.json: HASH_MISMATCH_OR_MISSING` ngay trong ZIP source được cung cấp:

- evidence/imported/standalone-runs/demo-20261108-231316-604
- evidence/imported/standalone-runs/student-001-20261108-232035-463

Đã đối chiếu cả bốn file mỗi run với đầu vào và xác nhận byte giữ nguyên. Không tính lại manifest để làm kết quả cũ trông hợp lệ. Giữ dữ liệu gốc để đối chiếu, không dùng hai run này làm bằng chứng chấm đã xác minh. Chi tiết từng run ở evidence/v2/imported-evidence-verification.json.

## Kết quả lịch sử đầy đủ nhất trong source đầu vào

Batch LTCT `20261109-131542-694245` có 40 hàng validate PASS, 117 bài nộp PASS và 3 bài BLOCKED thuộc T09_CIRCULAR_SUM. Trong 117 bài đã chấm: 39 bài điểm 10 và 78 bài điểm 0. Những số liệu này là lịch sử của bản trước, không được gán nhãn Docker V2 đã chạy đủ 123 mẫu.

Người dùng đã xác nhận bộ điểm trung gian hoạt động; ZIP điểm trung gian đính kèm chứa source/expected và kiểm tra native, không chứa report Docker mới. V2 giữ điểm kỳ vọng 2, 4, 8 trong manifest và sẽ kiểm tra report thật khi chạy trên máy người dùng.

Các log/test XML mới nằm trong evidence/v2. Các file raw lịch sử nằm trong evidence/imported được đặt Git attributes để giữ nguyên byte qua clone/checkout. Dataset .in/.out cũng giữ nguyên byte để không đổi khoảng trắng có ý nghĩa.
