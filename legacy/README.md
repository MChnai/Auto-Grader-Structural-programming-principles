# Mã nguồn V2 dùng đối chiếu

Thư mục này bảo toàn 39 lớp production, các test và tài nguyên từ ZIP được cung cấp. Không nằm trong Maven source roots của AutoGrader-X. POM được đổi tên thành `pom.xml.reference` để tránh chạy nhầm quy trình cũ.

Luồng V2 có compile/run native trên host, các test native và script audit cũ cũng sử dụng luồng đó. Không chạy các bước này với mã bài nộp không tin cậy. Kết quả baseline được lưu riêng: 16 test tin cậy về output, archive và Winnowing đã chạy; toàn bộ suite V2 chưa chạy.
