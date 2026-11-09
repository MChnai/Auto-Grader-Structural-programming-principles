# Snapshot yêu cầu

#### TASK AX-P03-05 — Dataset registry và split

- [ ] **Triển khai bắt buộc:** DatasetImporter, Validator, Manifest, Deduplicator; license/provenance, train/validation/test problem-disjoint nếu nghiên cứu tổng quát hóa, tránh leak theo cùng problem/solution lineage.
- [ ] **Kiểm thử/đo:** Dữ liệu trùng, nhãn thiếu, license unknown; split chạy lại cùng seed có hash như nhau.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P03-05/` chứa datasets/*/manifest.json; dataset-quality.json; split-report.json.
- [ ] **Điều kiện PASS:** Mỗi dữ liệu có nguồn, license, checksum; split leakage check đạt.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
