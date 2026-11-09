# Kết quả triển khai

Tái lập và cleanup

Có image/input/source hashes, per-submission volume và cleanup code; chưa chứng minh orphan cleanup bằng Docker thực.

Source liên quan

- src/main/java/vn/edu/dlu/autograderx/adapters/sandbox/DockerSandbox.java
- src/main/java/vn/edu/dlu/autograderx/adapters/archive/SafeArchive.java

Tài nguyên source không tự chứng minh task đã PASS; quyết định trong observed-results.json.
