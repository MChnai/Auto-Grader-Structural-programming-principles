# Giới hạn tính hợp lệ

Construct: unit pass count không đo fault recall, mutation score, expert usefulness hay fairness. Token Jaccard không phải xác suất đạo văn; image digest không phải bằng chứng sandbox đã chạy. CPU/peak RSS null không được vẽ thành 0. RQ1–RQ8 hiện có N đo thực bằng 0.

Internal: fixtures do cùng người phát triển tạo có selection bias; hai oracle Java có thể chia sẻ lỗi định nghĩa. Bắt buộc giữ original vs normalized output policy và phân tách lỗi hạ tầng. Cần blinded labels và reference code độc lập trước nghiên cứu.

External: mới xác minh lõi trên Linux x86_64/Java 21; Windows, WSL2, rootless/cgroup và macro/template Clang chưa được thử. COUNT_DISTINCT integer array không đại diện graph/string/pointer-heavy assignments. Legacy test_data không tự trở thành corpus có quyền phát hành.

Conclusion: không có cỡ mẫu độc lập, CI hay effect size thực để bác bỏ H0. Không dùng 1000 generated cases làm 1000 chương trình độc lập. Bảng planned N trong protocol không được trình bày như observed N. Các task BLOCKED/UNSUPPORTED được công bố thay vì điền số mô phỏng.

Negative findings: mô tả nguồn cũ trong spec/báo cáo không khớp ZIP mới; Maven ban đầu không có, JRE hệ thống thiếu ct.sym dù có compiler module; Docker CLI/daemon/socket không có và cgroup root không writable. Đã giải quyết build Java bằng Maven/JDK đầy đủ và proxy trust store; chưa giải quyết runtime sandbox. Mã Clang chưa build nên mọi kết luận về độ chính xác AST/CFG đều chưa có cơ sở.
