# Mô hình bảo mật và giới hạn kiểm chứng

Mã bài nộp là đầu vào không tin cậy. Java không gọi g++ hay executable của bài nộp trên host. Khi không có Docker, image không pin, daemon không phản hồi, hoặc cgroup/seccomp/pids không hỗ trợ, build trả INFRA_FAILURE. Điểm tổng là null, verdict NOT_GRADED; CLI exit 3. Nhánh này đã được quan sát qua CLI thực.

Docker adapter yêu cầu image ID sha256 hoặc repository@sha256, không pull tự động khi grade. Cấu hình container gồm UID/GID 10001, network none, cap-drop ALL, no-new-privileges, read-only rootfs, tmpfs 64 MiB, memory/memory-swap, CPU, pids, nofile và fsize limits, init và log-driver none. Build chỉ mount source đọc và named volume output; run chỉ mount output volume đọc. Không mount Docker socket, thư mục home hoặc secret. Inspect config được kiểm tra trước start; OOM chỉ được kết luận khi State.OOMKilled xác nhận. Các cấu hình chưa được inspect trên Docker thực trong phiên này.

ProcessIo đóng stdin kể cả rỗng, đọc stdout/stderr đồng thời với tổng quota byte, kill process tree khi timeout và gọi Docker kill/rm. Các thử nghiệm EOF, 320000 byte output đồng thời, quota 4096 và timeout đã chạy trên Java fixture tin cậy. Chưa có chứng cứ về cleanup container khi JVM bị SIGKILL hoặc host mất điện; shutdown hook không bảo đảm xử lý hai trường hợp này. Cần audit orphan resources trên host riêng.

Archive preflight từ chối symlink, duplicate, path traversal, device names Windows, path collision, encoding không hợp lệ và quotas. Extract sang staging riêng, kiểm tra kích thước thực và CRC rồi chuyển thư mục. Mặc định 16 MB archive, 64 MB giải nén, 4 MB/tệp, 1000 entries, depth 16. Không dùng bộ test hiện có để tuyên bố chống mọi dạng archive exploit.

Evidence dùng new-run directory, lock và atomic move khi filesystem hỗ trợ; không ghi đè run. Manifest và chain phát hiện thay đổi thiếu nhất quán. Người có quyền thay toàn bộ manifest và records vẫn có thể tạo lại hash: đây không phải authentication, chữ ký số hay append-only ở mức thiết bị. Chưa thử crash/power-loss durability; chưa có fsync protocol.

Test SECRET không lưu input/expected/stdout thô trong report, chỉ lưu hashes; feedback không lặp hidden test. Compiler stderr được giới hạn nhưng có thể chứa một phần mã của bài nộp; quyền truy cập evidence vẫn cần được người vận hành quản lý. Legacy chứa tài nguyên người dùng đã cung cấp, không tự cấp quyền phát hành công khai.

Tài liệu tham chiếu chính thức: https://docs.docker.com/engine/containers/run/ và https://docs.docker.com/engine/containers/resource_constraints/ (truy cập 08/11/2026). Rootless cần khả năng áp dụng cgroup tương ứng; CLI từ chối môi trường không đủ policy. Docker isolation không phải chứng nhận cách ly tuyệt đối.
