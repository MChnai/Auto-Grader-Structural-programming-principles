# Snapshot yêu cầu

#### TASK AX-P06-01 — Mutation operators

- [ ] **Triển khai bắt buộc:** Arithmetic, relational, logical, constant, boundary, statement; sinh mutant từ source đúng; capture mutant provenance, compile status; Mull nếu môi trường hỗ trợ.
- [ ] **Kiểm thử/đo:** Kiểm tra operator fixtures, 0 mutants, non-compiling mutant, duplicate mutant và equivalence suspicion.
- [ ] **Bằng chứng phải xuất:** `artifacts/AX-P06-01/` chứa mutants/manifest.json; mutation-generator-tests.xml.
- [ ] **Điều kiện PASS:** Mutant được phân loại COMPILED/INVALID/POSSIBLY_EQUIVALENT; không tính invalid vào denominator.
- [ ] **Báo cáo Word:** ghi kết quả *actual* và bảng expected/observed/test-ID, ảnh/log nếu có; nếu chưa chạy ghi `NOT_RUN` hoặc `BLOCKED`.


Source SHA256: 81107ba5820f3a6393ee6c360df8298653b526a805f8cad838235570f8f8cd0c
Implementation commit: 5f329d715680a0820e3fd9c038d71f337df697e3
