# Exit codes

| Code | Ý nghĩa |
|---|---|
| 0 | Lệnh hoàn tất; grade có thể là AC/WA/CE/TLE, cần đọc JSON verdict |
| 2 | Usage, tham số, đường dẫn hoặc input/config không hợp lệ |
| 3 | Sandbox/dependency không đáp ứng hoặc pipeline không đủ evidence để chấm |
| 4 | Khả năng chưa hỗ trợ hoặc chưa đủ nhóm dữ liệu độc lập |
| 5 | Integrity verification thất bại, verdict bất nhất hoặc lỗi nội bộ chưa phân loại |
| 6 | Tác vụ bị ngắt bằng InterruptedException |

Stdout chứa JSON theo mặc định, diagnostics ở stderr. --format markdown/csv/jsonl/sarif chỉ dùng report export. --quiet và --debug được nhận như global options; bản hiện tại không phát log tiến độ mặc định và không in stack trace/source khi debug.

NOT_GRADED không tương đương điểm 0. Build timeout/resource/infrastructure chưa có policy quy lỗi cho sinh viên thì giữ NOT_GRADED. Chính sách này thận trọng và có thể làm tăng số bài cần chạy lại.
