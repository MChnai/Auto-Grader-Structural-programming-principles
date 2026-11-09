# Kiểm tra gói bàn giao

JAR mới không chứa lớp Spring, controller/UI V2 hoặc chữ ký META-INF giữ lại từ dependency. SBOM CycloneDX 1.5 liệt kê 9 dependency runtime từ shaded metadata và POM trực tiếp; hashes trỏ tới JAR dependency gốc khi có trong cache. Notices giữ tại docs/third-party. Chưa audit CVE, dependency graph, license compatibility hay ký release; trạng thái P12-02 là PARTIAL.

Kiểm tra heuristic đối với source/tài liệu không tìm thấy key có dạng sk-, ghp_ hoặc AWS access key. Đây không phải bằng chứng không còn mọi loại secret. Cấu hình proxy/JDK cục bộ và cache dependency không được đóng gói. Tài nguyên V2 giữ ở legacy theo phạm vi người dùng cung cấp, không khẳng định quyền phát hành công khai.

Bản bàn giao có source, executable JAR, fixtures, evidence và báo cáo; chưa phải research release v1.2 có độc lập clean-machine sign-off.
