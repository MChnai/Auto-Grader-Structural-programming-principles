# Snapshot yêu cầu

#### TASK AX-P01-02 — Domain và interfaces

- [ ] **Triển khai bắt buộc:** Tạo Submission, TestSuite, ProblemSpecification, ExecutionEvidence, AssessmentReport; cổng BuildService, SandboxRunner, TestGenerator, SimilarityAnalyzer, FeedbackProvider, GradingPolicy, EvidenceRepository; không import thư viện Docker vào domain.
- [ ] **Kiểm thử/đo:** ArchUnit hoặc dependency tests kiểm tra hướng phụ thuộc; serialization round-trip; validation cho required fields.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P01-02/` chứa docs/domain-contracts.md; domain-contract-tests.xml.
- [ ] **Điều kiện PASS:** Domain không phụ thuộc framework/CLI; models bất biến hoặc validated.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
