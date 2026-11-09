# Những trường hợp giới hạn đã ghi nhận

1. Đầu vào hiện hành có 158 ZIP entries, 39 production Java files và 14 *Test.java; tài liệu cũ mô tả 236 entries và 4 test files của archive khác. Đã thay provenance, không tái sử dụng SHA cũ.
2. Hệ thống có java -version 21 nhưng bản runtime thiếu ct.sym/javac executable; Maven compiler báo release not supported. Đã dùng JDK 21 đầy đủ để compile. Đây là lỗi môi trường, không phải lỗi chương trình sinh viên.
3. DockerIntegrationTest có Maven exit 0 nhưng JUnit báo skipped 1 do thiếu AUTOGRADER_SANDBOX_IMAGE. Quyết định nghiệm thu giữ BLOCKED, không tính như E2E PASS.
4. CLI grade run khi daemon không có tạo run manifest verify PASS nhưng assessment NOT_GRADED và total null. Integrity PASS không phải correctness PASS.
5. Array shrink, adaptive selection và token similarity có unit proof hữu hạn. Chưa có dữ liệu kiểm định chúng tốt hơn baseline. Không ghi biểu đồ benchmark giả.
