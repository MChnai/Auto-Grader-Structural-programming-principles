# Kiểm kê nguồn đính kèm ngày 08 tháng 11 năm 2026

ZIP hiện hành Auto-Grader-Structural-programming-principles-main.zip có SHA-256 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c, 158 entries, 39 production Java files và 14 tệp *Test.java. Không có target trong ZIP. Gitignore đã sạch marker xung đột. Các số 236/112/4 và SHA b1be0... thuộc snapshot khác, không dùng làm provenance bản này.

Commit snapshot local e7966acc85030d715eaa88e548b874c6645e52b5, tag baseline/supplied-20261108. Không có commit GitHub gốc để xác minh. V2 package và 16 test tin cậy đã chạy: OutputCheckerTest 7, ArchiveRegressionTest 5, SimilarityRegressionTest 4. CppCodeAnalyzerTest là lớp rỗng, không sinh testcase Surefire. Full suite V2 chưa chạy vì có test compile/execute C++ trên host. JAR V2 help đạt. Parent POM làm compiler baseline dùng release 17 trong log dù source/target khai báo 21; POM mới đặt release 21 rõ ràng.

| ID | Source | Dòng | Quan sát |
|---|---|---:|---|
| SG-01 | legacy/src/main/java/vn/edu/dlu/autograder/service/SubmissionGrader.java | 230 | Native bypass in legacy grading |
| SG-02 | legacy/src/main/java/vn/edu/dlu/autograder/executor/CompilerEngine.java | 66 | Host compilation in legacy |
| SG-03 | legacy/src/main/java/vn/edu/dlu/autograder/service/SubmissionGrader.java | 128 | Uncalibrated subtraction |
| SG-04 | legacy/src/main/java/vn/edu/dlu/autograder/service/SubmissionGrader.java | 141 | Hard-coded scoring weights |
| SG-05 | legacy/src/main/java/vn/edu/dlu/autograder/executor/NativeProcessExecutor.java | 29 | Wait before draining output |
| SG-06 | legacy/src/main/java/vn/edu/dlu/autograder/service/PlagiarismCheckerService.java | 78 | Raw source debug output |

Các finding là inspection tĩnh; không suy từ chúng rằng mọi bài V2 bị chấm sai. Build hiện hành chỉ lấy src; V2/test/script audit giữ trong legacy.
