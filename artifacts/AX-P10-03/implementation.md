# Kết quả triển khai

Batch grading + resume

Batch workers/resume có code; 2 bài daemon-off và retry được ghi riêng, chưa có mixed verdict/interrupt Docker.

Source liên quan

- src/main/java/vn/edu/dlu/autograderx/adapters/app/LocalBatchFacade.java
- docs/cli-reference.md

Tài nguyên source không tự chứng minh task đã PASS; quyết định trong observed-results.json.
