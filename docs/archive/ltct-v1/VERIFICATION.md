# Kết quả kiểm tra gói mẫu

Ngày tạo: 09/11/2026. Đối chiếu schema và CLI theo mã nguồn AutoGrader-X 0.3.0 trong AutoGrader-X_Source_CapNhat.zip.

| Hạng mục | Quan sát |
|---|---|
| JSON và YAML | 40 cặp parse thành cùng object |
| Hash suite | 40/40 khớp canonical JSON, khóa sắp alphabet, UTF-8, không khoảng trắng trình bày |
| Mẫu AC | 40 chương trình biên dịch bằng GCC, 600/600 output khớp đáp án Python |
| Mẫu WA | 40 chương trình biên dịch bằng GCC, 600/600 output không khớp do in thêm lời nhắc |
| Mẫu CE | 40/40 lỗi biên dịch như dự kiến |
| Tổng biến thể mẫu | 120/120 đạt kỳ vọng kiểm tra cục bộ |
| ZIP và source | Đối chiếu chính xác nội dung 120 ZIP với thư mục mã nguồn |
| Test xuất rời | 600 cặp .in/.out khớp input/expected trong JSON |
| Java problem validate | Chưa chạy: bản ZIP mã nguồn không chứa JAR, môi trường không có Maven/JDK compiler để build |
| Chấm qua Docker | Chưa chạy: môi trường này không có Docker CLI/daemon |
| run_all.py và reapprove.py | Đạt kiểm tra cú pháp Python; reapprove tạo version mới và từ chối ghi đè; luồng gọi JAR cần kiểm tra trên máy người dùng |

GCC chạy trực tiếp chỉ để kiểm tra mã tham chiếu do tạo mới trong gói này, không phải cơ chế chấm bài sinh viên. Runner bàn giao chỉ gọi JAR, không chạy bài nộp trên host. Số liệu native không được gọi là kết quả chấm Docker hay kết quả JUnit của AutoGrader-X.

Đáp án expected được tính bằng Python độc lập với mã C++ mẫu; độ tương đương đầu ra dùng EXACT/TRAILING/FLOAT theo từng đề. Đây là kiểm tra hữu hạn trên 15 test/bài, không phải chứng minh thuật toán đúng với mọi input hoặc nghiệm thu nghiên cứu.

`approvedBy` là nhãn duyệt mẫu sau kiểm tra cục bộ, không xác nhận giảng viên đã duyệt. Cần giảng viên rà lại đề/test, hiệu chỉnh giới hạn thời gian trên máy chấm và chạy validate/grade thực tế trước khi dùng cho thi.

## Cách kiểm tra sau giải nén

```powershell
python "$Pack/tools/check_pack.py"
python "$Pack/tools/run_all.py" --jar $Jar --mode validate
python "$Pack/tools/run_all.py" --jar $Jar --variants AC --only T01_TIME
python "$Pack/tools/run_all.py" --jar $Jar --variants AC,WA,CE
```

Chi tiết quan sát native theo từng bài nằm trong VERIFICATION.json. SHA256SUMS.txt dùng phát hiện byte gói bị đổi, không phải chữ ký số và không thay thế suiteHash của hệ thống.
