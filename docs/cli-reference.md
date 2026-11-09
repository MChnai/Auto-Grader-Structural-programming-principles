# Tham chiếu CLI phiên bản 0 3 0

| Nhánh | Cú pháp chính | Trạng thái |
|---|---|---|
| doctor | doctor --format json | Kiểm tra môi trường thực, exit 3 nếu thiếu |
| config | config | Capability và image pin requirement |
| problem | validate FILE; list DIR | JSON/YAML version 1 |
| dataset | validate MANIFEST; import MANIFEST --output DIR; split MANIFEST --seed N | Metadata/hash và split problem-lineage |
| grade | run --submission ZIP --problem FILE --output DIR | Docker bắt buộc; approved suite |
| grade | ZIP -t DIR -s N --use-docker | Tương thích cú pháp V2; correctness-only |
| grade | explain --run DIR; compare LEFT RIGHT | Verify trước đọc điểm/drift |
| grade | replay --run DIR --submission ZIP --problem FILE --output DIR | Cùng archive/problem hash và image ID gốc |
| grade | batch ZIP ZIP --problem FILE --output DIR --workers 1..4 --resume | Resume verdict có evidence; infra tạo attempt mới |
| analyze | --submission ZIP --problem FILE | Clang experimental; runtime BLOCKED |
| test | generate --problem FILE --seed N --count N --output FILE | COUNT_DISTINCT integer arrays, research-only |
| test | select --candidates FILE --strategy cost-aware --budget B | Diagnostic, không phải kill matrix đo thực |
| test | shrink | Secure CLI replay UNSUPPORTED; array library có unit test |
| mutation | generate; matrix | UNSUPPORTED, exit 4 |
| similarity | ZIP ZIP --threshold 40 --output FILE | Token baseline; alias check-plagiarism |
| feedback | generate --run DIR --provider rules --language vi/en | Rules offline; provider ai trả exit 4 |
| feedback | verify CLAIMS_JSON --run DIR | Whitelist message/evidence/verdict |
| reliability | run --submission ZIP --problem FILE --repeats 3 --output DIR | Dừng khi infra, không tính repeat giả |
| research | run | Empirical RQ benchmark UNSUPPORTED |
| research | reproduce --manifest FILE --output DIR | GRADE_REPLAY hashes + real pinned image |
| evidence | inspect --run DIR; verify --run DIR | Integrity, không xác thực chữ ký |
| report | export --run DIR --format json/jsonl/markdown/csv/sarif --output FILE | Không ghi đè file đã có |

Global options: --image, --format, --quiet, --debug. --help trên từng command, --version trên root. Không in hidden test input/expected khi export. Config validate, sanitizer profiles và generic schema migration chưa được quảng bá là khả năng sẵn sàng.
