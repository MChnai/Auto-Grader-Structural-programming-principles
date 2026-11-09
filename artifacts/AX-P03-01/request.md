# Snapshot yêu cầu

#### TASK AX-P03-01 — ProblemSpecification schema

- [ ] **Triển khai bắt buộc:** Định nghĩa YAML/JSON schema: problem, language/standard, input constraints, tests, generators, metamorphic, oracle, limits, rubric. Version và migration.
- [ ] **Kiểm thử/đo:** Fixture COUNT_DISTINCT valid/invalid: unknown field, constraint không hợp lệ, unsupported language, invalid test path.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-01/` chứa schemas/problem-v1.schema.json; problems/COUNT_DISTINCT.yaml; validation-tests.xml.
- [ ] **Điều kiện PASS:** Config sai bị chặn trước build; thông báo định vị field.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
