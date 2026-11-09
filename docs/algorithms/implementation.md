# Các thuật toán đã cài đặt

COUNT_DISTINCT dual oracle dùng HashSet và sort-count trên cùng input constraints. HashSet có chi phí trung bình O(n); sort-count O(n log n), thêm O(n) bộ nhớ cho bản sao. Agreement phát hiện bất đồng giữa hai cách cài đặt, không chứng minh cả hai tuyệt đối đúng.

Generator dùng SplittableRandom với seed và version 1, gồm min/max boundary và random/duplicate integer arrays. Tổng output bị giới hạn 64 MB; random length thông thường giới hạn minN+64, có một ca maxN. Vì phân bố này ưu tiên ví dụ nhỏ và biên, không tự diễn giải nó là phân bố bài làm thực tế.

Metamorphic: hoán vị phần tử bảo toàn cardinality; thêm một phần tử đã có bảo toàn cardinality khi 0<n<maxN. Shrinker xóa các đoạn của array, kiểm tra constraints và giữ SAME_FAILURE qua replay lặp; có attempt budget. Mẫu tối giản trong unit test chỉ là counterexample cho predicate Java tin cậy, chưa phải chương trình sinh viên đã chạy.

Winnowing token sử dụng k=5,w=4, SHA-256 của k-gram và rightmost minimum trong cửa sổ. So sánh Jaccard trên fingerprints, lưu file/start/end/line/column; không nối k-gram qua ranh giới file. Lexer bỏ comment/preprocessor, chuẩn hóa identifiers và literals, hỗ trợ một số raw strings. Không phải frontend C++ đầy đủ; source quá ngắn trả UNSUPPORTED với score null. Các biến đổi hợp lệ và solution độc lập có thể cùng fingerprints.

Selectors: fixed, seeded random, boundary-first, greedy uncovered kills và cost-aware marginal gain/cost. Chỉ dùng kill sets đã được người gọi cung cấp; CLI diagnostic không tự xác nhận đó là kill matrix đo thực. AdaptiveSelector cập nhật Beta(1,1) theo family sau mỗi quan sát được dispatch, bỏ qua reward khi infra; dùng mean cộng uncertainty proxy chia cost. Chưa có chứng cứ tốt hơn random, không gọi đây là thuật toán đã được đánh giá khoa học.

Rubric EXCLUDE bỏ tiêu chí thiếu bằng chứng khỏi mẫu số, công bố PARTIAL_EXCLUDED_UNSUPPORTED; BLOCK giữ total null. Weight là cấu hình và tổng bằng 1; rounding HALF_UP; không dùng hằng 60/15/15/10 hay trừ 150ms. Khi chỉ correctness được hỗ trợ, cấu hình mẫu chỉ đặt weight correctness=1.
