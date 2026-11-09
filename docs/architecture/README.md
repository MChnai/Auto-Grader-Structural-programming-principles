# Kiến trúc bản triển khai

`domain` chứa records, validation và ports; không import Picocli, Jackson, Docker hay application. `application` chứa AssessmentService, RubricEngine, comparator, shrinker và selectors. `adapters` triển khai serialization, archive, persistence, Docker, generator, similarity, feedback và composition facade. `cli` chỉ nhận tham số, gọi facade/service và xuất kết quả.

```mermaid
flowchart TD
  CLI[Picocli] --> F[LocalAssessmentFacade]
  F --> P[ProblemLoader và SafeArchive]
  F --> A[AssessmentService]
  A --> B[BuildService]
  A --> R[SandboxRunner]
  A --> S[GradingPolicy và FeedbackProvider]
  B --> D[DockerSandbox]
  R --> D
  F --> E[FileEvidenceRepository]
  E --> X[Explain Verify Export]
```

AssessmentService không biết Docker command line hay Jackson. DataContracts triển khai EvidenceCodec. DockerSandbox sống riêng cho từng bài, build volume có tên ngẫu nhiên; run mount volume read-only. Chỉ ProcessIo được phép tạo process trong mã hoạt động; adapter chỉ gọi Docker CLI. ProcessIoTest dùng Java fixture tin cậy để kiểm tra I/O.

Luồng compile hiện được định nghĩa ở DockerSandbox.build, chạy g++/gcc bên trong image. Clang analysis chạy `/usr/local/bin/autograder-clang` trong cùng chính sách. Hai khả năng này chưa vượt gate integration do thiếu Docker runtime trong phiên làm việc.

Patterns sử dụng: Adapter cho Docker/data/CLI, Strategy cho GradingPolicy/TestGenerator/FeedbackProvider, Dependency Injection qua constructor của AssessmentService, Facade cho LocalAssessmentFacade. Không gán tên pattern cho lớp rỗng. Core và CLI mới được build; các adapter UI/REST cũ nằm ở legacy.
