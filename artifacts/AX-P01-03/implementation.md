# Kết quả triển khai

Service orchestration

AssessmentService chỉ dùng builder/runner injected; 4 testcase đều được dispatch; native call vắng trong active source.

Source liên quan

- src/main/java/vn/edu/dlu/autograderx/cli/AutoGraderCommand.java
- src/main/java/vn/edu/dlu/autograderx/application/AssessmentService.java

Tài nguyên source không tự chứng minh task đã PASS; quyết định trong observed-results.json.
