# Tái lập kết quả

Build Java: dùng JDK 21 đầy đủ và Maven 3.x, chạy `mvn -B -ntp clean verify`, rồi `java -jar target/autograder-x-cli.jar --help`. So sánh Surefire với core-tests và log trong artifacts/verification. Tên run và timestamp có thể khác; không yêu cầu byte-identical report cho các trường này.

Kiểm tra nhánh fail-closed: khi chưa có Docker image hợp lệ, grade sample AC vào một thư mục mới. Expected là exit 3, NOT_GRADED, total null. Evidence verify phải PASS. Không gọi đây là chấm AC thành công.

Tái lập sandbox: chạy scripts/prepare_sandbox.py trên Linux containers, lấy image ID thực, export AUTOGRADER_SANDBOX_IMAGE, chạy doctor và profile docker-integration. File `samples/manifest.json` chứa expected fixture verdict; chỉ đổi observed status khi có raw run và inspect thật. Timing gồm Docker startup/attach; không đòi mọi wallMs bằng nhau.

Research reproduce yêu cầu manifest GRADE_REPLAY với paths tương đối trong manifest directory, SHA archive/problem/protocol và image pin thật; output phải mới. Thiếu image/dataset phải dừng, không tự tải dataset riêng tư hay thay reference. Chưa có manifest RQ thực đã chạy để phân phối. Giao thức RQ1–RQ8 nằm trong experiments/protocol-v1.md và experiment.yaml từng RQ.
