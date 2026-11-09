# Tương thích CLI

| Lệnh V2 | Lệnh hiện tại | Thay đổi có chủ đích |
|---|---|---|
| grade ZIP -t DIR -s N | Cùng cú pháp; hoặc grade run --submission ZIP --problem FILE | Docker bắt buộc; input thiếu .out bị từ chối; suite import dùng correctness-only |
| --use-docker | Option tương thích vẫn được nhận | Không điều khiển policy an toàn; false không bật native |
| check-plagiarism ZIP ZIP --threshold N -o FILE | Alias của similarity, nhận cùng tham số | Xuất JSON hoặc HTML escaped; không debug-print source; score token có provenance và spans |
| java -jar autograder-1.0.0-cli.jar | java -jar target/autograder-x-cli.jar | Entry point chuyển sang package autograderx.cli; không khởi động Spring/Swing |

Không bảo đảm tương thích nhị phân API Java V2. Logic cũ và các lớp của nó nằm ở legacy để review. Không có merge/push GitHub nào được thực hiện; repo trong gói được khởi tạo cục bộ từ ZIP cung cấp.
