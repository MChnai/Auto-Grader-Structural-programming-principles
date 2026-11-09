# T07_NORMALIZE_NAME — Chuẩn hóa tên

Nguồn: giáo trình, chủ đề 7, trang in 166; trang PDF 166 (đối chiếu bản đính kèm). Đây là bài được chuyển thể cho chấm tự động, không chép nguyên văn đề.

## Quy ước đầu vào và đầu ra

Một dòng chỉ chứa chữ ASCII A-Z/a-z, dấu cách và Tab, dài 0..1000. Bỏ khoảng trắng thừa, nối các từ bằng một dấu cách; viết hoa chữ đầu, thường phần còn lại. Tên rỗng xuất dòng rỗng. Không xử lý Unicode có dấu.

Một tiến trình xử lý một testcase. Dữ liệu hợp lệ theo miền đã nêu; không yêu cầu xử lý input sai. Không in lời nhắc.

## Ví dụ

Input:
```text

```

Output:
```text

```

## Cách chấm

15 test; thang 10; chỉ chấm tính đúng đắn; chế độ EXACT. Mỗi test có trọng số bằng nhau. Với FLOAT: abs=1e-6, rel=1e-8.

Các trường constraints của schema AutoGrader-X hiện là cấu trúc mảng số nguyên; ở bài này dùng APPROVED_OUTPUT nên miền dữ liệu thực tế được quy định ở tài liệu này. Các yêu cầu viết hàm, tổ chức menu/thư viện, sử dụng struct/con trỏ phải được kiểm tra thủ công. Mẫu AC dùng nhiều translation unit để minh họa thư viện hàm.

## Bài nộp mẫu

- `SV001_AC.zip`: lời giải tham chiếu, kỳ vọng ACCEPTED, 10 điểm.
- `SV002_WA.zip`: in thêm `Ket qua: ` trước kết quả; kỳ vọng WRONG_ANSWER. Đây là lỗi định dạng có chủ ý, không phải lỗi thuật toán.
- `SV003_CE.zip`: thiếu dấu chấm phẩy trong main; kỳ vọng COMPILE_ERROR.

Mẫu là dữ liệu tổng hợp, không phải bài của sinh viên thật. Nội dung SECRET đã nằm trong gói giáo viên này; không phát toàn gói cho sinh viên nếu dùng làm kiểm tra chính thức.
