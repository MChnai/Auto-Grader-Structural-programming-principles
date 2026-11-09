# Hợp đồng domain và dữ liệu

ProblemSpecification version 1 chứa ngôn ngữ/standard, giới hạn, constraints integer-array, suite, oracle, comparator và rubric. TestSuite.Test là immutable record với id/input/expected/origin/visibility. Submission dùng ID ẩn danh và SHA-256. BuildEvidence và ExecutionEvidence tách execution status khỏi assessment verdict.

Loader JSON từ chối unknown fields và duplicate keys. YAML dùng SafeConstructor, không alias, giới hạn nesting/code points. Java kiểm tra các ràng buộc chéo mà JSON Schema thuần không thể hiện thuận tiện: min/max, tổng weight bằng 1, duplicate test IDs, agreement của oracle và hash approval. `schemas/problem-v1.schema.json` mô tả cấu trúc; không tuyên bố đã triển khai generic schema cho graph/tree/string.

EvidenceCodec là port cho canonical hash/approval. JSON canonicalization sắp xếp keys và tên properties; hash suite tính trên danh sách testcase, gồm origin/visibility. Problem hash gồm rubric và limits. Thay compiler/toolchain cần image ID khác; CPU/RSS chưa đo được phải null. Missing/unsupported không được chuyển thành giá trị 0.

Grade mode dùng suite được duyệt; generator xuất research-only. Reviewer và approvalHash là tuyên bố của cấu hình do người quản lý tin cậy cung cấp, không phải chữ ký số hay chứng nhận của bên thứ ba.
