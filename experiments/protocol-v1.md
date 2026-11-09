# Giao thức nghiên cứu AutoGrader X phiên bản 1

Ngày đóng băng dự kiến 08/11/2026. Chưa thu thập dữ liệu thực nghiệm RQ1–RQ8. Kiểm thử phần mềm và fixture do tác giả tạo không được dùng như dữ liệu độc lập để chứng minh ưu thế nghiên cứu. Mọi thay đổi metric chính hoặc tập test sau khi xem kết quả phải có amendment và hash phiên bản mới.

Đơn vị độc lập là problem hoặc solution lineage. Không bootstrap trên hàng nghìn testcase từ cùng một chương trình để giả tăng cỡ mẫu. Các con số dưới đây là kế hoạch thu mẫu, không phải N đã quan sát. Chỉ chốt power analysis sau pilot tách khỏi test; không dùng pilot để chọn seed hoặc threshold tốt nhất trên test.

| RQ | Metric chính và đối chứng | Mẫu dự kiến và quyết định |
|---|---|---|
| RQ1 | Fault recall tại ngân sách B; fixed và seeded random | Ít nhất 30 problem độc lập, tối thiểu 20 bài/problem nếu có quyền; 10 seed; phân tích paired delta trên problem, CI95 bootstrap 10000 lần. Chỉ kết luận cải thiện khi CI của delta > 0 ở B đăng ký trước. |
| RQ2 | Mutation score hợp lệ; ablation A0–A5 | Cùng problem, ngân sách, mutants đã đóng băng và seed với RQ1; loại INVALID, báo riêng nghi tương đương và thiếu quan sát; paired deltas, Holm cho nhiều so sánh. Mutation score không phải fault recall. |
| RQ3 | F1 và FPR AST/CFG so với Regex V2 | Ít nhất 30 project/problem độc lập, macro/template/overload/multifile; gán nhãn bởi người độc lập, hai người review một tập con; không bỏ parser failures. Bootstrap theo project, công bố confusion matrix và support rate. |
| RQ4 | Recall tại FPR mục tiêu 1 phần trăm trên validation | Ít nhất 1000 negative pairs cùng problem nhưng lineage độc lập và 300 positive pairs có nguồn biến đổi; số này cần tính lại theo độ rộng CI mong muốn. Tách train/validation/test theo connected components problem và lineage. Winnowing V2, JPlag và hybrid; threshold đóng băng trước test. |
| RQ5 | Unsupported factual claim rate và usefulness expert | Tối thiểu 100 failure cases trên nhiều problem, F0 status, F1 rules, F2 AI chưa verify, F3 verified; hai reviewer độc lập trên tối thiểu 30 phần trăm mẫu. Blind thứ tự phương pháp; công bố bất đồng và CI theo case/problem. Không tạo điểm usefulness giả bằng unit test. |
| RQ6 | Security policy pass rate và correctness repeat fraction | Máy thử nghiệm riêng; 30 lần lặp cho mỗi cấu hình và fixture. Network, read-only fs, RAM, pids, cap-drop, cleanup và daemon off; không chạy mã đối kháng trên host. Mỗi failure được giữ lại. Timing startup/wall/CPU/RSS chỉ so trên cùng máy, release image và warmup đã chốt. |
| RQ7 | MAE so với reference được giảng viên phân xử; false penalties | Ít nhất 200 bài có quyền sử dụng, nhiều problem và mức năng lực; tối thiểu hai người chấm một tập con. Grade blind, rubric version cố định; bootstrap theo problem, thêm subgroup MAE, disagreement và flip rate. Correlation đơn lẻ không chứng minh công bằng. |
| RQ8 | Throughput và p95/p99 batch latency | N dự kiến 200 bài độc lập hoặc số lượng được cấp quyền; workers 1/2/4; 10 lượt sau warmup, cùng CPU/RAM/image. Báo số lỗi hạ tầng, timeout, CPU quota, peak RSS và tail CI. Không diễn giải benchmark fake runner là scalability C++. |

B0 fixed; B1 seeded random; B2 boundary-first; B3 greedy coverage; B4 cost-aware; B5 mutation-guided; B6 adaptive online. A0 full; A1 bỏ mutation; A2 bỏ metamorphic; A3 bỏ cost; A4 bỏ structural diversity; A5 bỏ online update. Các cấu hình có thành phần chưa triển khai giữ UNSUPPORTED; không được thay bằng cùng một thuật toán rồi báo như nhiều baseline.

Time-to-first-failure có right censoring khi không phát hiện lỗi trong ngân sách; không lấy trung bình các lượt tìm được lỗi để bỏ các lượt còn lại. Báo N_total, N_supported, N_excluded và lý do, không gộp lỗi hạ tầng thành bài làm sai. FPR dùng tổng negative pairs độc lập làm mẫu số. CI95 và effect size đi cùng giá trị trung tâm; kết quả âm tính và không đủ lực thống kê được giữ nguyên.

Raw record bắt buộc gồm experimentId, protocolHash, datasetHash, problemId, lineageId, split, configuration, seed, runId, sourceHash, imageDigest, metric, value, unit, status, missingReason. Mỗi đường dẫn evidence phải verify trước analysis. Dữ liệu sinh viên chỉ được sử dụng khi có quyền; distribution mặc định LOCAL_ONLY.
