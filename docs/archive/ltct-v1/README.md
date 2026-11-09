# AutoGrader-X — Bộ mẫu Nguyên lý lập trình cấu trúc

40 đề, 600 test, 120 ZIP C++17; 9 chủ đề của giáo trình Trường Đại học Đà Lạt. Gồm JSON và YAML cho từng đề, bài đúng/sai/lỗi biên dịch, mã nguồn xem được và script chạy qua AutoGrader-X.

Bắt đầu tại **HUONG_DAN_NAP_VA_CHAY.md**. Xem **DANH_MUC_BAI.md**, **statements/** và **VERIFICATION.md** trước khi dùng chính thức.

Không đưa ZIP của cả gói này vào --submission. Chỉ dùng các ZIP trong submissions/ID/. JSON và YAML là hai bản của cùng một đề; chọn một định dạng. Không cần cài thư viện Python để chạy run_all.py/reapprove.py.

`tools/build_pack.py` tái tạo dữ liệu vào một thư mục mới bằng `python tools/build_pack.py --output DUONG_DAN_MOI`, cần `PyYAML`. Script này phục vụ tái tạo, không cần chạy để chấm. Bộ test và mã nguồn được tạo mới dựa trên ý tưởng bài tập trong giáo trình, với quy ước chấm bổ sung; không bao gồm bản sao PDF giáo trình.
