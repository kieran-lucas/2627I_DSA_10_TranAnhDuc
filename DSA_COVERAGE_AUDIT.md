# DSA - Kiểm toán độ phủ bài tập Week 01-13

## I. Executive Summary

Kiểm toán sau triển khai trên cây làm việc local ngày 04/12/2026, dựa trên nhánh main tại 25a0526. Phạm vi gồm 11 DOCX trong Assignments/Đề bài, lịch và yêu cầu Canvas được cung cấp, cùng toàn bộ bài làm Week 01-13. Đường dẫn dùng cách viết Assignments của Git.

- **281 bài duy nhất** trong ngân hàng hợp lệ. Có thêm 41 mục ngoài phạm vi được ghi ở phần IV, tổng cộng 322 dòng kiểm kê.
- **Theory-only 174**, **Code-only 91**, **Hybrid 15**, **Unclassified 1**.
- **182 COMPLETE**, **0 PARTIAL**, **98 NOT_STARTED**, **1 UNVERIFIED**.
- **Theory Coverage 62.43%** (118/189 thành phần) và **Code Coverage 70.75%** (75/106 thành phần).
- **Độ phủ nghiêm ngặt 64.77%**. **Độ phủ đã thực hiện 64.77%**.
- **Bài chính 74/74 COMPLETE**. Cây làm việc hiện có thêm 61 bài COMPLETE so với kiểm toán ban đầu.
- **5/5 tuần có tiêu chí Canvas đủ rõ đạt yêu cầu ở local**. Week 03, 04, 09 và 11 đạt ngưỡng số bài. Week 12 có Floyd lưu vết đường đi. Commit nền đã được đối chiếu với GitHub. Kết quả trong báo cáo được xác minh trên cây làm việc đã kiểm thử. Chưa có biên nhận Canvas hoặc kết quả Accepted.

## II. Mapping đề bài

Cột tổng dùng mẫu số ngân hàng hợp lệ. Mã S01-S11 chỉ file đề và dùng để truy vết bảng chi tiết. Ký hiệu ¶ là vị trí đoạn văn theo thứ tự XML trong thân DOCX từ 1, tính cả đoạn rỗng và đoạn trong ô bảng.

| Tuần | Chủ đề | File đề bài local | Phạm vi câu/bài | Tổng số bài | Bài dùng chung/trùng | Độ tin cậy mapping |
| --- | --- | --- | --- | --- | --- | --- |
| Week 01 | Khởi động và Union-Find | S01 [1.1. Union-Find.docx](<Assignments/Đề bài/1.1. Union-Find.docx>) | Bài tập. Union-Find. Năm câu Quick-Find và link-by-size, đoạn 014-045 | 5 | Các demo trước đoạn 014 | Cao |
| Week 02 | Phân tích thuật toán | S03 [1.4. Analysis of Algorithms.docx](<Assignments/Đề bài/1.4. Analysis of Algorithms.docx>) | Bài tập. Phân tích thuật toán. Sáu câu mở đầu, mục 1.4 và thí nghiệm ThreeSum/đếm mẫu | 35 | Các tham chiếu stack ở đoạn 177-180 chuyển sang W03 | Cao |
| Week 03 | Stacks and Queues | S02 [1.3. Stacks and Queues.docx](<Assignments/Đề bài/1.3. Stacks and Queues.docx>), S03 [1.4. Analysis of Algorithms.docx](<Assignments/Đề bài/1.4. Analysis of Algorithms.docx>) | Bài tập. StackNQueue. LinkedList, self-printing queue, thử mẫu, nhóm Bài 2-5, 1.3 và tham chiếu stack 1.4 | 31 | Cụm 1.4.27-1.4.37 từ S03 có các số thiếu hoặc sai trong S02 | Cao cho nhóm nộp, trung bình cho một tham chiếu |
| Week 04 | Elementary Sorts | S04 [2.1. Elementary Sorts.docx](<Assignments/Đề bài/2.1. Elementary Sorts.docx>), S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>) | Bài tập. ElementarySorts. Thử tự cài Selection, Bài 1-8, 2.1.1-2.1.8 và Mystery Sort | 18 | S05 lặp nguyên 2.1.1-2.1.8. Mystery Sort dùng minh chứng ở W05 | Cao |
| Week 05 | Mergesort | S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>) | Bài tập. Mergesort. Bài 1-2, project CUTOFF, các câu 2.2 và bốn câu so sánh/vết sort tổng hợp | 12 | Shared W05-W06. Một lần tính, có Q05 lưu ở W06 | Cao theo chủ đề, trung bình ở bài tổng hợp |
| Week 06 | Quicksort | S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>) | Bài tập. Quicksort. Bài 3, 5-7, nhóm 2.3 và câu so sánh có 3-way Quicksort | 15 | Shared W05-W06. Bài 8 chuẩn bị Priority Queue chuyển W07 | Cao theo chủ đề, trung bình ở bài tổng hợp |
| Week 07 | Priority Queue, Heapsort | S06 [2.4. Hàng đợi ưu tiên.docx](<Assignments/Đề bài/2.4. Hàng đợi ưu tiên.docx>), S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>) | Bài tập. PriorityQueue. Bốn câu heap, Bài 1-6, nhóm 2.4 và Bài 8 chuẩn bị PQ | 30 | Bài 8 lấy từ S05, lời giải ở W06 | Cao |
| Week 08 | Thi giữa kỳ, ôn tập | S11 [Bài tập ôn tập tổng hợp.docx](<Assignments/Đề bài/Bài tập ôn tập tổng hợp.docx>) | Bài tập. Ôn tập. Q01-Q03, Q05-Q06 trong phạm vi W01-W07. Chỉ tính các ý phù hợp ở Q01 và Q02 | 5 | Q04 và Q07 dùng cây cân bằng. Phụ lục Samsung A-D báo riêng | Cao với file, trung bình khi lọc kiến thức |
| Week 09 | Symbol Table, Binary Search Tree | S07 [3.2. Binary Search Trees and Balanced Search Trees.docx](<Assignments/Đề bài/3.2. Binary Search Trees and Balanced Search Trees.docx>) | Bài tập. BST, Balanced Trees. Câu kiểm tra BST, Bài 1 và 3-5, Goodrich BST, các câu 3.2 | 31 | Shared W09-W10 ở Goodrich chiều cao và inorder, tính tại W10 | Cao |
| Week 10 | Balanced Search Trees | S07 [3.2. Binary Search Trees and Balanced Search Trees.docx](<Assignments/Đề bài/3.2. Binary Search Trees and Balanced Search Trees.docx>) | Bài tập. BST, Balanced Trees. Câu chuyển 2-3, Bài 6 AVL, Goodrich cây cân bằng, các câu 3.3 | 28 | Shared W09-W10 hai bài tổng hợp. Không có handout local bổ sung | Cao với S07, chưa xác minh handout |
| Week 11 | Hash Table | S08 [3.4. Hash Tables - Bảng băm.docx](<Assignments/Đề bài/3.4. Hash Tables - Bảng băm.docx>) | Bài tập. Bảng băm. Câu bộ nhớ, Bài 1-6 và các câu 3.4 | 24 | Bài 2 ôn heap, BST và AVL trong chính tài liệu W11. Bài 6 có ràng buộc khác W07 | Cao |
| Week 12 | Shortest Paths | S10 [4.4. Shortest Paths.docx](<Assignments/Đề bài/4.4. Shortest Paths.docx>) | Bài tập. Shortest paths. Bài 1 Dijkstra, các câu 4.4 và Floyd theo Canvas | 12 | Yêu cầu Floyd được bổ sung trực tiếp từ thông tin Canvas đã cung cấp | Cao |
| Week 13 | Undirected Graphs, DFS, BFS, Directed Graphs, Topological Sort | S09 [4.1. Graphs.docx](<Assignments/Đề bài/4.1. Graphs.docx>) | Bài tập. Đồ thị và Bài tập. Đồ thị (tiếp). Bài 1-2, sáu bài judge làm thêm, dãy 4.1 và dãy 4.2 | 35 | Một file local chứa hai phần. Chưa có bản tệp Canvas thứ hai để xác thực ranh giới | Cao theo chủ đề, trung bình về nguồn của mục tiếp |

## III. Tổng hợp độ phủ theo tuần

Theory HT/Tổng và Code HT/Tổng đếm thành phần, gồm cả phần tương ứng trong HYBRID. Hybrid HT/Tổng và Tổng HT/Tổng đếm bài duy nhất. HT là COMPLETE. N/A áp dụng khi mẫu số bằng 0. Tỷ lệ làm tròn hai chữ số.

| Week | Theory HT/Tổng | Theory % | Code HT/Tổng | Code % | Hybrid HT/Tổng | Tổng HT/Tổng | Coverage % | Attempted Coverage % |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Week 01 | 5/5 | 100.00% | 0/0 | N/A | 0/0 | 5/5 | 100.00% | 100.00% |
| Week 02 | 13/23 | 56.52% | 10/18 | 55.56% | 2/6 | 21/35 | 60.00% | 60.00% |
| Week 03 | 5/8 | 62.50% | 14/22 | 63.64% | 0/0 | 19/31 | 61.29% | 61.29% |
| Week 04 | 6/12 | 50.00% | 8/8 | 100.00% | 2/2 | 12/18 | 66.67% | 66.67% |
| Week 05 | 11/11 | 100.00% | 3/3 | 100.00% | 2/2 | 12/12 | 100.00% | 100.00% |
| Week 06 | 7/13 | 53.85% | 4/4 | 100.00% | 2/2 | 9/15 | 60.00% | 60.00% |
| Week 07 | 13/23 | 56.52% | 6/8 | 75.00% | 1/1 | 18/30 | 60.00% | 60.00% |
| Week 08 | 2/4 | 50.00% | 1/1 | 100.00% | 0/0 | 3/5 | 60.00% | 60.00% |
| Week 09 | 12/20 | 60.00% | 7/11 | 63.64% | 0/0 | 19/31 | 61.29% | 61.29% |
| Week 10 | 16/27 | 59.26% | 1/1 | 100.00% | 0/0 | 17/28 | 60.71% | 60.71% |
| Week 11 | 10/16 | 62.50% | 6/9 | 66.67% | 1/1 | 15/24 | 62.50% | 62.50% |
| Week 12 | 6/7 | 85.71% | 5/5 | 100.00% | 0/0 | 11/12 | 91.67% | 91.67% |
| Week 13 | 12/20 | 60.00% | 10/16 | 62.50% | 1/1 | 21/35 | 60.00% | 60.00% |
| Toàn kỳ | 118/189 | 62.43% | 75/106 | 70.75% | 11/15 | 182/281 | 64.77% | 64.77% |


| Week | Tổng | COMPLETE | PARTIAL | NOT_STARTED | UNVERIFIED | Theory-only HT/Tổng | Code-only HT/Tổng | Hybrid HT/Tổng | Unclassified HT/Tổng |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Week 01 | 5 | 5 | 0 | 0 | 0 | 5/5 | 0/0 | 0/0 | 0/0 |
| Week 02 | 35 | 21 | 0 | 14 | 0 | 11/17 | 8/12 | 2/6 | 0/0 |
| Week 03 | 31 | 19 | 0 | 11 | 1 | 5/8 | 14/22 | 0/0 | 0/1 |
| Week 04 | 18 | 12 | 0 | 6 | 0 | 4/10 | 6/6 | 2/2 | 0/0 |
| Week 05 | 12 | 12 | 0 | 0 | 0 | 9/9 | 1/1 | 2/2 | 0/0 |
| Week 06 | 15 | 9 | 0 | 6 | 0 | 5/11 | 2/2 | 2/2 | 0/0 |
| Week 07 | 30 | 18 | 0 | 12 | 0 | 12/22 | 5/7 | 1/1 | 0/0 |
| Week 08 | 5 | 3 | 0 | 2 | 0 | 2/4 | 1/1 | 0/0 | 0/0 |
| Week 09 | 31 | 19 | 0 | 12 | 0 | 12/20 | 7/11 | 0/0 | 0/0 |
| Week 10 | 28 | 17 | 0 | 11 | 0 | 16/27 | 1/1 | 0/0 | 0/0 |
| Week 11 | 24 | 15 | 0 | 9 | 0 | 9/15 | 5/8 | 1/1 | 0/0 |
| Week 12 | 12 | 11 | 0 | 1 | 0 | 6/7 | 5/5 | 0/0 | 0/0 |
| Week 13 | 35 | 21 | 0 | 14 | 0 | 11/19 | 9/15 | 1/1 | 0/0 |
| Toàn kỳ | 281 | 182 | 0 | 98 | 1 | 107/174 | 64/91 | 11/15 | 0/1 |

### Độ phủ theo phạm vi

Coverage = COMPLETE / tổng. Attempted Coverage = (COMPLETE + PARTIAL) / tổng. UNVERIFIED vẫn nằm trong mẫu số khi đầu mục thuộc ngân hàng. Tập ứng viên nộp có thể giao với nhóm bài chính hay luyện thêm. Ngưỡng Canvas áp dụng trên số bài COMPLETE trong tập ứng viên.

| Phạm vi | Tổng | COMPLETE | PARTIAL | NOT_STARTED | UNVERIFIED | Coverage | Attempted | Theory HT/Tổng (%) | Code HT/Tổng (%) |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Ngân hàng hợp lệ | 281 | 182 | 0 | 98 | 1 | 64.77% | 64.77% | 118/189 (62.43%) | 75/106 (70.75%) |
| Bài chính | 74 | 74 | 0 | 0 | 0 | 100.00% | 100.00% | 39/39 (100.00%) | 42/42 (100.00%) |
| Ứng viên nộp có tiêu chí rõ | 56 | 38 | 0 | 18 | 0 | 67.86% | 67.86% | 18/32 (56.25%) | 23/27 (85.19%) |
| Luyện thêm và nâng cao/tùy chọn | 201 | 105 | 0 | 96 | 0 | 52.24% | 52.24% | 77/146 (52.74%) | 32/63 (50.79%) |
| Riêng luyện thêm | 115 | 84 | 0 | 31 | 0 | 73.04% | 73.04% | 67/94 (71.28%) | 19/27 (70.37%) |
| Riêng nâng cao/tùy chọn | 86 | 21 | 0 | 65 | 0 | 24.42% | 24.42% | 10/52 (19.23%) | 13/36 (36.11%) |
| Ôn giữa kỳ phù hợp | 5 | 3 | 0 | 2 | 0 | 60.00% | 60.00% | 2/4 (50.00%) | 1/1 (100.00%) |
| Phạm vi chưa rõ | 1 | 0 | 0 | 0 | 1 | 0.00% | 0.00% | 0/0 (N/A) | 0/0 (N/A) |
| S11 - trọn tài liệu ôn tập và phụ lục | 45 | 5 | 2 | 38 | 0 | 11.11% | 15.56% | 4/30 (13.33%) | 1/16 (6.25%) |
| S11 - phần ngoài phạm vi giữa kỳ | 40 | 2 | 2 | 36 | 0 | 5.00% | 10.00% | 2/26 (7.69%) | 0/15 (0.00%) |


| Week | Bài chính HT/Tổng (strict, attempted) | Luyện thêm và nâng cao HT/Tổng (strict, attempted) | Ứng viên nộp rõ HT/Tổng (strict, attempted) | Ôn giữa kỳ HT/Tổng (strict, attempted) |
| --- | --- | --- | --- | --- |
| Week 01 | 5/5 (100.00%, 100.00%) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) |
| Week 02 | 16/16 (100.00%, 100.00%) | 5/19 (26.32%, 26.32%) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) |
| Week 03 | 7/7 (100.00%, 100.00%) | 12/23 (52.17%, 52.17%) | 4/4 (100.00%, 100.00%) | 0/0 (N/A, N/A) |
| Week 04 | 8/8 (100.00%, 100.00%) | 4/10 (40.00%, 40.00%) | 11/17 (64.71%, 64.71%) | 0/0 (N/A, N/A) |
| Week 05 | 6/6 (100.00%, 100.00%) | 6/6 (100.00%, 100.00%) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) |
| Week 06 | 5/5 (100.00%, 100.00%) | 4/10 (40.00%, 40.00%) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) |
| Week 07 | 9/9 (100.00%, 100.00%) | 9/21 (42.86%, 42.86%) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) |
| Week 08 | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) | 3/5 (60.00%, 60.00%) |
| Week 09 | 5/5 (100.00%, 100.00%) | 14/26 (53.85%, 53.85%) | 19/31 (61.29%, 61.29%) | 0/0 (N/A, N/A) |
| Week 10 | 2/2 (100.00%, 100.00%) | 15/26 (57.69%, 57.69%) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) |
| Week 11 | 7/7 (100.00%, 100.00%) | 8/17 (47.06%, 47.06%) | 3/3 (100.00%, 100.00%) | 0/0 (N/A, N/A) |
| Week 12 | 2/2 (100.00%, 100.00%) | 9/10 (90.00%, 90.00%) | 1/1 (100.00%, 100.00%) | 0/0 (N/A, N/A) |
| Week 13 | 2/2 (100.00%, 100.00%) | 19/33 (57.58%, 57.58%) | 0/0 (N/A, N/A) | 0/0 (N/A, N/A) |

### Thay đổi so với kiểm toán ban đầu

Đợt đầu hoàn thành đúng 58 bài cần thiết để đạt các sàn. Cận dưới của mỗi tuần là giá trị lớn nhất trong số bài còn thiếu theo strict, thành phần theory, thành phần code và nhóm bài chính. Đã đạt tất cả các sàn với đúng tổng các cận dưới này. W02 cần thêm ba bài có yêu cầu chính, cao hơn mức thêm hai bài nếu chỉ xét strict. W04 cần thêm một bài lý thuyết dù strict đã trên 60%. W06 phải chọn sáu bài đều có thành phần theory mới để đạt 7/13. W01, W08 và W12 đã đáp ứng sàn. Đợt bổ sung Week 05 hoàn thành 2.2.5, 2.2.7, 2.2.8 và project CUTOFF.

| Week | Strict trước | Strict sau | Theory sau | Code sau | Bài chính sau |
|---|---:|---:|---:|---:|---:|
| Week 01 | 5/5 (100.00%) | 5/5 (100.00%) | 5/5 (100.00%) | 0/0 (N/A) | 5/5 |
| Week 02 | 19/35 (54.29%) | 21/35 (60.00%) | 13/23 (56.52%) | 10/18 (55.56%) | 16/16 |
| Week 03 | 9/31 (29.03%) | 19/31 (61.29%) | 5/8 (62.50%) | 14/22 (63.64%) | 7/7 |
| Week 04 | 11/18 (61.11%) | 12/18 (66.67%) | 6/12 (50.00%) | 8/8 (100.00%) | 8/8 |
| Week 05 | 7/12 (58.33%) | 12/12 (100.00%) | 11/11 (100.00%) | 3/3 (100.00%) | 6/6 |
| Week 06 | 3/15 (20.00%) | 9/15 (60.00%) | 7/13 (53.85%) | 4/4 (100.00%) | 5/5 |
| Week 07 | 11/30 (36.67%) | 18/30 (60.00%) | 13/23 (56.52%) | 6/8 (75.00%) | 9/9 |
| Week 08 | 3/5 (60.00%) | 3/5 (60.00%) | 2/4 (50.00%) | 1/1 (100.00%) | 0/0 |
| Week 09 | 6/31 (19.35%) | 19/31 (61.29%) | 12/20 (60.00%) | 7/11 (63.64%) | 5/5 |
| Week 10 | 13/28 (46.43%) | 17/28 (60.71%) | 16/27 (59.26%) | 1/1 (100.00%) | 2/2 |
| Week 11 | 10/24 (41.67%) | 15/24 (62.50%) | 10/16 (62.50%) | 6/9 (66.67%) | 7/7 |
| Week 12 | 11/12 (91.67%) | 11/12 (91.67%) | 6/7 (85.71%) | 5/5 (100.00%) | 2/2 |
| Week 13 | 13/35 (37.14%) | 21/35 (60.00%) | 12/20 (60.00%) | 10/16 (62.50%) | 2/2 |


### Bài được hoàn thành qua các đợt triển khai

- **Week 02** - [W02-1.4.3](#w02-1.4.3), [W02-1.4.8](#w02-1.4.8), [W02-1.4.10](#w02-1.4.10).
- **Week 03** - [W03-1.3.1](#w03-1.3.1), [W03-1.3.3](#w03-1.3.3), [W03-1.3.4](#w03-1.3.4), [W03-1.3.6](#w03-1.3.6), [W03-1.3.7](#w03-1.3.7), [W03-1.3.10](#w03-1.3.10), [W03-1.3.11](#w03-1.3.11), [W03-1.3.13](#w03-1.3.13), [W03-1.3.14](#w03-1.3.14), [W03-1.4.32](#w03-1.4.32).
- **Week 04** - [W04-2.1.7](#w04-2.1.7).
- **Week 05** - [W05-2.2.3](#w05-2.2.3), [W05-2.2.5](#w05-2.2.5), [W05-2.2.7](#w05-2.2.7), [W05-2.2.8](#w05-2.2.8), [W05-CUT](#w05-cut).
- **Week 06** - [W06-Q06](#w06-q06), [W06-B03](#w06-b03), [W06-2.3.1](#w06-2.3.1), [W06-2.3.2](#w06-2.3.2), [W06-2.3.4](#w06-2.3.4), [W06-2.3.8](#w06-2.3.8).
- **Week 07** - [W07-B06](#w07-b06), [W07-2.4.2](#w07-2.4.2), [W07-2.4.5](#w07-2.4.5), [W07-2.4.6](#w07-2.4.6), [W07-2.4.7](#w07-2.4.7), [W07-2.4.10](#w07-2.4.10), [W07-2.4.20](#w07-2.4.20).
- **Week 09** - [W09-G01](#w09-g01), [W09-G02](#w09-g02), [W09-G04](#w09-g04), [W09-3.2.2](#w09-3.2.2), [W09-3.2.3](#w09-3.2.3), [W09-3.2.4](#w09-3.2.4), [W09-3.2.6](#w09-3.2.6), [W09-3.2.7](#w09-3.2.7), [W09-3.2.10](#w09-3.2.10), [W09-3.2.15](#w09-3.2.15), [W09-3.2.17](#w09-3.2.17), [W09-3.2.18](#w09-3.2.18), [W09-3.2.19](#w09-3.2.19).
- **Week 10** - [W10-G08](#w10-g08), [W10-3.3.4](#w10-3.3.4), [W10-3.3.9](#w10-3.3.9), [W10-3.3.20](#w10-3.3.20).
- **Week 11** - [W11-3.4.1](#w11-3.4.1), [W11-3.4.2](#w11-3.4.2), [W11-3.4.10](#w11-3.4.10), [W11-3.4.15](#w11-3.4.15), [W11-3.4.23](#w11-3.4.23).
- **Week 13** - [W13-G04](#w13-g04), [W13-G05](#w13-g05), [W13-G06](#w13-g06), [W13-4.1.10](#w13-4.1.10), [W13-4.1.13](#w13-4.1.13), [W13-4.1.20](#w13-4.1.20), [W13-4.2.10](#w13-4.2.10), [W13-4.2.13](#w13-4.2.13).


## IV. Kiểm toán chi tiết từng tuần

Mỗi dòng dùng một ID. Với HYBRID, ghi riêng trạng thái theory và code. Minh chứng trỏ vào file hoặc API liên quan. Đối với dòng COMPLETE, cột cuối ghi điểm kiểm chứng khi cần. Một dấu gạch ở cột minh chứng biểu thị chưa tìm thấy lời giải tương ứng.
### Week 01 - Khởi động và Union-Find

- **Tài liệu đề bài.** Bài tập. Union-Find. S01 [1.1. Union-Find.docx](<Assignments/Đề bài/1.1. Union-Find.docx>).
- **Yêu cầu nộp.** UNKNOWN - chưa có số bài nộp cụ thể.
- **Độ phủ.** Theory 5/5 (100.00%) và Code 0/0 (N/A).
- **Kết luận.** UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w01-q01"></a>W01-Q01 | COS226 precept 1 (S01 ¶014-017) | Tìm phản ví dụ cho union() Quick-Find | Bài chính | THEORY | COMPLETE | [Week 01/UnionFindHandwritten.pdf](<Assignments/Week 01/UnionFindHandwritten.pdf>) (tr. 1) | n=3, union(0,1), union(0,2) để lại leader khác nhau cho 0 và 1. |
| <a id="w01-q02"></a>W01-Q02 | COS226 f22 (S01 ¶019-025) | Thành phần liên thông, số ghi và số truy cập qua ba biến thể | Bài chính | THEORY | COMPLETE | [Week 01/UnionFindHandwritten.pdf](<Assignments/Week 01/UnionFindHandwritten.pdf>) (tr. 1-2) | Đủ a-d, đúng các bậc theo hướng nối cho trước. |
| <a id="w01-q03"></a>W01-Q03 | COS226 f25 2a (S01 ¶027-036) | Suy ra lần union cuối từ cây link-by-size | Bài chính | THEORY | COMPLETE | [Week 01/UnionFind.md](<Assignments/Week 01/UnionFind.md>) (Bài 3), [Week 01/UnionFindHandwritten.pdf](<Assignments/Week 01/UnionFindHandwritten.pdf>) (tr. 3) | Đúng ba cặp, đối chiếu đáp án COS226 gốc. |
| <a id="w01-q04"></a>W01-Q04 | COS226 s25 2a (S01 ¶038-041) | Các giá trị khả dĩ của parent[8] | Bài chính | THEORY | COMPLETE | [Week 01/UnionFind.md](<Assignments/Week 01/UnionFind.md>) (Bài 4), [Week 01/UnionFindHandwritten.pdf](<Assignments/Week 01/UnionFindHandwritten.pdf>) (tr. 2) | Đúng 0, 4, 8. Bản Markdown giải thích cả 10 ứng viên. |
| <a id="w01-q05"></a>W01-Q05 | COS226 f24 4 (S01 ¶043-045) | Kiểm tra mảng parent có thể do weighted quick-union tạo ra | Bài chính | THEORY | COMPLETE | [Week 01/UnionFindHandwritten.pdf](<Assignments/Week 01/UnionFindHandwritten.pdf>) (tr. 3) | Đúng. Cây con gốc 0 có 7 nút và phía nhận có tối đa 3. |

**Bài còn thiếu hoặc chưa xác minh.** Toàn bộ bài trong mẫu số tuần đã hoàn thành.

### Week 02 - Phân tích thuật toán

- **Tài liệu đề bài.** Bài tập. Phân tích thuật toán. S03 [1.4. Analysis of Algorithms.docx](<Assignments/Đề bài/1.4. Analysis of Algorithms.docx>).
- **Yêu cầu nộp.** Có W2-Bài tập. Số tối thiểu UNKNOWN.
- **Độ phủ.** Theory 13/23 (56.52%) và Code 10/18 (55.56%).
- **Kết luận.** UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w02-q01"></a>W02-Q01 | COS226 s26 precept 1 (S03 ¶043-045) | Xấp xỉ và Θ cho sáu đoạn gọi op() | Bài chính | THEORY | COMPLETE | [Week 02/AlgorithmAnalysis.md](<Assignments/Week 02/AlgorithmAnalysis.md>) (Câu 1), [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 1) | Markdown sửa hệ số đoạn 2 và 6 của bản viết tay, đúng đủ sáu đoạn theo ảnh local. |
| <a id="w02-q02"></a>W02-Q02 | COS226 f25 1c (S03 ¶048-056) | Số lần gọi op() của ba vòng lặp | Bài chính | THEORY | COMPLETE | [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 1) | Đúng n⁴ lg n theo ký hiệu xấp xỉ. |
| <a id="w02-q03"></a>W02-Q03 | COS226 f25 1d (S03 ¶058-061) | Chọn cận O và Ω của đa thức và log | Bài chính | THEORY | COMPLETE | [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 1) | Đúng tập năm cận. |
| <a id="w02-q04"></a>W02-Q04 | COS226 s25 1 (S03 ¶064-084) | Bộ nhớ của BST có tham chiếu parent | Bài chính | THEORY | COMPLETE | [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 2) | Đúng phần chính 72n byte theo mô hình đề. |
| <a id="w02-q05"></a>W02-Q05 | COS226 f24 2a (S03 ¶086-094) | Xấp xỉ số lần in hello | Bài chính | THEORY | COMPLETE | [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 2-3) | Đúng 50n² theo xấp xỉ. |
| <a id="w02-q06"></a>W02-Q06 | COS226 f24 2b (S03 ¶096-098) | Chọn cận của n log²n + 3n√n - 5n | Bài chính | THEORY | COMPLETE | [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 3) | Đúng O(n³), O(n√n), Ω(log n). |
| <a id="w02-1.4.1"></a>W02-1.4.1 | 1.4.1 (S03 ¶102) | Chứng minh công thức đếm bộ ba | Bài chính | THEORY | COMPLETE | [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 4-5) | Bước quy nạp đếm thêm k(k-1)/2 bộ ba. Dòng mở đầu viết lệch dấu, công thức được dùng và kết luận đúng. |
| <a id="w02-1.4.5"></a>W02-1.4.5 | 1.4.5 (S03 ¶108-115) | Xấp xỉ bảy biểu thức | Bài chính | THEORY | COMPLETE | [Week 02/AlgorithmAnalysis.md](<Assignments/Week 02/AlgorithmAnalysis.md>) (1.4.5), [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 6) | Bản Markdown sửa biến đổi log và giới hạn ở ý f, g. |
| <a id="w02-1.4.6"></a>W02-1.4.6 | 1.4.6 (S03 ¶117-128) | Bậc tăng của ba vòng lặp | Bài chính | THEORY | COMPLETE | [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 7-8) | Đúng Θ(N), Θ(N), Θ(N log N). Tổng chi tiết của ý b giả định N là lũy thừa hai, bậc vẫn đúng tổng quát. |
| <a id="w02-1.4.7"></a>W02-1.4.7 | 1.4.7 (S03 ¶130) | Mô hình phép toán số học và so sánh của ThreeSum | Bài chính | THEORY | COMPLETE | [Week 02/AlgorithmAnalysis.md](<Assignments/Week 02/AlgorithmAnalysis.md>) (1.4.7), [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 8) | Đã tính cả chi phí vòng lặp và tăng biến đếm. |
| <a id="w02-1.4.13"></a>W02-1.4.13 | 1.4.13 (S03 ¶138-146) | Bộ nhớ của bảy kiểu dữ liệu | Bài chính | THEORY | COMPLETE | [Week 02/AlgorithmAnalysis.md](<Assignments/Week 02/AlgorithmAnalysis.md>) (1.4.13), [Week 02/DSA_Week2.pdf](<Assignments/Week 02/DSA_Week2.pdf>) (tr. 8) | Markdown cung cấp đủ bảng và nêu cách tính dữ liệu dùng chung hoặc thuộc quyền sở hữu. |
| <a id="w02-1.4.14"></a>W02-1.4.14 | 1.4.14 (S03 ¶150) | Thiết kế thuật toán 4-sum | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.19"></a>W02-1.4.19 | 1.4.19 (S03 ¶161) | Thiết kế tìm cực tiểu địa phương trong ma trận O(N) | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.23"></a>W02-1.4.23 | 1.4.23 (S03 ¶168) | Tìm phân số qua O(log N) câu hỏi | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.24"></a>W02-1.4.24 | 1.4.24 (S03 ¶170) | Chiến lược thả trứng với cận theo N và F | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.25"></a>W02-1.4.25 | 1.4.25 (S03 ¶172) | Chiến lược thả hai trứng | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.26"></a>W02-1.4.26 | 1.4.26 (S03 ¶174) | Quy dẫn 3-sum về 3-collinearity | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w02-1.4.2"></a>W02-1.4.2 | 1.4.2 (S03 ¶104) | Sửa tràn số ThreeSum | Bài chính | CODE | COMPLETE | [Week 02/ThreeSumOverflow.java](<Assignments/Week 02/ThreeSumOverflow.java>) (count) | Ép long trước phép cộng. Ca tràn số giả dương trả 0. |
| <a id="w02-1.4.3"></a>W02-1.4.3 | 1.4.3 (S03 ¶106) | Vẽ đồ thị thường và log-log của DoublingTest | Bài chính | CODE | COMPLETE | [Week 02/DoublingTestPlot.java](<Assignments/Week 02/DoublingTestPlot.java>) (main, draw, range) | Vẽ hai đồ thị thường và log-log bằng StdDraw với thang theo min/max của dữ liệu. Ca một điểm và chuỗi kích thước chạy ở chế độ dữ liệu, tọa độ đồ thị được kiểm riêng. |
| <a id="w02-1.4.8"></a>W02-1.4.8 | 1.4.8 (S03 ¶132) | Đếm cặp bằng nhau trong file int | Bài chính | CODE | COMPLETE | [Week 02/EqualPairs.java](<Assignments/Week 02/EqualPairs.java>) (main, count) | Đọc file int thô qua tham số đường dẫn. Đã chạy file nhiều dòng có giá trị lặp và xác nhận luồng stdin kiểu cũ. |
| <a id="w02-1.4.10"></a>W02-1.4.10 | 1.4.10 (S03 ¶134) | Binary search trả về chỉ số xuất hiện đầu tiên | Bài chính | CODE | COMPLETE | [Week 02/BinarySearchFirst.java](<Assignments/Week 02/BinarySearchFirst.java>) (rank) | Tính mid bằng low + (high-low)/2. Đạt ca mảng rỗng, khóa lặp, vắng khóa và các biên chỉ số. |
| <a id="w02-1.4.12"></a>W02-1.4.12 | 1.4.12 (S03 ¶136) | In giao hai dãy đã sắp theo thứ tự tăng | Bài chính | CODE | COMPLETE | [Week 02/CommonElements.java](<Assignments/Week 02/CommonElements.java>) (printCommon) | Hai con trỏ tuyến tính. Ca chung nhiều giá trị đạt. Nếu có trùng, in theo bội số chung. |
| <a id="w02-1.4.15"></a>W02-1.4.15 | 1.4.15 (S03 ¶152) | TwoSumFaster tuyến tính và suy ra 3-sum bậc hai | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.16"></a>W02-1.4.16 | 1.4.16 (S03 ¶154) | Closest pair O(N log N) | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 02/ClosestPair.java](<Assignments/Week 02/ClosestPair.java>) (find) | Sắp rồi so sánh cặp kề. Đạt ca double hỗn hợp. |
| <a id="w02-1.4.17"></a>W02-1.4.17 | 1.4.17 (S03 ¶156) | Farthest pair tuyến tính | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 02/FarthestPair.java](<Assignments/Week 02/FarthestPair.java>) (find) | Quét min và max. Đạt ca double hỗn hợp. |
| <a id="w02-1.4.18"></a>W02-1.4.18 | 1.4.18 (S03 ¶158-159) | Cực tiểu địa phương 1D bằng khoảng 2 lg N so sánh | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.20"></a>W02-1.4.20 | 1.4.20 (S03 ¶163) | Tìm key trong mảng bitonic với khoảng 3 lg N so sánh | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.22"></a>W02-1.4.22 | 1.4.22 (S03 ¶165-166) | Tìm kiếm Fibonacci bằng cộng và trừ | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.38"></a>W02-1.4.38 | 1.4.38 (S03 ¶182-189) | Đo tỉ số naive ThreeSum với bản chuẩn | Luyện thêm | CODE | COMPLETE | [Week 02/NaiveThreeSumDoublingTest.java](<Assignments/Week 02/NaiveThreeSumDoublingTest.java>) (main) | Chạy ở N=64,128,256, hai bản đếm bằng nhau, chương trình in thời gian và tỉ số. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w02-1.4.39"></a>W02-1.4.39 | 1.4.39 (S03 ¶191) | Nâng độ chính xác phép đo DoublingRatio | Luyện thêm | HYBRID | NOT_STARTED (theory NOT_STARTED, code NOT_STARTED) | - | Đã rút khỏi cây làm việc trong lượt dọn. Bản trước khi rút có trong commit 454c2a8. |
| <a id="w02-1.4.40"></a>W02-1.4.40 | 1.4.40 (S03 ¶193) | Lập và thẩm định giả thuyết 3-sum ngẫu nhiên | Luyện thêm | HYBRID | NOT_STARTED (theory NOT_STARTED, code NOT_STARTED) | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.41"></a>W02-1.4.41 | 1.4.41 (S03 ¶195) | Ước lượng thời gian bốn chương trình ở một triệu số | Luyện thêm | HYBRID | NOT_STARTED (theory NOT_STARTED, code NOT_STARTED) | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.42"></a>W02-1.4.42 | 1.4.42 (S03 ¶197) | Ước lượng kích thước tối đa qua DoublingRatio | Luyện thêm | HYBRID | NOT_STARTED (theory NOT_STARTED, code NOT_STARTED) | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w02-1.4.44"></a>W02-1.4.44 | 1.4.44 (S03 ¶199) | Thẩm định quy luật birthday problem | Luyện thêm | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 02/BirthdayProblem.java](<Assignments/Week 02/BirthdayProblem.java>) (main) | Chương trình tính chuẩn lý thuyết và tỷ số. Chạy 1.000 lượt cho mỗi N=100, 1.000, 10.000. |
| <a id="w02-1.4.45"></a>W02-1.4.45 | 1.4.45 (S03 ¶201-202) | Thẩm định quy luật coupon collector | Luyện thêm | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 02/CouponCollector.java](<Assignments/Week 02/CouponCollector.java>) (main) | Tính H_N, kỳ vọng và tỷ số. Chạy 1.000 lượt cho mỗi N=100, 1.000, 10.000. |

**Bài còn thiếu hoặc chưa xác minh.** [W02-1.4.14](#w02-1.4.14), [W02-1.4.15](#w02-1.4.15), [W02-1.4.18](#w02-1.4.18), [W02-1.4.19](#w02-1.4.19), [W02-1.4.20](#w02-1.4.20), [W02-1.4.22](#w02-1.4.22), [W02-1.4.23](#w02-1.4.23), [W02-1.4.24](#w02-1.4.24), [W02-1.4.25](#w02-1.4.25), [W02-1.4.26](#w02-1.4.26), [W02-1.4.39](#w02-1.4.39), [W02-1.4.40](#w02-1.4.40), [W02-1.4.41](#w02-1.4.41), [W02-1.4.42](#w02-1.4.42).

### Week 03 - Stacks and Queues

- **Tài liệu đề bài.** Bài tập. StackNQueue. S02 [1.3. Stacks and Queues.docx](<Assignments/Đề bài/1.3. Stacks and Queues.docx>), S03 [1.4. Analysis of Algorithms.docx](<Assignments/Đề bài/1.4. Analysis of Algorithms.docx>).
- **Yêu cầu nộp.** Làm 2 trong 4 và tải lên GitHub. Nhóm đúng là Bài 2 Balanced Brackets, Bài 3 Queue Using Two Stacks, Bài 4 Simple Text Editor và Bài 5 Equal Stacks.
- **Độ phủ.** Theory 5/8 (62.50%) và Code 14/22 (63.64%).
- **Kết luận.** Đạt local - 4 bài hợp lệ hoàn thành, ngưỡng 2.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w03-q01"></a>W03-Q01 | COS226 f24 6 (S02 ¶027-045) | Self-printing queue và chi phí khấu hao | Bài chính | THEORY | COMPLETE | [Week 03/StackQueueTheory.md](<Assignments/Week 03/StackQueueTheory.md>) (Self-printing queue - COS226 Fall 2024, câu 6) | Đúng vết in, Θ(n) xấu nhất và Θ(n) khấu hao. |
| <a id="w03-1.3.3"></a>W03-1.3.3 | 1.3.3 (S02 ¶074-075) | Nhận diện chuỗi pop bất khả thi | Luyện thêm | THEORY | COMPLETE | [Week 03/StackQueueTheory.md](<Assignments/Week 03/StackQueueTheory.md>) (1.3.3) | Đủ tám phương án, vết push cho các phương án hợp lệ và khóa chặn cho b, f, g. |
| <a id="w03-1.3.6"></a>W03-1.3.6 | 1.3.6 (S02 ¶080-083) | Giải thích stack thay đổi queue ra sao | Luyện thêm | THEORY | COMPLETE | [Week 03/StackQueueTheory.md](<Assignments/Week 03/StackQueueTheory.md>) (1.3.6) | Chứng minh hai vòng đảo queue theo FIFO và LIFO. |
| <a id="w03-1.3.13"></a>W03-1.3.13 | 1.3.13 (S02 ¶092-096) | Nhận diện chuỗi output FIFO bất khả thi | Luyện thêm | THEORY | COMPLETE | [Week 03/StackQueueTheory.md](<Assignments/Week 03/StackQueueTheory.md>) (1.3.13) | Chứng minh bất biến FIFO và loại b, c, d. |
| <a id="w03-1.4.32"></a>W03-1.4.32 | 1.4.32 (S02 ¶106) | Chứng minh cận tuyến tính truy cập mảng qua chuỗi thao tác | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 03/StackQueueTheory.md](<Assignments/Week 03/StackQueueTheory.md>) (1.4.32) | Dùng thế năng chi trả số truy cập ở cả hai mốc resize và suy ra Θ(M). |
| <a id="w03-1.4.33"></a>W03-1.4.33 | 1.4.33 (S03 ¶177) | Tính bộ nhớ trên máy 32 bit, gồm linked stack | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.4.35"></a>W03-1.4.35 | 1.4.35 (S03 ¶177, S02 ¶109) | Giải thích bảng chi phí thời gian các phiên bản pushdown stack | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.4.36"></a>W03-1.4.36 | 1.4.36 (S03 ¶177, S02 ¶109) | Giải thích bảng bộ nhớ các phiên bản pushdown stack | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w03-ll"></a>W03-LL | Thực hành và về nhà (S02 ¶012-024) | LinkedList String, API chỉ có first và ba hàm đệ quy | Bài chính | CODE | COMPLETE | [Week 03/LinkedList.java](<Assignments/Week 03/LinkedList.java>) (append, deleteFirst, deleteAll) | Đúng API, có helper private đệ quy. Đề ghi làm lại qua đệ quy, không chỉ định nộp hai file phiên bản. |
| <a id="w03-b01"></a>W03-B01 | Thử nghiệm code mẫu (S02 ¶048-049) | Chạy các phiên bản Stack và Queue với dữ liệu test | Bài chính | CODE | COMPLETE | [Week 03/StackQueueTheory.md](<Assignments/Week 03/StackQueueTheory.md>) (Bài 1 - Thử nghiệm các cài đặt Stack và Queue), [Week 03/StackQueueDemo.java](<Assignments/Week 03/StackQueueDemo.java>) | Chạy lại 4 lớp chuẩn và chương trình đối chiếu. Tính công việc chạy thử được giao. |
| <a id="w03-queue"></a>W03-QUEUE | Khuyến nghị tự cài Queue (S02 ¶051-052) | Tự cài queue và tập chạy thử | Luyện thêm | CODE | COMPLETE | [Week 03/StackQueueDemo.java](<Assignments/Week 03/StackQueueDemo.java>) (LinkedQueue) | FIFO danh sách liên kết, kiểm tra với Queue của algs4. |
| <a id="w03-b02"></a>W03-B02 | 2 (S02 ¶054-055) | Balanced Brackets | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 03/BalancedBrackets.java](<Assignments/Week 03/BalancedBrackets.java>) (isBalanced, main) | Kiểm tra đúng ngoặc lồng, lệch cặp và thiếu ngoặc theo miền đầu vào judge. |
| <a id="w03-b03"></a>W03-B03 | 3 (S02 ¶057-061) | Queue Using Two Stacks | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 03/QueueUsingTwoStacks.java](<Assignments/Week 03/QueueUsingTwoStacks.java>) (TwoStackQueue, main) | Hai stack và chuyển lười. Đạt ca chuyển lô, dequeue và in đầu hàng. |
| <a id="w03-b04"></a>W03-B04 | 4 (S02 ¶063-064) | Simple Text Editor | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 03/SimpleTextEditor.java](<Assignments/Week 03/SimpleTextEditor.java>) (main) | Đủ append, delete, print, undo cả hai thao tác sửa. |
| <a id="w03-b05"></a>W03-B05 | 5 (S02 ¶066-067) | Equal Stacks | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 03/EqualStacks.java](<Assignments/Week 03/EqualStacks.java>) (main) | Xóa từ đỉnh chồng cao nhất, dùng long cho tổng. Mẫu trả 5. |
| <a id="w03-1.3.1"></a>W03-1.3.1 | 1.3.1 (S02 ¶073) | isFull() cho FixedCapacityStackOfStrings | Luyện thêm | CODE | COMPLETE | [Week 03/FixedCapacityStackOfStrings.java](<Assignments/Week 03/FixedCapacityStackOfStrings.java>) (isFull, push, pop) | Kiểm tra isFull trước/sau pop, dung lượng 0 và lỗi khi push quá sức chứa. |
| <a id="w03-1.3.4"></a>W03-1.3.4 | 1.3.4 (S02 ¶076) | Client Parentheses đọc một chuỗi và in true/false | Luyện thêm | CODE | COMPLETE | [Week 03/Parentheses.java](<Assignments/Week 03/Parentheses.java>) (main), [Week 03/BalancedBrackets.java](<Assignments/Week 03/BalancedBrackets.java>) (isBalanced) | Client đọc một văn bản và in true/false. Đạt mẫu cân, sai cặp và văn bản có ký tự khác. |
| <a id="w03-1.3.7"></a>W03-1.3.7 | 1.3.7 (S02 ¶084) | Thêm peek() vào Stack | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 03/LinkedStackOfStrings.java](<Assignments/Week 03/LinkedStackOfStrings.java>) (peek) | Đọc đỉnh mà không làm thay đổi stack. Kiểm peek hai lần, pop, stack rỗng. |
| <a id="w03-1.3.9"></a>W03-1.3.9 | 1.3.9 (S02 ¶085-088) | Khôi phục ngoặc mở từ stdin | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.3.10"></a>W03-1.3.10 | 1.3.10 (S02 ¶089) | Hàm chuyển infix sang postfix | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 03/w3_tailop_25021739.java](<Assignments/Week 03/w3_tailop_25021739.java>) (infixToPostfix) | Giữ token nhiều chữ số, thứ tự ưu tiên, ngoặc và tính kết hợp. Đạt 1.000 biểu thức có kết quả tham chiếu. |
| <a id="w03-1.3.11"></a>W03-1.3.11 | 1.3.11 (S02 ¶090) | Đọc và tính biểu thức postfix | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 03/EvaluatePostfix.java](<Assignments/Week 03/EvaluatePostfix.java>) (evaluate, main) | Tính biểu thức hậu tố theo token. Kiểm thứ tự toán hạng của trừ/chia và hợp đồng stdin. |
| <a id="w03-1.3.12"></a>W03-1.3.12 | 1.3.12 (S02 ¶091) | Sao chép stack qua iterator | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.3.14"></a>W03-1.3.14 | 1.3.14 (S02 ¶097) | Hai phiên bản array queue kích thước cố định và co giãn | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 03/ResizingArrayQueueOfStrings.java](<Assignments/Week 03/ResizingArrayQueueOfStrings.java>) (FixedCapacityArrayQueueOfStrings, ResizingArrayQueueOfStrings) | Hai phiên bản mảng vòng. Kiểm tra wraparound, đầy/rỗng, tăng/giảm dung lượng, đối chiếu với ArrayDeque. |
| <a id="w03-1.3.15"></a>W03-1.3.15 | 1.3.15 (S02 ¶098) | In chuỗi thứ k tính từ chuỗi gần nhất | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.4.27"></a>W03-1.4.27 | 1.4.27 (S02 ¶101) | Queue hai stack với O(1) khấu hao | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 03/QueueUsingTwoStacks.java](<Assignments/Week 03/QueueUsingTwoStacks.java>) (TwoStackQueue) | Mỗi phần tử chuyển giữa hai stack tối đa một lần. Dùng lại minh chứng B03, bài textbook có ràng buộc riêng. |
| <a id="w03-1.4.28"></a>W03-1.4.28 | 1.4.28 (S02 ¶102) | Stack dùng một queue | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.4.30"></a>W03-1.4.30 | 1.4.30 (S02 ¶104) | Deque bằng stack và steque, O(1) khấu hao | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.4.31"></a>W03-1.4.31 | 1.4.31 (S02 ¶105) | Deque bằng ba stack, O(1) khấu hao | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.4.37"></a>W03-1.4.37 | 1.4.37 (S03 ¶177-180) | Đo chi phí autoboxing của stack int và stack generic | Luyện thêm | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w03-1.4.43"></a>W03-1.4.43 | 1.4.43 (S02 ¶109) | Đo tỉ số thời gian stack mảng co giãn và danh sách liên kết | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w03-1.2.29"></a>W03-1.2.29 | 1.2.29 (S02 ¶103) | Tham chiếu 1.2.29 có khả năng là 1.4.29 Steque | Phạm vi chưa rõ | UNCLASSIFIED | UNVERIFIED | - | Đề chỉ ghi số 1.2.29. Ngữ cảnh gợi ý 1.4.29, chưa xác nhận được ý định hiệu đính. |

#### Ngoài mẫu số kỳ này

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w03-1.4.34"></a>W03-1.4.34 | 1.4.34 (S03 ¶177) | Hot or cold - bài tìm kiếm trong khoảng số được nhắc qua dải textbook | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

**Bài còn thiếu hoặc chưa xác minh.** [W03-1.3.9](#w03-1.3.9), [W03-1.3.12](#w03-1.3.12), [W03-1.3.15](#w03-1.3.15), [W03-1.4.28](#w03-1.4.28), [W03-1.2.29](#w03-1.2.29), [W03-1.4.30](#w03-1.4.30), [W03-1.4.31](#w03-1.4.31), [W03-1.4.37](#w03-1.4.37), [W03-1.4.43](#w03-1.4.43), [W03-1.4.33](#w03-1.4.33), [W03-1.4.35](#w03-1.4.35), [W03-1.4.36](#w03-1.4.36).

Cả bốn bài đều đạt kiểm tra local. Ví dụ một cặp hợp lệ là W03-B02 và W03-B03.

### Week 04 - Elementary Sorts

- **Tài liệu đề bài.** Bài tập. ElementarySorts. S04 [2.1. Elementary Sorts.docx](<Assignments/Đề bài/2.1. Elementary Sorts.docx>), S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>).
- **Yêu cầu nộp.** Hoàn thành ít nhất 2 bài trong Elementary Sorts và nộp GitHub.
- **Độ phủ.** Theory 6/12 (50.00%) và Code 8/8 (100.00%).
- **Kết luận.** Đạt local - 11 bài hợp lệ hoàn thành, ngưỡng 2.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w04-b08"></a>W04-B08 | Bài 8 (S04 ¶066-067) | Khi nào dùng LinkedList với insertion và selection | Bài chính / ứng viên nộp | THEORY | COMPLETE | [Week 04/bai8/LinkedList.md](<Assignments/Week 04/bai8/LinkedList.md>) | Phân tích cả hai thuật toán và phân biệt dùng iterator với indexing. |
| <a id="w04-2.1.1"></a>W04-2.1.1 | 2.1.1 (S04 ¶074) | Trace Selection Sort trên EASYQUESTION | Luyện thêm / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w04-2.1.2"></a>W04-2.1.2 | 2.1.2 (S04 ¶075) | Số lần đổi chỗ tối đa và trung bình của một phần tử | Luyện thêm / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w04-2.1.3"></a>W04-2.1.3 | 2.1.3 (S04 ¶076) | Mảng làm cực đại kết quả so sánh được hỏi | Luyện thêm / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w04-2.1.4"></a>W04-2.1.4 | 2.1.4 (S04 ¶077-078) | Trace Insertion Sort trên EASYQUESTION | Luyện thêm / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w04-2.1.5"></a>W04-2.1.5 | 2.1.5 (S04 ¶079) | Hai trường hợp dừng vòng trong Insertion Sort | Luyện thêm / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w04-2.1.6"></a>W04-2.1.6 | 2.1.6 (S04 ¶080-081) | So sánh hai sort khi mọi key bằng nhau | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 04/bai1/REPORT.md](<Assignments/Week 04/bai1/REPORT.md>) (Nhận xét), [Week 04/bai2/REPORT.md](<Assignments/Week 04/bai2/REPORT.md>) (Nhận xét) | Đã chỉ ra Insertion tuyến tính và Selection bậc hai. |
| <a id="w04-2.1.7"></a>W04-2.1.7 | 2.1.7 (S04 ¶082-083) | So sánh hai sort trên dãy giảm dần | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 04/bai8/LinkedList.md](<Assignments/Week 04/bai8/LinkedList.md>) (2.1.7), [Week 04/bai2/REPORT.md](<Assignments/Week 04/bai2/REPORT.md>) (Nhận xét) | Đếm đủ so sánh khóa, đổi chỗ thực và dịch phần tử. Kết luận Selection theo mô hình textbook, có đối chiếu với biến thể benchmark. |
| <a id="w04-2.1.8"></a>W04-2.1.8 | 2.1.8 (S04 ¶084) | Chi phí trung bình khi chỉ có ba giá trị | Nâng cao/tùy chọn / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w04-mystery"></a>W04-MYSTERY | COS226 f25 4 (S05 ¶037-072) | Bất biến, ổn định và số phép toán của Bubble Sort | Luyện thêm | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (Câu 2) | Đúng cho mảng tăng dần đúng như bản local. Bản Princeton có biến thể dữ liệu khác ở ý d. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w04-sel"></a>W04-SEL | Thử tự cài (S04 ¶014-015) | Cài Selection Sort tăng dần không dùng hàm sort có sẵn | Luyện thêm / ứng viên nộp | CODE | COMPLETE | [Week 04/bai2/SelectionSort.java](<Assignments/Week 04/bai2/SelectionSort.java>) (sort), [Week 04/bai2/SelectionBenchmark.java](<Assignments/Week 04/bai2/SelectionBenchmark.java>) (main) | Thuật toán tự chọn min và đổi chỗ. Client đối chiếu toàn mảng trên dữ liệu khác nhau. |
| <a id="w04-b03"></a>W04-B03 | Bài 3 (S04 ¶039-040) | Insertion Sort Part 1 | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 04/bai3/Solution.java](<Assignments/Week 04/bai3/Solution.java>) (insertIntoSorted) | Ca dịch nhiều vị trí đạt và in đúng từng bước. |
| <a id="w04-b04"></a>W04-B04 | Bài 4 (S04 ¶042-055) | Java Sort | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 04/bai4/Solution.java](<Assignments/Week 04/bai4/Solution.java>) (StudentComparator, main) | Ca đồng điểm và đồng tên kiểm tra đúng ba khóa sắp. |
| <a id="w04-b05"></a>W04-B05 | Bài 5 (S04 ¶057-058) | Insertion Sort Part 2 | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 04/bai5/Solution.java](<Assignments/Week 04/bai5/Solution.java>) (insertionSort2) | Đạt ca cần in cả vòng không thay đổi mảng. |
| <a id="w04-b06"></a>W04-B06 | Bài 6 (S04 ¶060-061) | Correctness Invariant | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 04/bai6/Solution.java](<Assignments/Week 04/bai6/Solution.java>) (insertionSort) | Dịch đến đúng chỉ số biên trái và in kết quả. Ca có số âm và lặp đạt. |
| <a id="w04-b07"></a>W04-B07 | Bài 7 (S04 ¶063-064) | Counting Sort 1 | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 04/bai7/Solution.java](<Assignments/Week 04/bai7/Solution.java>) (countingSort) | In đủ 100 tần suất. Ca có 0 và 99 đạt. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w04-b01"></a>W04-B01 | Bài 1 (S04 ¶022-036) | Khảo sát Insertion Sort | Bài chính / ứng viên nộp | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 04/bai1/InsertionSort.java](<Assignments/Week 04/bai1/InsertionSort.java>), [Week 04/bai1/InsertionBenchmark.java](<Assignments/Week 04/bai1/InsertionBenchmark.java>), [Week 04/bai1/REPORT.md](<Assignments/Week 04/bai1/REPORT.md>), [Week 04/bai1/runs.csv](<Assignments/Week 04/bai1/runs.csv>), [Week 04/ketqua.csv](<Assignments/Week 04/ketqua.csv>) | Có đủ năm loại, bốn cỡ, lượt lặp và nhận xét. Benchmark hiện tại đối chiếu 920 lượt với Arrays.sort. |
| <a id="w04-b02"></a>W04-B02 | Bài 2 (S04 ¶037-038) | Khảo sát Selection Sort và so với Insertion | Bài chính / ứng viên nộp | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 04/bai2/SelectionSort.java](<Assignments/Week 04/bai2/SelectionSort.java>), [Week 04/bai2/SelectionBenchmark.java](<Assignments/Week 04/bai2/SelectionBenchmark.java>), [Week 04/bai2/REPORT.md](<Assignments/Week 04/bai2/REPORT.md>), [Week 04/bai2/runs.csv](<Assignments/Week 04/bai2/runs.csv>), [Week 04/ketqua.csv](<Assignments/Week 04/ketqua.csv>) | Có bảng so sánh cùng dữ liệu. Code hiện tại đo cặp theo block với số lượt khác báo cáo lưu và đạt 4.000 lượt kiểm tra sắp xếp. |

**Bài còn thiếu hoặc chưa xác minh.** [W04-2.1.1](#w04-2.1.1), [W04-2.1.2](#w04-2.1.2), [W04-2.1.3](#w04-2.1.3), [W04-2.1.4](#w04-2.1.4), [W04-2.1.5](#w04-2.1.5), [W04-2.1.8](#w04-2.1.8).

W04-B01 và W04-B02 là một cặp hợp lệ. Có báo cáo, số liệu và kiểm thử.

### Week 05 - Mergesort

- **Tài liệu đề bài.** Bài tập. Mergesort. S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>).
- **Yêu cầu nộp.** Số bài nộp riêng UNKNOWN. Project CUTOFF có danh mục sản phẩm riêng.
- **Độ phủ.** Theory 11/11 (100.00%) và Code 3/3 (100.00%).
- **Kết luận.** UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w05-q01"></a>W05-Q01 | COS226 f25 3 (S05 ¶027-034) | Nhận diện năm vết sắp xếp, Fall 2025 | Bài chính | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (Câu 1) | Các cột C D F E B đúng, đối chiếu hình và đáp án Princeton. |
| <a id="w05-q03"></a>W05-Q03 | COS226 s25 3 (S05 ¶074-081) | Nhận diện năm vết sắp xếp, Spring 2025 | Bài chính | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (Câu 3) | Các cột F D B E C đúng, đối chiếu hình và đáp án Princeton. |
| <a id="w05-q04"></a>W05-Q04 | COS226 f24 3 (S05 ¶083-090) | Nhận diện năm vết sắp xếp, Fall 2024 | Bài chính | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (Câu 4) | Các cột D C E B F đúng, đối chiếu hình và đáp án Princeton. |
| <a id="w05-q05"></a>W05-Q05 | COS226 s25 4 (S05 ¶093-100) | Số so sánh trên mảng xen kẽ dài 2n | Bài chính | THEORY | COMPLETE | [Week 06/SortingTheory.md](<Assignments/Week 06/SortingTheory.md>) (Câu 5) | Đúng 2n², ½n², ³⁄₂ n lg n. Lời giải nằm ở Week 06. |
| <a id="w05-2.2.2"></a>W05-2.2.2 | 2.2.2 (S05 ¶166) | Trace Mergesort top-down trên EASYQUESTION | Luyện thêm | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (2.2.2) | Đủ 11 lần merge, đúng nửa trái và phải theo thứ tự đệ quy. |
| <a id="w05-2.2.3"></a>W05-2.2.3 | 2.2.3 (S05 ¶167) | Trace Mergesort bottom-up trên EASYQUESTION | Luyện thêm | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (2.2.3) | Đủ 11 lần merge và các trạng thái mảng qua độ dài run 1, 2, 4, 8. |
| <a id="w05-2.2.5"></a>W05-2.2.5 | 2.2.5 (S05 ¶168) | Chuỗi kích thước merge cho N=39 theo hai cách | Luyện thêm | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (2.2.5) | Đủ 38 lần merge mỗi cách, có thứ tự gọi top-down, độ dài run và các cặp ghép cuối ngắn của bottom-up. |
| <a id="w05-2.2.7"></a>W05-2.2.7 | 2.2.7 (S05 ¶169) | Chứng minh số so sánh tăng theo N | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (2.2.7) | Chứng minh cận n-1 của từng lần trộn đạt được đồng thời, rồi chứng minh hiệu số dương bằng quy nạp. Kiểm chéo số so sánh xấu nhất với mọi hoán vị đến N=8. |
| <a id="w05-2.2.8"></a>W05-2.2.8 | 2.2.8 (S05 ¶170-178) | Chứng minh tuyến tính khi bỏ merge trên mảng đã sắp | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 05/SortingTheory.md](<Assignments/Week 05/SortingTheory.md>) (2.2.8) | Có đúng N-1 phép so sánh biên với đầu vào đã sắp xếp. Kiểm lại trên cả khóa phân biệt và khóa lặp. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w05-b01"></a>W05-B01 | Bài 1 (S05 ¶119-120) | Intro to Tutorial Challenges dùng binary search | Bài chính | CODE | COMPLETE | [Week 05/bai1/IntroToTutorialChallenges.java](<Assignments/Week 05/bai1/IntroToTutorialChallenges.java>) (indexOf, main) | Đúng CLI và tìm kiếm nhị phân. Giữ ở vị trí Bài 1 của đề chung. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w05-cut"></a>W05-CUT | Project CUTOFF (S05 ¶013-025) | Tự cài Mergesort và thực nghiệm chọn cutoff | Nâng cao/tùy chọn | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 05/cutoff/MergeCutoff.java](<Assignments/Week 05/cutoff/MergeCutoff.java>) (sort, insertionSort, merge), [Week 05/cutoff/CutoffBenchmark.java](<Assignments/Week 05/cutoff/CutoffBenchmark.java>), [Week 05/cutoff/run.ps1](<Assignments/Week 05/cutoff/run.ps1>), [Week 05/cutoff/data.zip](<Assignments/Week 05/cutoff/data.zip>), [Week 05/cutoff/measurements.csv](<Assignments/Week 05/cutoff/measurements.csv>), [Week 05/cutoff/cutoff.png](<Assignments/Week 05/cutoff/cutoff.png>), [Week 05/cutoff/REPORT.md](<Assignments/Week 05/cutoff/REPORT.md>) | Mergesort top-down có cutoff, dữ liệu thực nghiệm lưu trong ZIP và có script tái lập. Đo 12 ngưỡng trên 30 tổ hợp qua 3 JVM. Chọn cutoff 96 theo tỷ số tổng hợp 0,4738. Kiểm thử đối chiếu 160.446 trường hợp và toàn bộ lượt đo. |
| <a id="w05-b02"></a>W05-B02 | Bài 2 (S05 ¶121-122) | Khảo sát Merge Sort so với Insertion Sort | Bài chính | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 05/bai2/MergeBenchmark.java](<Assignments/Week 05/bai2/MergeBenchmark.java>), [Week 05/bai2/MergeBenchmark.md](<Assignments/Week 05/bai2/MergeBenchmark.md>), [Week 04/BenchmarkData.java](<Assignments/Week 04/BenchmarkData.java>), [Week 04/bai1/InsertionSort.java](<Assignments/Week 04/bai1/InsertionSort.java>) | Chạy đủ 20 điều kiện. Có bảng cùng dữ liệu và nhận định khác biệt kiểu mảng. |

**Bài còn thiếu hoặc chưa xác minh.** Toàn bộ bài trong mẫu số tuần đã hoàn thành.

### Week 06 - Quicksort

- **Tài liệu đề bài.** Bài tập. Quicksort. S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>).
- **Yêu cầu nộp.** Có W6-Baitap. Số tối thiểu UNKNOWN.
- **Độ phủ.** Theory 7/13 (53.85%) và Code 4/4 (100.00%).
- **Kết luận.** UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w06-q06"></a>W06-Q06 | COS226 f24 7 (S05 ¶102-118) | Đếm so sánh bốn sort trên mảng có khối giá trị lặp | Bài chính | THEORY | COMPLETE | [Week 06/SortingTheory.md](<Assignments/Week 06/SortingTheory.md>) (COS226 Fall 2024, câu 7) | Có 8n², 4n², 2n lg n và Θ(n) theo bốn thuật toán. Kiểm lại bằng đếm thao tác và bản Princeton. |
| <a id="w06-2.3.1"></a>W06-2.3.1 | 2.3.1 (S05 ¶182-183) | Trace từng bước Hoare partition trên EASYQUESTION | Luyện thêm | THEORY | COMPLETE | [Week 06/SortingTheory.md](<Assignments/Week 06/SortingTheory.md>) (2.3.1) | Ghi hai lượt quét và toàn mảng trước/sau mọi lần đổi, trả pivot ở chỉ số 2. |
| <a id="w06-2.3.2"></a>W06-2.3.2 | 2.3.2 (S05 ¶184) | Trace Quicksort chuẩn bỏ shuffle | Luyện thêm | THEORY | COMPLETE | [Week 06/SortingTheory.md](<Assignments/Week 06/SortingTheory.md>) (2.3.2) | Đủ tám lần partition theo thứ tự trái trước phải, đúng các khóa lặp. |
| <a id="w06-2.3.3"></a>W06-2.3.3 | 2.3.3 (S05 ¶185) | Số lần đổi chỗ tối đa của phần tử lớn nhất | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w06-2.3.4"></a>W06-2.3.4 | 2.3.4 (S05 ¶186) | Sáu mảng độ dài 10 thuộc trường hợp xấu nhất | Luyện thêm | THEORY | COMPLETE | [Week 06/SortingTheory.md](<Assignments/Week 06/SortingTheory.md>) (2.3.4) | Sáu mảng tăng chặt đạt chia lệch và 63 lời gọi less theo quy ước đã nêu. |
| <a id="w06-2.3.5"></a>W06-2.3.5 | 2.3.5 (S05 ¶187) | Thiết kế sort cho mảng chỉ có hai giá trị | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w06-2.3.7"></a>W06-2.3.7 | 2.3.7 (S05 ¶188) | Số lời gọi trung bình với đoạn dài 0, 1, 2 | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w06-2.3.8"></a>W06-2.3.8 | 2.3.8 (S05 ¶189) | Số so sánh của Quicksort khi mọi key bằng nhau | Luyện thêm | THEORY | COMPLETE | [Week 06/SortingTheory.md](<Assignments/Week 06/SortingTheory.md>) (2.3.8) | Dẫn truy hồi theo chỉ số pivot và đếm Θ(N log N) cho bản chuẩn trên mảng toàn khóa bằng nhau. |
| <a id="w06-2.3.9"></a>W06-2.3.9 | 2.3.9 (S05 ¶190) | Giải thích Quicksort với hai hoặc ba giá trị | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w06-2.3.11"></a>W06-2.3.11 | 2.3.11 (S05 ¶191) | Chứng minh bậc hai khi partition bỏ qua phần tử bằng pivot | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w06-2.3.13"></a>W06-2.3.13 | 2.3.13 (S05 ¶192) | Độ sâu đệ quy tốt nhất, xấu nhất và trung bình | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w06-b05"></a>W06-B05 | Bài 5 (S05 ¶125-126) | Quicksort 1 Partition với pivot đầu | Bài chính | CODE | COMPLETE | [Week 06/bai5/QuicksortPartition.java](<Assignments/Week 06/bai5/QuicksortPartition.java>) (partition) | Đúng các nhóm nhỏ, bằng, lớn và giữ thứ tự trong nhóm. Đạt ca lặp pivot. |
| <a id="w06-b06"></a>W06-B06 | Bài 6 (S05 ¶128-139) | Quicksort In-Place, Lomuto và vết sau partition | Bài chính | CODE | COMPLETE | [Week 06/bai6/QuicksortInPlace.java](<Assignments/Week 06/bai6/QuicksortInPlace.java>) (partition, sort) | Dùng pivot cuối, chạy trái trước phải, in toàn mảng mỗi lần. Đạt vết mẫu. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w06-b03"></a>W06-B03 | Bài 3 (S05 ¶123-124) | Benchmark QuickSort có và không shuffle, so với Insertion và Merge | Bài chính | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 06/bai3/QuickBenchmark.java](<Assignments/Week 06/bai3/QuickBenchmark.java>) (main, quicksort), [Week 06/bai3/QuickBenchmark.md](<Assignments/Week 06/bai3/QuickBenchmark.md>), [Week 06/bai3/QuickBenchmark.csv](<Assignments/Week 06/bai3/QuickBenchmark.csv>), [Week 04/BenchmarkData.java](<Assignments/Week 04/BenchmarkData.java>) | Đo 20 cặp loại/cỡ trên đúng bộ dữ liệu Week 04. Hai bản Hoare và hai đối chứng cùng dãy. Có 3.680 kết quả sắp xếp được kiểm. |
| <a id="w06-b07"></a>W06-B07 | Bài 7 (S05 ¶141-142) | Find the Median bằng Quickselect | Bài chính | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 06/bai7/FindTheMedian.java](<Assignments/Week 06/bai7/FindTheMedian.java>) (median và chú thích) | Dùng phân hoạch ba ngả với pivot ngẫu nhiên, lặp tương đương chọn đệ quy một nhánh. Giải thích kỳ vọng O(n), xấu nhất O(n²), bộ nhớ O(1). |

**Bài còn thiếu hoặc chưa xác minh.** [W06-2.3.3](#w06-2.3.3), [W06-2.3.5](#w06-2.3.5), [W06-2.3.7](#w06-2.3.7), [W06-2.3.9](#w06-2.3.9), [W06-2.3.11](#w06-2.3.11), [W06-2.3.13](#w06-2.3.13).

### Week 07 - Priority Queue, Heapsort

- **Tài liệu đề bài.** Bài tập. PriorityQueue. S06 [2.4. Hàng đợi ưu tiên.docx](<Assignments/Đề bài/2.4. Hàng đợi ưu tiên.docx>), S05 [2.2-2.3. Mergesort and Quicksort.docx](<Assignments/Đề bài/2.2-2.3. Mergesort and Quicksort.docx>).
- **Yêu cầu nộp.** Có W7-Baitap. Số tối thiểu UNKNOWN.
- **Độ phủ.** Theory 13/23 (56.52%) và Code 6/8 (75.00%).
- **Kết luận.** UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w07-q01"></a>W07-Q01 | COS226 f25 2b (S06 ¶003-005) | Trace các cặp so sánh khi swim 77 | Bài chính | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (Câu 1) | Đúng theo ảnh heap và đáp án gốc. |
| <a id="w07-q02"></a>W07-Q02 | COS226 s25 2b (S06 ¶007-011) | Trace các cặp so sánh khi delete-max | Bài chính | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (Câu 2) | Đủ sáu cặp theo thứ tự với khóa cuối 50 lên gốc. |
| <a id="w07-q03"></a>W07-Q03 | COS226 f24 4b (S06 ¶013-015) | Kiểm tra hình dạng max-heap | Bài chính | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (Câu 3) | Nhận ra lỗ hổng ở các vị trí con của 65 trên tầng cuối. |
| <a id="w07-q04"></a>W07-Q04 | COS226 f25 1b (S06 ¶018-036) | Chi phí tồi nhất của MinPQ mảng co giãn | Bài chính | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (Câu 4) | Cận trên cộng chi phí resize và có dãy giảm dần đạt cận dưới. |
| <a id="w07-2.4.1"></a>W07-2.4.1 | 2.4.1 (S06 ¶102) | Chuỗi khóa trả về khi delMax | Luyện thêm | THEORY | COMPLETE | [Week 07/bai1/PriorityQueueTrials.java](<Assignments/Week 07/bai1/PriorityQueueTrials.java>) (dòng MaxPQ removed) | Chương trình tái hiện đúng chuỗi R R P O T Y I I U Q E U. Tính vào lý thuyết. |
| <a id="w07-2.4.2"></a>W07-2.4.2 | 2.4.2 (S06 ¶103) | Phản biện việc chỉ giữ max đã thấy sau khi xóa | Luyện thêm | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (2.4.2) | Phản ví dụ xóa giá trị từng là max trong cả stack và queue. |
| <a id="w07-2.4.4"></a>W07-2.4.4 | 2.4.4 (S06 ¶104) | Mảng giảm dần có là max-heap không | Luyện thêm | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (2.4.4) | Đúng vì chỉ số cha luôn nhỏ hơn chỉ số con. |
| <a id="w07-2.4.5"></a>W07-2.4.5 | 2.4.5 (S06 ¶105) | Vẽ max-heap sau khi chèn EASYQUESTION | Luyện thêm | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (2.4.5) | Có mảng sau 12 insert, các vị trí đổi và hình cây kết quả. |
| <a id="w07-2.4.6"></a>W07-2.4.6 | 2.4.6 (S06 ¶106) | Vẽ toàn bộ trạng thái heap sau từng thao tác | Luyện thêm | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (2.4.6), [Week 07/bai1/PriorityQueueTrials.java](<Assignments/Week 07/bai1/PriorityQueueTrials.java>) (main) | Đủ trạng thái mảng từng thao tác, đối chiếu dãy khóa xóa với MaxPQ. |
| <a id="w07-2.4.7"></a>W07-2.4.7 | 2.4.7 (S06 ¶107) | Vị trí khả dĩ của phần tử lớn thứ 2, 3, 4 trong heap 31 | Luyện thêm | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (2.4.7) | Có đủ vị trí khả dĩ và bất khả dĩ cho k=2,3,4, kèm cách dựng. |
| <a id="w07-2.4.8"></a>W07-2.4.8 | 2.4.8 (S06 ¶108) | Vị trí khả dĩ của phần tử nhỏ thứ 2, 3, 4 | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.9"></a>W07-2.4.9 | 2.4.9 (S06 ¶109) | Liệt kê các heap của ABCDE và AAABB | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.10"></a>W07-2.4.10 | 2.4.10 (S06 ¶110) | Chỉ số cha và con khi heap đánh số từ 0 | Luyện thêm | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (2.4.10) | Công thức cha và hai con theo chỉ số từ 0, ghi riêng gốc và biên mảng. |
| <a id="w07-2.4.11"></a>W07-2.4.11 | 2.4.11 (S06 ¶111) | Chọn biểu diễn PQ khi nhiều insert và ít delMax | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.12"></a>W07-2.4.12 | 2.4.12 (S06 ¶112) | Chọn biểu diễn PQ khi nhiều truy vấn max và ít sửa | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.13"></a>W07-2.4.13 | 2.4.13 (S06 ¶113) | Bỏ một kiểm tra biên trong sink() | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.14"></a>W07-2.4.14 | 2.4.14 (S06 ¶114) | Số đổi chỗ tối thiểu của một đến ba delMax | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.15"></a>W07-2.4.15 | 2.4.15 (S06 ¶115) | Thiết kế kiểm tra min-heap thời gian tuyến tính | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.16"></a>W07-2.4.16 | 2.4.16 (S06 ¶116) | Mảng 32 phần tử cực trị về số so sánh Heapsort | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.17"></a>W07-2.4.17 | 2.4.17 (S06 ¶117) | Chứng minh min-heap giữ lại k khóa lớn nhất | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.18"></a>W07-2.4.18 | 2.4.18 (S06 ¶118) | So sánh trạng thái heap trước và sau insert/delMax | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-2.4.20"></a>W07-2.4.20 | 2.4.20 (S06 ¶120) | Chứng minh cận so sánh và đổi chỗ khi build heap | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 07/HeapTheory.md](<Assignments/Week 07/HeapTheory.md>) (2.4.20) | Chứng minh bằng tổng độ cao của các vị trí, cận chặt dưới N đổi và 2N so sánh. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w07-b01"></a>W07-B01 | Bài 1 (S06 ¶038-039) | Chạy MinPQ, MaxPQ và Heapsort mẫu | Bài chính | CODE | COMPLETE | [Week 07/bai1/PriorityQueueTrials.java](<Assignments/Week 07/bai1/PriorityQueueTrials.java>) (main) | Chạy lại đủ ba lớp với chuỗi thao tác và mảng, in kết quả thực. |
| <a id="w07-b02"></a>W07-B02 | Bài 2 (S06 ¶040-041) | Java String Reverse | Bài chính | CODE | COMPLETE | [Week 07/bai2/JavaStringReverse.java](<Assignments/Week 07/bai2/JavaStringReverse.java>) (isPalindrome) | So hai đầu. Ca palindrome và non-palindrome đều đạt. |
| <a id="w07-b03"></a>W07-B03 | Bài 3 (S06 ¶042-063) | Jesse and Cookies | Bài chính | CODE | COMPLETE | [Week 07/bai3/JesseandCookies.java](<Assignments/Week 07/bai3/JesseandCookies.java>) (cookies) | Hai lần lấy min, ghép bằng long, xử lý ca hết phần tử ghép và không đạt ngưỡng. |
| <a id="w07-b04"></a>W07-B04 | Bài 4 (S06 ¶065-083) | Java Priority Queue xử lý ENTER và SERVED | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w07-b06"></a>W07-B06 | Bài 6 (S06 ¶099-100) | Đếm từ theo thứ tự từ điển và thử thêm TreeMap | Bài chính | CODE | COMPLETE | [Week 07/bai6/WordFrequency.java](<Assignments/Week 07/bai6/WordFrequency.java>) (main, compare), [Week 07/bai6/WordFrequency.md](<Assignments/Week 07/bai6/WordFrequency.md>) | Có bản RedBlackBST, TreeMap, thử nhỏ và đo thực tế trên 250.000 token, 4.096 từ phân biệt. Đối chiếu kết quả theo từng từ. |
| <a id="w07-warm"></a>W07-WARM | Bài 8 ở đề sort (S05 ¶144-149) | Cài PriorityQueue mảng với insert và deleteMin | Luyện thêm | CODE | COMPLETE | [Week 06/bai8/PriorityQueue.java](<Assignments/Week 06/bai8/PriorityQueue.java>) (insert, deleteMin) | API và thuật toán hợp lệ với dung lượng cố định. Phân bổ theo chủ đề W07, file lời giải nằm W06. |
| <a id="w07-2.4.19"></a>W07-2.4.19 | 2.4.19 (S06 ¶119) | Constructor MaxPQ xây bottom-up | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w07-b05"></a>W07-B05 | Bài 5 (S06 ¶085-098) | Running Median bằng hai heap và phân tích | Bài chính | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 07/bai5/RunningMedian.java](<Assignments/Week 07/bai5/RunningMedian.java>) (main và chú thích) | Mẫu đạt, cân bằng kích thước và định dạng nửa đơn vị. Nêu O(n log n) và O(n). |

**Bài còn thiếu hoặc chưa xác minh.** [W07-B04](#w07-b04), [W07-2.4.8](#w07-2.4.8), [W07-2.4.9](#w07-2.4.9), [W07-2.4.11](#w07-2.4.11), [W07-2.4.12](#w07-2.4.12), [W07-2.4.13](#w07-2.4.13), [W07-2.4.14](#w07-2.4.14), [W07-2.4.15](#w07-2.4.15), [W07-2.4.16](#w07-2.4.16), [W07-2.4.17](#w07-2.4.17), [W07-2.4.18](#w07-2.4.18), [W07-2.4.19](#w07-2.4.19).

### Week 08 - Thi giữa kỳ, ôn tập

- **Tài liệu đề bài.** Bài tập. Ôn tập. S11 [Bài tập ôn tập tổng hợp.docx](<Assignments/Đề bài/Bài tập ôn tập tổng hợp.docx>).
- **Yêu cầu nộp.** Thi giữa kỳ. Canvas dặn xem các chủ đề liên quan trong tài liệu ôn tập.
- **Độ phủ.** Theory 2/4 (50.00%) và Code 1/1 (100.00%).
- **Kết luận.** N/A - tuần thi và ôn tập.

Q01 và Q02 là hai bài nhiều ý. Chấm bốn ý đầu Q01 và ba ý đầu Q02 theo kiến thức W01-W07. Giữ ID gốc và ghi rõ các ý về cây cân bằng đã loại. UniStack và Tournament có lời giải, được báo ngoài phạm vi giữa kỳ vì phương án dùng tra cứu tồi nhất bằng cây cân bằng. Phụ lục Samsung đề cập đồ thị, MST và đường đi ngắn nhất. Bản Canvas được cung cấp chưa xác lập phụ lục là bài giao các tuần sau.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w08-q01"></a>W08-Q01 | COS226 f25 5 (S11 ¶002-010) | Đúng/sai tổng hợp, tính bốn ý về sort, tìm kiếm và heap | Ôn giữa kỳ | THEORY | NOT_STARTED | - | Hai ý cuối về BST và LLRB thuộc W09-W10, loại khỏi phần đánh giá giữa kỳ. |
| <a id="w08-q02"></a>W08-Q02 | COS226 s25 5 (S11 ¶012-019) | Đúng/sai tổng hợp, tính ba ý về linked list, resizing và randomized queue | Ôn giữa kỳ | THEORY | NOT_STARTED | - | Hai ý cuối cần BST đỏ đen, loại khỏi phần đánh giá giữa kỳ. |
| <a id="w08-q05"></a>W08-Q05 | COS226 s25 7 (S11 ¶158-161) | Tìm ranh giới cam-đen O(log n) dù mảng không đơn điệu | Ôn giữa kỳ | THEORY | COMPLETE | [Week 08/ColorBoundary.java](<Assignments/Week 08/ColorBoundary.java>) (findBoundary) | Bất biến hai đầu trái màu, cập nhật giảm nửa khoảng. Ca không đơn điệu đạt. |
| <a id="w08-q06"></a>W08-Q06 | COS226 f24 8 (S11 ¶163-171) | Sắp xếp mảng dạng núi và cận tạo mảng dạng núi | Ôn giữa kỳ | THEORY | COMPLETE | [Week 08/MountainArray.md](<Assignments/Week 08/MountainArray.md>) (ý a-b) | Đủ merge tuyến tính và phân biệt Comparable với int 32 bit. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w08-q03"></a>W08-Q03 | COS226 f25 6 (S11 ¶021-025) | Điền triển khai First One trong mảng 0-1 | Ôn giữa kỳ | CODE | COMPLETE | [Week 08/FirstOne.java](<Assignments/Week 08/FirstOne.java>) (indexOfFirstOne) | Giữ đúng bất biến ở hai đầu và trả hi, kể cả hai phần tử. |

#### Ngoài mẫu số kỳ này

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w08-q04"></a>W08-Q04 | COS226 f25 7 (S11 ¶026-156) | Thiết kế UniStack với push/pop O(log n) xấu nhất | Ngoài phạm vi | THEORY | COMPLETE | [Week 08/UniStack.java](<Assignments/Week 08/UniStack.java>) (push, pop, size) | Cài đặt biểu diễn được thiết kế bằng TreeMap và liên kết đôi. Tập thao tác xóa bản cũ được kiểm thử. Cấu trúc cân bằng cần kiến thức sau W07. |
| <a id="w08-q07"></a>W08-Q07 | COS226 f24 9 (S11 ¶173-199) | Thiết kế Tournament với tra cứu O(log n) tồi nhất | Ngoài phạm vi | THEORY | COMPLETE | [Week 08/Tournament.java](<Assignments/Week 08/Tournament.java>) (insert, getScore, getLead) | Cây đỏ đen của TreeMap và giữ leader, đúng API trong hình. Kiến thức BST cân bằng vượt phạm vi W07. |
| <a id="w08-sa01"></a>W08-SA01 | Samsung A - Euler/Hamilton (S11 ¶208-215) | Xác định chu trình Euler và Hamilton trong bốn tập cạnh | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sa02"></a>W08-SA02 | Samsung A - Đếm đồ thị (S11 ¶217-218) | Đếm đồ thị vô hướng có V đỉnh, E cạnh | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sa03"></a>W08-SA03 | Samsung A - Cạnh song song (S11 ¶220-221) | Thiết kế đếm cạnh song song thời gian tuyến tính | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sa04"></a>W08-SA04 | Samsung A - Chu trình lẻ (S11 ¶223-225) | Chứng minh tương đương lưỡng phân và không có chu trình lẻ | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sa05"></a>W08-SA05 | Samsung A - Biconnected (S11 ¶227-229) | Chứng minh về điểm articulation và biconnected | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sa06"></a>W08-SA06 | Samsung A - Liên thông cạnh (S11 ¶231-233) | Cài kiểm tra đồ thị liên thông cạnh qua cầu | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sa07"></a>W08-SA07 | Samsung A - Xử lý ảnh (S11 ¶235-237) | Flood fill nhóm điểm ảnh kề cùng màu | Ngoài phạm vi | CODE | PARTIAL | [Week 13/bai1/ConnectedCellsInGrid.java](<Assignments/Week 13/bai1/ConnectedCellsInGrid.java>) (countConnected) | BFS chỉ phục vụ vùng giá trị 1 với 8 láng giềng. Chưa có flood fill cho màu tùy ý. |
| <a id="w08-sb01"></a>W08-SB01 | Samsung B - Tô pô và BFS (S11 ¶241-242) | Giải thích vì sao BFS từ nguồn không đảm bảo thứ tự tô pô | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sb02"></a>W08-SB02 | Samsung B - Chu trình Euler (S11 ¶244-246) | Module Euler cho digraph | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sb03"></a>W08-SB03 | Samsung B - Liên thông mạnh (S11 ¶248-250) | SCC chứa một đỉnh theo thời gian tuyến tính và tất cả SCC bậc hai | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sb04"></a>W08-SB04 | Samsung B - Hamilton DAG (S11 ¶252-254) | Thiết kế kiểm tra đường Hamilton trong DAG | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sb05"></a>W08-SB05 | Samsung B - Tô pô duy nhất (S11 ¶256-258) | Thiết kế kiểm tra thứ tự tô pô duy nhất | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sb06"></a>W08-SB06 | Samsung B - Đếm digraph (S11 ¶260-262) | Chứng minh công thức đếm digraph không có cạnh song song | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sb07"></a>W08-SB07 | Samsung B - Đếm DAG (S11 ¶264-265) | Đếm DAG trên V đỉnh | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sb08"></a>W08-SB08 | Samsung B - Tô pô queue (S11 ¶267-271) | Cài thứ tự tô pô bằng queue và indegree | Ngoài phạm vi | CODE | PARTIAL | [Week 13/course-schedule/CourseSchedule.java](<Assignments/Week 13/course-schedule/CourseSchedule.java>) (canFinish) | Có lõi Kahn và đếm số đỉnh đã lấy. API chỉ trả boolean, không lưu thứ tự tô pô. |
| <a id="w08-sc01"></a>W08-SC01 | Samsung C - Rừng bao trùm (S11 ¶275-276) | Phát triển Prim và Kruskal cho rừng bao trùm nhỏ nhất | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc02"></a>W08-SC02 | Samsung C - Vyssotsky (S11 ¶278-279) | Cài MST bằng tính chất chu trình | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc03"></a>W08-SC03 | Samsung C - Xóa ngược (S11 ¶280-281) | Cài, chứng minh và phân tích reverse-delete | Ngoài phạm vi | HYBRID | NOT_STARTED (theory NOT_STARTED, code NOT_STARTED) | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc04"></a>W08-SC04 | Samsung C - Cạnh khó (S11 ¶283-284) | Tìm critical edge của MST trong O(E log E) | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc05"></a>W08-SC05 | Samsung C - Hoạt hình (S11 ¶286-287) | Hoạt hình dựng MST | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc06"></a>W08-SC06 | Samsung C - Tập cạnh (S11 ¶289-290) | MST chứa tập cạnh cho trước | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc07"></a>W08-SC07 | Samsung C - Prim/Kruskal (S11 ¶292-293) | Đo ba biến thể Prim và Kruskal | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc08"></a>W08-SC08 | Samsung C - Boruvka (S11 ¶295-296) | Cài thuật toán Boruvka | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc09"></a>W08-SC09 | Samsung C - Boruvka cải tiến (S11 ¶298-299) | Boruvka dùng danh sách đôi vòng | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sc10"></a>W08-SC10 | Samsung C - Đồ thị lớn (S11 ¶301-303) | Tìm MST với bộ nhớ chỉ đủ cho V cạnh | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd01"></a>W08-SD01 | Samsung D - Trọng số đỉnh (S11 ¶307-308) | Quy về trọng số cạnh và chứng tỏ phép quy đúng | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd02"></a>W08-SD02 | Samsung D - Đa nguồn (S11 ¶310-312) | Cài Dijkstra đa nguồn và API lấy đường đi | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd03"></a>W08-SD03 | Samsung D - Hai tập đỉnh (S11 ¶314-316) | Thiết kế đường ngắn nhất giữa hai tập | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd04"></a>W08-SD04 | Samsung D - Euclid (S11 ¶318-319) | Chỉnh Dijkstra cho đồ thị Euclid | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd05"></a>W08-SD05 | Samsung D - DAG (S11 ¶321-322) | Cài đường đi dài nhất trong DAG có trọng số | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd06"></a>W08-SD06 | Samsung D - Bellman-Ford và Dijkstra (S11 ¶324-325) | Tái gán trọng số để tính mọi cặp đường đi | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd07"></a>W08-SD07 | Samsung D - Trục (S11 ¶327-328) | Tiền xử lý tuyến tính, trả khoảng cách hằng số | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd08"></a>W08-SD08 | Samsung D - Lưới (S11 ¶330-331) | Đường đi có tổng trọng số nhỏ nhất trên lưới, hai chế độ | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd09"></a>W08-SD09 | Samsung D - Monotonic (S11 ¶333-334) | Tìm đường ngắn nhất đơn điệu đơn | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd10"></a>W08-SD10 | Samsung D - Bitonic (S11 ¶336-339) | Tìm đường ngắn nhất bitonic đơn | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd11"></a>W08-SD11 | Samsung D - Critical edge (S11 ¶341-342) | Tìm cạnh làm tăng mạnh nhất khoảng cách s-t | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd12"></a>W08-SD12 | Samsung D - Bellman-Ford nhanh (S11 ¶344-346) | Thiết kế đường đi đơn nguồn cho trọng số nguyên bị chặn | Ngoài phạm vi | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w08-sd13"></a>W08-SD13 | Samsung D - Hoạt hình (S11 ¶348-349) | Hoạt hình cây đường đi Dijkstra | Ngoài phạm vi | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

**Bài còn thiếu hoặc chưa xác minh.** [W08-Q01](#w08-q01), [W08-Q02](#w08-q02).

### Week 09 - Symbol Table, Binary Search Tree

- **Tài liệu đề bài.** Bài tập. BST, Balanced Trees. S07 [3.2. Binary Search Trees and Balanced Search Trees.docx](<Assignments/Đề bài/3.2. Binary Search Trees and Balanced Search Trees.docx>).
- **Yêu cầu nộp.** Hoàn thành ít nhất 2 bài trong BST, Balanced Trees và nộp GitHub. Xét phần BST thuộc W09.
- **Độ phủ.** Theory 12/20 (60.00%) và Code 7/11 (63.64%).
- **Kết luận.** Đạt local - 19 bài hợp lệ hoàn thành, ngưỡng 2.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w09-q01"></a>W09-Q01 | COS226 f24 4c (S07 ¶010-012) | Cây trong hình có phải BST hợp lệ | Bài chính / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (Câu 1) | Đúng hai vi phạm so với gốc 25 ở các nút 28 và 20. |
| <a id="w09-g01"></a>W09-G01 | Goodrich 1 (S07 ¶048) | Vẽ BST sau khi chèn A B C D E | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (Goodrich Bài 1) | Vẽ đường con phải A đến E. |
| <a id="w09-g02"></a>W09-G02 | Goodrich 2 (S07 ¶049) | Vẽ BST sau từng lần chèn 30, 40, 24, 58, 48, 26, 11, 13 | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (Goodrich Bài 2) | Đủ tám trạng thái BST theo thứ tự chèn đã cho. |
| <a id="w09-g04"></a>W09-G04 | Goodrich 4 (S07 ¶051) | Phản ví dụ BST không phụ thuộc thứ tự chèn | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (Goodrich Bài 4) | Hai thứ tự của cùng tập ba khóa cho cây khác nhau. |
| <a id="w09-3.2.1"></a>W09-3.2.1 | 3.2.1 (S07 ¶072) | Dựng BST EASYQUESTION và đếm so sánh | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.1) | Đúng cây, 28 lần compareTo và cập nhật key lặp. |
| <a id="w09-3.2.2"></a>W09-3.2.2 | 3.2.2 (S07 ¶073) | Dựng BST AXCSERH và sáu thứ tự xấu nhất | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.2) | Có cây AXCSERH, đặc trưng chọn cực trị ở mỗi bước và sáu thứ tự cho chiều cao 6. |
| <a id="w09-3.2.3"></a>W09-3.2.3 | 3.2.3 (S07 ¶074) | Năm thứ tự tạo BST dạng tốt nhất | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.3) | Có cây cân bằng cao 2 và năm lịch chèn hợp lệ. |
| <a id="w09-3.2.4"></a>W09-3.2.4 | 3.2.4 (S07 ¶075-080) | Nhận diện chuỗi tìm key 5 không thể có | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.4) | Áp dụng cận tổ tiên cho từng chuỗi và trả lời cả bản local in 53 lẫn trường hợp hiệu đính thành 5. |
| <a id="w09-3.2.5"></a>W09-3.2.5 | 3.2.5 (S07 ¶081) | Chọn thứ tự chèn BST từ tần suất truy cập ước tính | Nâng cao/tùy chọn / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.9"></a>W09-3.2.9 | 3.2.9 (S07 ¶085) | Liệt kê dạng BST với 2 đến 6 key | Luyện thêm / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.11"></a>W09-3.2.11 | 3.2.11 (S07 ¶087) | Đếm cây và thứ tự chèn ở chiều cao cực đại | Nâng cao/tùy chọn / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.15"></a>W09-3.2.15 | 3.2.15 (S07 ¶104-111) | Trace sáu thao tác trên BST trong hình | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.15) | Có thứ tự nút thăm và kết quả của sáu truy vấn theo hình và cài đặt BST. |
| <a id="w09-3.2.16"></a>W09-3.2.16 | 3.2.16 (S07 ¶112) | Chứng minh external path length trừ internal là 2N | Nâng cao/tùy chọn / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.17"></a>W09-3.2.17 | 3.2.17 (S07 ¶113) | Xóa các key theo thứ tự chèn của 3.2.1 | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.17) | Vết xóa Hibbard theo 12 lần xuất hiện, kể cả E và S lặp. |
| <a id="w09-3.2.18"></a>W09-3.2.18 | 3.2.18 (S07 ¶114) | Xóa các key theo thứ tự alphabet | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.18) | Vết xóa Hibbard theo alphabet của 10 khóa phân biệt. |
| <a id="w09-3.2.19"></a>W09-3.2.19 | 3.2.19 (S07 ¶115) | Xóa lặp key ở gốc | Luyện thêm / ứng viên nộp | THEORY | COMPLETE | [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.19) | Vết xóa gốc 10 bước đến khi cây rỗng. |
| <a id="w09-3.2.20"></a>W09-3.2.20 | 3.2.20 (S07 ¶116) | Chứng minh chi phí truy vấn keys(lo, hi) | Nâng cao/tùy chọn / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.22"></a>W09-3.2.22 | 3.2.22 (S07 ¶118) | Chứng minh tính chất successor và predecessor | Nâng cao/tùy chọn / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.23"></a>W09-3.2.23 | 3.2.23 (S07 ¶119) | Kiểm tra tính hoán vị của delete | Luyện thêm / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.24"></a>W09-3.2.24 | 3.2.24 (S07 ¶120) | Cận dưới số so sánh khi dựng BST | Nâng cao/tùy chọn / ứng viên nộp | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w09-b01"></a>W09-B01 | Bài 1 (S07 ¶020-022) | Chạy BST.java với dữ liệu test | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 09/bai1/BST.java](<Assignments/Week 09/bai1/BST.java>) (main), [Week 09/bai1/tinyST.txt](<Assignments/Week 09/bai1/tinyST.txt>) | Chạy lại client, đúng level order và bảng key-value inorder. Đây là bài thực hành trên code mẫu. |
| <a id="w09-b03"></a>W09-B03 | Bài 3 (S07 ¶024-028) | BST Insertion | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 09/bai3/BinarySearchTreeInsertion.java](<Assignments/Week 09/bai3/BinarySearchTreeInsertion.java>) (insert) | Cài bằng vòng lặp, một trong hai phương pháp được gợi ý. |
| <a id="w09-b04"></a>W09-B04 | Bài 4 (S07 ¶030-032) | BST Lowest Common Ancestor | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 09/bai4/BinarySearchTreeLowestCommonAncestor.java](<Assignments/Week 09/bai4/BinarySearchTreeLowestCommonAncestor.java>) (lca) | Đi xuống cây theo so sánh hai key. Đệ quy là gợi ý. |
| <a id="w09-b05"></a>W09-B05 | Bài 5 (S07 ¶034-043) | Is This a Binary Search Tree? | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 09/bai5/IsBinarySearchTree.java](<Assignments/Week 09/bai5/IsBinarySearchTree.java>) (checkBST) | Kiểm tra cận toàn cây, chống trùng và dùng cận long để chứa cả hai biên int. |
| <a id="w09-3.2.6"></a>W09-3.2.6 | 3.2.6 (S07 ¶082) | Cài height tuyến tính và height lưu trong nút | Luyện thêm / ứng viên nộp | CODE | COMPLETE | [Week 09/bai1/BST.java](<Assignments/Week 09/bai1/BST.java>) (height, heightCached, update), [Week 09/bai1/TestBST.java](<Assignments/Week 09/bai1/TestBST.java>), [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.6 và 3.2.7) | Cả bản duyệt và bản cache height. Kiểm sau đặt/xóa khóa, gồm xóa nút hai con và cây rỗng. |
| <a id="w09-3.2.7"></a>W09-3.2.7 | 3.2.7 (S07 ¶083) | Cài hai phiên bản avgCompares() | Luyện thêm / ứng viên nộp | CODE | COMPLETE | [Week 09/bai1/BST.java](<Assignments/Week 09/bai1/BST.java>) (avgCompares, avgComparesCached, update), [Week 09/bai1/TestBST.java](<Assignments/Week 09/bai1/TestBST.java>), [Week 09/BSTTheory.md](<Assignments/Week 09/BSTTheory.md>) (3.2.6 và 3.2.7) | Có cả traversals và cache tổng độ sâu bằng long. Kiểm cố định và 2.000 thao tác ngẫu nhiên. |
| <a id="w09-3.2.8"></a>W09-3.2.8 | 3.2.8 (S07 ¶084) | Hàm optCompares cho BST cân bằng hoàn hảo | Luyện thêm / ứng viên nộp | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.10"></a>W09-3.2.10 | 3.2.10 (S07 ¶086) | Viết TestBST.java bao phủ 10 phép toán | Luyện thêm / ứng viên nộp | CODE | COMPLETE | [Week 09/bai1/TestBST.java](<Assignments/Week 09/bai1/TestBST.java>) (main, randomized) | Đủ API được yêu cầu. Test cố định và đối chiếu thứ tự với TreeMap trong 2.000 cập nhật. |
| <a id="w09-3.2.13"></a>W09-3.2.13 | 3.2.13 (S07 ¶088-102) | get và put không đệ quy | Nâng cao/tùy chọn / ứng viên nộp | CODE | NOT_STARTED | [Week 09/bai3/BinarySearchTreeInsertion.java](<Assignments/Week 09/bai3/BinarySearchTreeInsertion.java>) (insert) | Lõi chèn tập khóa của Bài 3 thiếu get và chưa cập nhật size/value của symbol table. |
| <a id="w09-3.2.14"></a>W09-3.2.14 | 3.2.14 (S07 ¶103) | min, max, floor, ceiling, rank, select không đệ quy | Nâng cao/tùy chọn / ứng viên nộp | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w09-3.2.21"></a>W09-3.2.21 | 3.2.21 (S07 ¶117) | randomKey thời gian theo chiều cao | Nâng cao/tùy chọn / ứng viên nộp | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

**Bài còn thiếu hoặc chưa xác minh.** [W09-3.2.5](#w09-3.2.5), [W09-3.2.8](#w09-3.2.8), [W09-3.2.9](#w09-3.2.9), [W09-3.2.11](#w09-3.2.11), [W09-3.2.13](#w09-3.2.13), [W09-3.2.14](#w09-3.2.14), [W09-3.2.16](#w09-3.2.16), [W09-3.2.20](#w09-3.2.20), [W09-3.2.21](#w09-3.2.21), [W09-3.2.22](#w09-3.2.22), [W09-3.2.23](#w09-3.2.23), [W09-3.2.24](#w09-3.2.24).

W09-B03 và W09-B04 là một cặp hợp lệ. Cả hai API đã chạy kiểm thử.

### Week 10 - Balanced Search Trees

- **Tài liệu đề bài.** Bài tập. BST, Balanced Trees. S07 [3.2. Binary Search Trees and Balanced Search Trees.docx](<Assignments/Đề bài/3.2. Binary Search Trees and Balanced Search Trees.docx>).
- **Yêu cầu nộp.** Có W10-Baitap. Số tối thiểu UNKNOWN.
- **Độ phủ.** Theory 16/27 (59.26%) và Code 1/1 (100.00%).
- **Kết luận.** UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w10-q02"></a>W10-Q02 | COS226 f24 5 (S07 ¶014-018) | Chuyển LLRB sang cây 2-3 | Bài chính | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (Câu 2) | Đáp án B, đúng các nhóm nối đỏ. |
| <a id="w10-g05"></a>W10-G05 | Goodrich 5 (S07 ¶052) | Phản ví dụ thứ tự chèn trong Red-Black Tree | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-g06"></a>W10-G06 | Goodrich 6 (S07 ¶053) | Phản ví dụ thứ tự chèn vào cây 2-3 | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (Goodrich Bài 6) | Hai thứ tự của bốn khóa cho gốc và cây khác nhau. |
| <a id="w10-g07"></a>W10-G07 | Goodrich 7 (S07 ¶054-056) | Vẽ cây 2-3 15 key tối thiểu và tối đa số nút | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-g08"></a>W10-G08 | Goodrich 8 (S07 ¶057-059) | Dựng 2-3 và Red-Black từ chuỗi đã cho | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (Goodrich Bài 8) | Vẽ song song cây 2-3 và LLRB sau từng lần chèn. Đối chiếu các lần tách với nhóm link đỏ. |
| <a id="w10-g09"></a>W10-G09 | Goodrich 9 (S07 ¶060-064) | Chứng minh hoặc phản ví dụ cho bốn mệnh đề Red-Black | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-g10"></a>W10-G10 | Goodrich 10 (S07 ¶065-068) | Shared W09-W10 - chiều cao xấu nhất của ba loại cây 100.000 nút | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-g11"></a>W10-G11 | Goodrich 11 (S07 ¶069) | Sắp xếp bằng Red-Black Tree O(n log n) | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (Goodrich Bài 11) | Có xử lý key lặp, O(log n) khi chèn và O(n) khi xuất. |
| <a id="w10-g12"></a>W10-G12 | Goodrich 12 (S07 ¶070) | Shared W09-W10 - vì sao inorder cho cùng kết quả | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (Goodrich Bài 12) | Giải thích BST và Red-Black, bổ sung thứ tự cho nút hai khóa của cây 2-3. |
| <a id="w10-3.3.1"></a>W10-3.3.1 | 3.3.1 (S07 ¶121) | Vẽ cây 2-3 sau EASYQUTION | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (3.3.1) | Đúng các lần tách và cây cuối. |
| <a id="w10-3.3.2"></a>W10-3.3.2 | 3.3.2 (S07 ¶122) | Vẽ cây 2-3 sau YLPMXHCRAES | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTraces.java](<Assignments/Week 10/BalancedTreeTraces.java>) (main, printTwoThree) | Chạy sinh cây theo bậc và các nhóm khóa. Tính vào theory. |
| <a id="w10-3.3.3"></a>W10-3.3.3 | 3.3.3 (S07 ¶123) | Tìm thứ tự của SEARCHXM chèn ra cây 2-3 cao 1 | Luyện thêm | THEORY | COMPLETE | [Week 10/TwoThreeTree333.java](<Assignments/Week 10/TwoThreeTree333.java>) (main), [Week 10/BalancedTreeTraces.java](<Assignments/Week 10/BalancedTreeTraces.java>) (printTwoThree) | Thứ tự CEHRXAMS, gốc [E R] và ba lá ở độ sâu 1. |
| <a id="w10-3.3.4"></a>W10-3.3.4 | 3.3.4 (S07 ¶124) | Chứng minh cận chiều cao cây 2-3 | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (3.3.4) | Chứng minh số khóa tối thiểu và tối đa theo chiều cao, suy ra hai cận log. |
| <a id="w10-3.3.5"></a>W10-3.3.5 | 3.3.5 (S07 ¶123,125) | Vẽ các dạng cây 2-3 có 7 đến 10 key | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-3.3.6"></a>W10-3.3.6 | 3.3.6 (S07 ¶126) | Xác suất các dạng cây 2-3 khi chèn ngẫu nhiên | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-3.3.8"></a>W10-3.3.8 | 3.3.8 (S07 ¶127) | Mọi biểu diễn nút tứ phân qua link đỏ | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-3.3.9"></a>W10-3.3.9 | 3.3.9 (S07 ¶128-129) | Nhận diện cây đỏ đen trong bốn hình | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (3.3.9) | Chỉ iii và iv hợp lệ. Kiểm trực tiếp số nút đen theo các đường trong ảnh. |
| <a id="w10-3.3.10"></a>W10-3.3.10 | 3.3.10 (S07 ¶130) | Vẽ Red-Black Tree từ EASYQUTION | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTraces.java](<Assignments/Week 10/BalancedTreeTraces.java>) (main, printRedBlack) | Chạy tạo cây màu đỏ/đen, đối chiếu với 2-3 tương ứng. |
| <a id="w10-3.3.11"></a>W10-3.3.11 | 3.3.11 (S07 ¶131) | Vẽ Red-Black Tree từ YLPMXHCRAES | Luyện thêm | THEORY | COMPLETE | [Week 10/BalancedTreeTraces.java](<Assignments/Week 10/BalancedTreeTraces.java>) (main, printRedBlack) | Chạy tạo cây màu đỏ/đen, đối chiếu với thứ tự chèn. |
| <a id="w10-3.3.13"></a>W10-3.3.13 | 3.3.13 (S07 ¶132) | Độ cao Red-Black Tree có giảm khi chèn tăng dần không | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-3.3.14"></a>W10-3.3.14 | 3.3.14 (S07 ¶133) | Vẽ và giải thích Red-Black Tree chèn A đến K | Luyện thêm | THEORY | COMPLETE | [Week 10/RedBlackTree3314.java](<Assignments/Week 10/RedBlackTree3314.java>) (main), [Week 10/BalancedTreeTraces.java](<Assignments/Week 10/BalancedTreeTraces.java>) (printRedBlack) | Có cây có màu và giải thích xoay trái, tách nút tạm. |
| <a id="w10-3.3.15"></a>W10-3.3.15 | 3.3.15 (S07 ¶134) | Vẽ và giải thích Red-Black Tree chèn K đến A | Luyện thêm | THEORY | COMPLETE | [Week 10/RedBlackTree3315.java](<Assignments/Week 10/RedBlackTree3315.java>) (main), [Week 10/BalancedTreeTraces.java](<Assignments/Week 10/BalancedTreeTraces.java>) (printRedBlack) | Có cây có màu và giải thích xoay phải khi mắc hai link đỏ, tiếp đó lật màu. |
| <a id="w10-3.3.16"></a>W10-3.3.16 | 3.3.16 (S07 ¶133,135) | Vẽ đường tìm kiếm sau chèn n vào cây đỏ đen minh họa | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-3.3.17"></a>W10-3.3.17 | 3.3.17 (S07 ¶136) | So sánh hai cặp cây Red-Black và BST từ hai bộ 16 key | Luyện thêm | THEORY | COMPLETE | [Week 10/RedBlackVsBst3317.java](<Assignments/Week 10/RedBlackVsBst3317.java>) (main, compare), [Week 10/BalancedTreeTraces.java](<Assignments/Week 10/BalancedTreeTraces.java>) | Có BST level order, cây Red-Black có màu và chiều cao hai nhóm. Kết quả chiều cao lần lượt 15/4 và 4/4. |
| <a id="w10-3.3.19"></a>W10-3.3.19 | 3.3.19 (S07 ¶137) | Đếm số bit màu để biểu diễn các nút 5-8 nhánh | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w10-3.3.20"></a>W10-3.3.20 | 3.3.20 (S07 ¶138) | Tính internal path length của BST hoàn hảo | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 10/BalancedTreeTheory.md](<Assignments/Week 10/BalancedTreeTheory.md>) (3.3.20) | Cộng độ sâu theo tầng và rút gọn theo N. |
| <a id="w10-3.3.22"></a>W10-3.3.22 | 3.3.22 (S07 ¶139) | Tìm trường hợp BST thấp hơn Red-Black Tree hoặc chứng minh không có | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w10-b06"></a>W10-B06 | Bài 6 (S07 ¶044-045) | Self Balancing Tree, chèn AVL | Bài chính | CODE | COMPLETE | [Week 10/bai6/SelfBalancingTree.java](<Assignments/Week 10/bai6/SelfBalancingTree.java>) (insert, rebalance) | Giữ ht và cân bằng bằng xoay đơn hoặc xoay kép. |

**Bài còn thiếu hoặc chưa xác minh.** [W10-G05](#w10-g05), [W10-G07](#w10-g07), [W10-G09](#w10-g09), [W10-G10](#w10-g10), [W10-3.3.5](#w10-3.3.5), [W10-3.3.6](#w10-3.3.6), [W10-3.3.8](#w10-3.3.8), [W10-3.3.13](#w10-3.3.13), [W10-3.3.16](#w10-3.3.16), [W10-3.3.19](#w10-3.3.19), [W10-3.3.22](#w10-3.3.22).

### Week 11 - Hash Table

- **Tài liệu đề bài.** Bài tập. Bảng băm. S08 [3.4. Hash Tables - Bảng băm.docx](<Assignments/Đề bài/3.4. Hash Tables - Bảng băm.docx>).
- **Yêu cầu nộp.** Chọn 2 trong 3 để nộp GitHub. Bài 4 Pairs dùng hash, Bài 5 Missing Numbers đủ ba cách kèm phân tích, Bài 6 Running Median dùng BST.
- **Độ phủ.** Theory 10/16 (62.50%) và Code 6/9 (66.67%).
- **Kết luận.** Đạt local - 3 bài hợp lệ hoàn thành, ngưỡng 2.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w11-q01"></a>W11-Q01 | COS226 f25 1a (S08 ¶007-019) | Bộ nhớ LinearProbingHashST với quy tắc resize | Bài chính | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (Câu COS226 f25 1a) | Đúng hạng chính 96n byte và giải thích giới hạn tải. |
| <a id="w11-b02"></a>W11-B02 | Bài 2 (S08 ¶024-037) | Trace max-heap, BST và một cây tìm kiếm cân bằng | Bài chính | THEORY | COMPLETE | [Week 11/bai2/TreeTraces.md](<Assignments/Week 11/bai2/TreeTraces.md>) (ý a-c) | Có tất cả trạng thái chèn và xóa, dùng AVL cho lựa chọn cây cân bằng. |
| <a id="w11-b03"></a>W11-B03 | Bài 3 (S08 ¶039-053) | Trace chèn và tìm trên hai bảng băm độ dài 17 | Bài chính | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (Bài 3 - Vết bảng băm) | Giả định h(k)=k mod 17, có va chạm, wraparound và tìm thất bại. |
| <a id="w11-3.4.1"></a>W11-3.4.1 | 3.4.1 (S08 ¶090) | Trace separate chaining cho EASYQUTION, M=5 | Luyện thêm | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (3.4.1) | Đủ thứ tự chèn, bucket và trạng thái dây nối cho M=5. |
| <a id="w11-3.4.5"></a>W11-3.4.5 | 3.4.5 (S08 ¶094-097) | hashCode luôn trả 17 có hợp lệ không | Luyện thêm | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (3.4.5) | Đúng hợp đồng hashCode và giải thích suy giảm chi phí tra cứu. |
| <a id="w11-3.4.6"></a>W11-3.4.6 | 3.4.6 (S08 ¶098) | Chứng minh mỗi bit có thể ảnh hưởng hàm băm mod nguyên tố | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w11-3.4.7"></a>W11-3.4.7 | 3.4.7 (S08 ¶099) | Đánh giá băm đồng dư với M hợp số | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w11-3.4.8"></a>W11-3.4.8 | 3.4.8 (S08 ¶100) | Ước lượng danh sách rỗng theo N | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w11-3.4.10"></a>W11-3.4.10 | 3.4.10 (S08 ¶102) | Trace linear probing hai kích thước M=16 và M=10 | Luyện thêm | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (3.4.10) | Đủ mảng và các lượt dò với cả M=16 và M=10, kể cả wraparound. |
| <a id="w11-3.4.11"></a>W11-3.4.11 | 3.4.11 (S08 ¶103) | Trace linear probing với resize từ M=4 | Luyện thêm | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (3.4.11) | Đúng vị trí sau các lần tăng lên 8, 16 và 32 theo ngưỡng của đề. |
| <a id="w11-3.4.13"></a>W11-3.4.13 | 3.4.13 (S08 ¶104-108) | Kịch bản chi phí kỳ vọng tuyến tính khi tìm thành công | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w11-3.4.14"></a>W11-3.4.14 | 3.4.14 (S08 ¶109) | Kịch bản tương tự khi truy vấn không thành công | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w11-3.4.15"></a>W11-3.4.15 | 3.4.15 (S08 ¶110) | Số so sánh xấu nhất khi chèn N key với resize | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (3.4.15) | Cận dưới bằng va chạm đồng nhất. Cận trên tính cả chi phí rehash trên các cỡ tăng gấp đôi. |
| <a id="w11-3.4.23"></a>W11-3.4.23 | 3.4.23 (S08 ¶112-117) | Chứng minh hoán vị ký tự va chạm băm khi R=256, M=255 | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (3.4.23) | Chứng minh kết quả chỉ phụ thuộc tổng mã ký tự modulo 255. |
| <a id="w11-3.4.24"></a>W11-3.4.24 | 3.4.24 (S08 ¶119-120) | So sánh bộ nhớ ba cấu trúc với khóa double | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w11-b01"></a>W11-B01 | Bài 1 (S08 ¶021-023) | Chạy separate chaining và linear probing với dữ liệu test | Bài chính | CODE | COMPLETE | [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (Bài 1 - Chạy thử hai bảng băm), [Week 09/bai1/tinyST.txt](<Assignments/Week 09/bai1/tinyST.txt>) | Chạy lại hai lớp mẫu và so khớp cả thứ tự khóa lẫn cặp key-value. |
| <a id="w11-b04"></a>W11-B04 | Bài 4 (S08 ¶055-061) | Pairs bắt buộc dùng HashSet hoặc HashTable | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 11/bai4/Pairs.java](<Assignments/Week 11/bai4/Pairs.java>) (main) | Đạt mẫu và ca cận int. Dùng khóa phân biệt và cộng bằng long. |
| <a id="w11-b06"></a>W11-B06 | Bài 6 (S08 ¶078-087) | Running Median bắt buộc dùng BST | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 11/bai6/RunningMedian.java](<Assignments/Week 11/bai6/RunningMedian.java>) (main, Entry) | Hai TreeSet có khóa phụ chỉ số, xử lý lặp và trung vị âm .5. Mẫu và biên int đạt. |
| <a id="w11-3.4.2"></a>W11-3.4.2 | 3.4.2 (S08 ¶091) | Sửa SeparateChainingHashST để dùng node trực tiếp | Luyện thêm | CODE | COMPLETE | [Week 11/3.4.9/SeparateChainingHashST.java](<Assignments/Week 11/3.4.9/SeparateChainingHashST.java>) (Node, keys, resize) | Dùng node trực tiếp, có API bảng tra cứu và resize. Kiểm xung đột, cập nhật, duyệt key và co/giãn bảng với HashMap làm đối chứng. |
| <a id="w11-3.4.3"></a>W11-3.4.3 | 3.4.3 (S08 ¶092) | Lưu số entry lúc thêm key, xóa các key vượt ngưỡng | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w11-3.4.4"></a>W11-3.4.4 | 3.4.4 (S08 ¶093) | Tìm perfect hash có M nhỏ nhất | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w11-3.4.9"></a>W11-3.4.9 | 3.4.9 (S08 ¶101) | Cài delete cho SeparateChainingHashST | Luyện thêm | CODE | COMPLETE | [Week 11/3.4.9/SeparateChainingHashST.java](<Assignments/Week 11/3.4.9/SeparateChainingHashST.java>) (delete) | Gỡ đầu bucket hoặc nút giữa nhánh va chạm. Không giảm size khi key vắng. |
| <a id="w11-3.4.22"></a>W11-3.4.22 | 3.4.22 (S08 ¶111) | Cài hashCode của Point2D, Interval, Interval2D và Date | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w11-b05"></a>W11-B05 | Bài 5 (S08 ¶063-076) | Missing Numbers bằng ba cách, kèm phân tích | Bài chính / ứng viên nộp | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 11/bai5/MissingNumbersHashMap.java](<Assignments/Week 11/bai5/MissingNumbersHashMap.java>), [Week 11/bai5/MissingNumbersSorting.java](<Assignments/Week 11/bai5/MissingNumbersSorting.java>), [Week 11/bai5/MissingNumbersCountingSort.java](<Assignments/Week 11/bai5/MissingNumbersCountingSort.java>), [Week 11/HashTableTheory.md](<Assignments/Week 11/HashTableTheory.md>) (Bài 5 - So sánh ba cách tìm Missing Numbers) | Ba chương trình đều đạt mẫu và ca lặp có miền kề biên rộng 100. Đủ phân tích thời gian và bộ nhớ. |

**Bài còn thiếu hoặc chưa xác minh.** [W11-3.4.3](#w11-3.4.3), [W11-3.4.4](#w11-3.4.4), [W11-3.4.6](#w11-3.4.6), [W11-3.4.7](#w11-3.4.7), [W11-3.4.8](#w11-3.4.8), [W11-3.4.13](#w11-3.4.13), [W11-3.4.14](#w11-3.4.14), [W11-3.4.22](#w11-3.4.22), [W11-3.4.24](#w11-3.4.24).

Cả B04, B05, B06 đều đạt. B05 tính một lần cho ba phương pháp và phần phân tích.

### Week 12 - Shortest Paths

- **Tài liệu đề bài.** Bài tập. Shortest paths. S10 [4.4. Shortest Paths.docx](<Assignments/Đề bài/4.4. Shortest Paths.docx>).
- **Yêu cầu nộp.** Cải tiến Floyd để lưu vết đường đi.
- **Độ phủ.** Theory 6/7 (85.71%) và Code 5/5 (100.00%).
- **Kết luận.** Đạt local - 1 bài hợp lệ hoàn thành, ngưỡng 1.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w12-4.4.1"></a>W12-4.4.1 | 4.4.1 (S10 ¶020) | Cộng cùng một hằng số vào trọng số cạnh | Luyện thêm | THEORY | COMPLETE | [Week 12/ShortestPathTheory.md](<Assignments/Week 12/ShortestPathTheory.md>) (4.4.1) | Phản ví dụ đổi thứ tự hai đường đi có số cạnh khác nhau. |
| <a id="w12-4.4.4"></a>W12-4.4.4 | 4.4.4 (S10 ¶022) | Vẽ cây, edgeTo và distTo khi xóa 7, rồi đảo cạnh | Luyện thêm | THEORY | COMPLETE | [Week 12/ShortestPathTheory.md](<Assignments/Week 12/ShortestPathTheory.md>) (4.4.4) | Các khoảng cách và cạnh cha đúng ở cả hai biến thể tinyEWD. |
| <a id="w12-4.4.5"></a>W12-4.4.5 | 4.4.5 (S10 ¶023) | Các cây đường đi ngắn nhất từ 2 khi đảo 0→2 | Luyện thêm | THEORY | COMPLETE | [Week 12/ShortestPathTheory.md](<Assignments/Week 12/ShortestPathTheory.md>) (4.4.5) | Dữ liệu trong ảnh chỉ có một cha tối ưu cho mỗi đỉnh. Bảng so đủ ứng viên và chỉ ra yêu cầu hai cây không thể đạt với dữ liệu đó. |
| <a id="w12-4.4.6"></a>W12-4.4.6 | 4.4.6 (S10 ¶024) | Trace Dijkstra trong đồ thị đã đảo 0→2 | Luyện thêm | THEORY | COMPLETE | [Week 12/ShortestPathTheory.md](<Assignments/Week 12/ShortestPathTheory.md>) (4.4.6) | Đúng thứ tự rút đỉnh và các cập nhật giảm khoảng cách. |
| <a id="w12-4.4.9"></a>W12-4.4.9 | 4.4.9 (S10 ¶027-028) | Sửa bảng khoảng cách bốn thành phố và lập bảng đường đi | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w12-4.4.11"></a>W12-4.4.11 | 4.4.11 (S10 ¶029) | Bộ nhớ EdgeWeightedDigraph danh sách kề | Luyện thêm | THEORY | COMPLETE | [Week 12/ShortestPathTheory.md](<Assignments/Week 12/ShortestPathTheory.md>) (4.4.11) | Đúng hạng 44V + 64E cho bản giữ indegree và 40V + 64E cho bản giản lược. |
| <a id="w12-4.4.13"></a>W12-4.4.13 | 4.4.13 (S10 ¶030) | Trace Dijkstra từ 0 khi xóa 5→7 | Luyện thêm | THEORY | COMPLETE | [Week 12/ShortestPathTheory.md](<Assignments/Week 12/ShortestPathTheory.md>) (4.4.13) | Đủ thứ tự rút đỉnh, relax thành công và cây kết quả. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w12-floyd"></a>W12-FLOYD | Canvas W12 (Canvas) | Cải tiến Floyd-Warshall để lưu vết và dựng lại đường đi | Bài chính / ứng viên nộp | CODE | COMPLETE | [Week 12/floyd/FloydWarshallPaths.java](<Assignments/Week 12/floyd/FloydWarshallPaths.java>) (computeDistances, path, markNegativeCycles) | Mảng next cập nhật khi relax. Đạt đường 0-1-2-3 qua cạnh âm, cạnh song song, tự tới mình, không tới được và chu trình âm ở thành phần khác. |
| <a id="w12-b01"></a>W12-B01 | Bài 1 (S10 ¶004-018) | Dijkstra Shortest Reach 2 | Bài chính | CODE | COMPLETE | [Week 12/bai1/DijkstraShortestReach.java](<Assignments/Week 12/bai1/DijkstraShortestReach.java>) (shortestReach) | Dùng priority queue lười và loại bản ghi cũ. Ca cạnh song song, đường vòng ngắn hơn và đỉnh cô lập đạt. |
| <a id="w12-4.4.3"></a>W12-4.4.3 | 4.4.3 (S10 ¶021) | EdgeWeightedDigraph dạng ma trận, bỏ qua cạnh song song | Luyện thêm | CODE | COMPLETE | [Week 12/4.4.3/EdgeWeightedDigraph.java](<Assignments/Week 12/4.4.3/EdgeWeightedDigraph.java>) (addEdge, adj) | Ma trận có NaN đánh dấu vắng cạnh, giữ cạnh đầu và chỉ đếm một lần mỗi cặp. |
| <a id="w12-4.4.7"></a>W12-4.4.7 | 4.4.7 (S10 ¶025) | DijkstraSP trả đường đi đơn ngắn thứ hai | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 12/4.4.7/SecondShortestPath.java](<Assignments/Week 12/4.4.7/SecondShortestPath.java>) (secondPathTo) | Thử bỏ từng cạnh của đường thứ nhất. Đạt ca hai đường đồng độ dài, đường duy nhất và không tới được. |
| <a id="w12-4.4.8"></a>W12-4.4.8 | 4.4.8 (S10 ¶026) | Tính đường kính có hướng bằng DijkstraSP | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 12/4.4.8/DirectedGraphDiameter.java](<Assignments/Week 12/4.4.8/DirectedGraphDiameter.java>) (diameter) | Lấy max trong các cặp nối được. Ca có đỉnh chỉ tới được một chiều và cặp không tới kiểm tra quy ước. |

**Bài còn thiếu hoặc chưa xác minh.** [W12-4.4.9](#w12-4.4.9).

File Floyd có trong snapshot main. Thông tin Canvas cung cấp chưa nêu cách nộp.

### Week 13 - Undirected Graphs, DFS, BFS, Directed Graphs, Topological Sort

- **Tài liệu đề bài.** Bài tập. Đồ thị và Bài tập. Đồ thị (tiếp). S09 [4.1. Graphs.docx](<Assignments/Đề bài/4.1. Graphs.docx>).
- **Yêu cầu nộp.** Có W13-Baitap. Số tối thiểu UNKNOWN.
- **Độ phủ.** Theory 12/20 (60.00%) và Code 10/16 (62.50%).
- **Kết luận.** UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ.

#### Lý thuyết

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w13-4.1.1"></a>W13-4.1.1 | 4.1.1 (S09 ¶084) | Cận số cạnh đồ thị vô hướng không song song | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.1.2"></a>W13-4.1.2 | 4.1.2 (S09 ¶084-085) | Danh sách kề tinyGex2 | Luyện thêm | THEORY | COMPLETE | [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.2) | Đúng 12 đỉnh và thứ tự thêm đầu của Bag. |
| <a id="w13-4.1.9"></a>W13-4.1.9 | 4.1.9 (S09 ¶088) | Trace DFS từ 0 và cây edgeTo | Luyện thêm | THEORY | COMPLETE | [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.9) | Thứ tự 0, 5, 10, 3, 6, 2 khớp tinyGex2; hình minh họa dưới đề dùng đồ thị khác. |
| <a id="w13-4.1.11"></a>W13-4.1.11 | 4.1.11 (S09 ¶090) | Trace BFS từ 0 và cây edgeTo | Luyện thêm | THEORY | COMPLETE | [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.11) | Đúng các lần đưa vào queue và cha của từng đỉnh được thăm. |
| <a id="w13-4.1.12"></a>W13-4.1.12 | 4.1.12 (S09 ¶091) | Suy khoảng cách hai đỉnh từ BFS tree | Luyện thêm | THEORY | COMPLETE | [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.12) | Có cả cận dưới, cận trên và ví dụ cây giữ nguyên nhưng khoảng cách thay đổi. |
| <a id="w13-4.1.14"></a>W13-4.1.14 | 4.1.14 (S09 ¶093) | Thay queue bằng stack có còn bảo đảm đường ngắn nhất | Luyện thêm | THEORY | COMPLETE | [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.14) | Có phản ví dụ đường ba cạnh được đánh dấu trước đường hai cạnh. |
| <a id="w13-4.1.19"></a>W13-4.1.19 | 4.1.19 (S09 ¶103) | Trace thành phần liên thông của tinyGex2 | Luyện thêm | THEORY | COMPLETE | [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.19) | Đúng ba thành phần và id, kể cả đỉnh 9 cô lập. |
| <a id="w13-4.1.20"></a>W13-4.1.20 | 4.1.20 (S09 ¶104) | Trace Cycle trên tinyGex2 và bậc tăng constructor | Luyện thêm | THEORY | COMPLETE | [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.20) | Có vết DFS, edgeTo và cạnh ngược từ tinyGex2. Chu trình khớp Cycle của algs4. |
| <a id="w13-4.1.27"></a>W13-4.1.27 | 4.1.27 (S09 ¶105) | Tính bộ nhớ của Graph theo V và E | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.1.28"></a>W13-4.1.28 | 4.1.28 (S09 ¶106) | Liệt kê đồ thị vô hướng không đồng cấu với 2-5 đỉnh | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.2.1"></a>W13-4.2.1 | 4.2.1 (S09 ¶134) | Cận số cạnh đồ thị có hướng không song song | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.2.2"></a>W13-4.2.2 | 4.2.2 (S09 ¶134-135) | Danh sách kề tinyDGex2 | Luyện thêm | THEORY | COMPLETE | [Week 13/DirectedGraphs.md](<Assignments/Week 13/DirectedGraphs.md>) (4.2.2) | Đúng hướng và thứ tự cạnh ra cả 12 đỉnh. |
| <a id="w13-4.2.8"></a>W13-4.2.8 | 4.2.8 (S09 ¶136) | Liệt kê đồ thị có hướng không đồng cấu với 2-5 đỉnh | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.2.10"></a>W13-4.2.10 | 4.2.10 (S09 ¶138) | Độ phủ các thứ tự tô pô có thể tạo qua DFS | Nâng cao/tùy chọn | THEORY | COMPLETE | [Week 13/DirectedGraphs.md](<Assignments/Week 13/DirectedGraphs.md>) (4.2.10) | Chứng minh chọn thứ tự vòng ngoài DFS ngược thứ tự tô pô cần dựng. |
| <a id="w13-4.2.12"></a>W13-4.2.12 | 4.2.12 (S09 ¶139) | Đếm cạnh của transitive closure trên một đường đi | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.2.13"></a>W13-4.2.13 | 4.2.13 (S09 ¶140-141) | Tính transitive closure trên 10 đỉnh | Luyện thêm | THEORY | COMPLETE | [Week 13/DirectedGraphs.md](<Assignments/Week 13/DirectedGraphs.md>) (4.2.13) | Tính đủ 10 hàng cho cả hai cách đọc theo hướng của mũi tên và theo chữ vô hướng. |
| <a id="w13-4.2.14"></a>W13-4.2.14 | 4.2.14 (S09 ¶142) | Chứng minh SCC bất biến khi đảo cạnh | Nâng cao/tùy chọn | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.2.15"></a>W13-4.2.15 | 4.2.15 (S09 ¶143) | Mô tả các SCC trong DAG | Luyện thêm | THEORY | COMPLETE | [Week 13/DirectedGraphs.md](<Assignments/Week 13/DirectedGraphs.md>) (4.2.15) | Mỗi SCC có một đỉnh, chứng minh bằng mâu thuẫn chu trình. |
| <a id="w13-4.2.18"></a>W13-4.2.18 | 4.2.18 (S09 ¶144) | Bộ nhớ của Digraph theo V và E | Luyện thêm | THEORY | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |

#### Code

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w13-b01"></a>W13-B01 | Bài 1 (S09 ¶006-018) | Connected Cells in a Grid | Bài chính | CODE | COMPLETE | [Week 13/bai1/ConnectedCellsInGrid.java](<Assignments/Week 13/bai1/ConnectedCellsInGrid.java>) (largestRegion, countConnected) | BFS đánh dấu đúng 8 hướng. Ca vùng chỉ nối chéo đạt. Code dùng CLI riêng, template Drive là lựa chọn. |
| <a id="w13-b02"></a>W13-B02 | Bài 2 (S09 ¶019-033) | BFS Shortest Reach, cạnh dài 6 | Bài chính | CODE | COMPLETE | [Week 13/bai2/BFSShortestReach.java](<Assignments/Week 13/bai2/BFSShortestReach.java>) (findShortestReach, main) | Đúng nhiều truy vấn, không in nguồn và trả -1 khi không tới. |
| <a id="w13-g03"></a>W13-G03 | Lịch học (S09 ¶035-047) | Course Schedule | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 13/course-schedule/CourseSchedule.java](<Assignments/Week 13/course-schedule/CourseSchedule.java>) (canFinish) | Kahn kiểm tra hoàn thành được tất cả môn. Ca DAG và cycle đạt. |
| <a id="w13-g04"></a>W13-G04 | Phát hiện chu trình (S09 ¶050-052) | Detect Cycle in a Directed Graph, input edge list | Luyện thêm | CODE | COMPLETE | [Week 13/directed-cycle/Solution.java](<Assignments/Week 13/directed-cycle/Solution.java>) (isCyclic), [Week 13/DirectedGraphs.md](<Assignments/Week 13/DirectedGraphs.md>) (Bài làm thêm) | DFS lặp ba trạng thái. Nhận cặp cạnh theo DOCX và có overload danh sách kề. Đối chiếu 1.000 đồ thị và chạy chuỗi 100.000 đỉnh. |
| <a id="w13-g05"></a>W13-G05 | Kiểm tra cây nhị phân (S09 ¶054-059) | Validate Binary Tree Nodes qua hai mảng con | Luyện thêm | CODE | COMPLETE | [Week 13/validate-binary-tree/Solution.java](<Assignments/Week 13/validate-binary-tree/Solution.java>) (validateBinaryTreeNodes), [Week 13/DirectedGraphs.md](<Assignments/Week 13/DirectedGraphs.md>) (Bài làm thêm) | Kiểm cha duy nhất, gốc duy nhất và phủ tới mọi đỉnh. Đạt mẫu và 1.500 ca đối chiếu. |
| <a id="w13-g06"></a>W13-G06 | Tìm nút an toàn (S09 ¶062-078) | Find Eventual Safe States | Luyện thêm | CODE | COMPLETE | [Week 13/eventual-safe-states/Solution.java](<Assignments/Week 13/eventual-safe-states/Solution.java>) (eventualSafeNodes), [Week 13/DirectedGraphs.md](<Assignments/Week 13/DirectedGraphs.md>) (Bài làm thêm) | Trả danh sách tăng dần bằng cạnh đảo và bậc ra còn lại. Đạt mẫu và 1.000 ca đối chiếu. |
| <a id="w13-g07"></a>W13-G07 | Chu trình dài nhất (S09 ¶079-080) | Longest Cycle in a Graph có tối đa một cạnh ra | Luyện thêm | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-g08"></a>W13-G08 | Chu trình trên lưới (S09 ¶081-082) | Detect Cycles in 2D Grid theo màu và cạnh kề | Luyện thêm | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.1.3"></a>W13-4.1.3 | 4.1.3 (S09 ¶086) | Copy constructor Graph độc lập với bản gốc | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.1.4"></a>W13-4.1.4 | 4.1.4 (S09 ¶087) | Thêm hasEdge vào Graph | Luyện thêm | CODE | COMPLETE | [Week 13/4.1.4/Graph.java](<Assignments/Week 13/4.1.4/Graph.java>) (hasEdge) | Mở rộng lớp chuẩn, duyệt danh sách kề và kiểm tra đỉnh. |
| <a id="w13-4.1.13"></a>W13-4.1.13 | 4.1.13 (S09 ¶092) | Thêm distTo thời gian truy vấn O(1) cho BreadthFirstPaths | Nâng cao/tùy chọn | CODE | COMPLETE | [Week 13/4.1.13/BreadthFirstPaths.java](<Assignments/Week 13/4.1.13/BreadthFirstPaths.java>) (distTo, pathTo), [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.13) | Đếm số cạnh thay vì trọng số 6. Tiền xử lý BFS, trả distTo O(1) và so với algs4 trên 450 đồ thị. |
| <a id="w13-4.1.16"></a>W13-4.1.16 | 4.1.16 (S09 ¶094-101) | GraphProperties gồm eccentricity, diameter, radius và center | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.1.18"></a>W13-4.1.18 | 4.1.18 (S09 ¶102) | Thêm girth vào GraphProperties | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.1.29"></a>W13-4.1.29 | 4.1.29 (S09 ¶107) | Sửa Cycle cho self-loop và cạnh song song | Nâng cao/tùy chọn | CODE | NOT_STARTED | - | Chưa tìm thấy lời giải tương ứng. |
| <a id="w13-4.2.9"></a>W13-4.2.9 | 4.2.9 (S09 ¶137) | Kiểm tra một dãy có phải thứ tự tô pô | Luyện thêm | CODE | COMPLETE | [Week 13/4.2.9/TopologicalOrder.java](<Assignments/Week 13/4.2.9/TopologicalOrder.java>) (isTopologicalOrder) | Kiểm tra hoán vị và mọi cạnh. Đạt dãy đúng, sai và có đỉnh lặp. |

#### Hybrid và chưa phân loại

| ID | Số hiệu gốc | Tên bài | Phạm vi | Loại | Trạng thái | Minh chứng | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- | --- | --- |
| <a id="w13-4.1.10"></a>W13-4.1.10 | 4.1.10 (S09 ¶089) | Chứng minh và cài DFS tìm đỉnh bỏ đi vẫn liên thông | Nâng cao/tùy chọn | HYBRID | COMPLETE (theory COMPLETE, code COMPLETE) | [Week 13/4.1.10/RemovableVertex.java](<Assignments/Week 13/4.1.10/RemovableVertex.java>) (find), [Week 13/GraphTraces.md](<Assignments/Week 13/GraphTraces.md>) (4.1.10) | Chứng minh bằng lá cây khung DFS. Kiểm đỉnh trả về trên 450 đồ thị liên thông và xác nhận còn liên thông. |

**Bài còn thiếu hoặc chưa xác minh.** [W13-G07](#w13-g07), [W13-G08](#w13-g08), [W13-4.1.1](#w13-4.1.1), [W13-4.1.3](#w13-4.1.3), [W13-4.1.16](#w13-4.1.16), [W13-4.1.18](#w13-4.1.18), [W13-4.1.27](#w13-4.1.27), [W13-4.1.28](#w13-4.1.28), [W13-4.1.29](#w13-4.1.29), [W13-4.2.1](#w13-4.2.1), [W13-4.2.8](#w13-4.2.8), [W13-4.2.12](#w13-4.2.12), [W13-4.2.14](#w13-4.2.14), [W13-4.2.18](#w13-4.2.18).

## V. Đáp ứng yêu cầu nộp bài

Nhóm W03 dùng đúng bốn challenge đánh số 2-5. W04 xét các bài trong S04. W09 xét phần BST đúng chủ đề W09 trong file chung S07. Mẫu số ở cột số bài hợp lệ là tập ứng viên. Ngưỡng ở cột đáp ứng là số giảng viên yêu cầu.

Khi chụp snapshot nền, nhánh main trên GitHub trùng với commit 25a0526. Commit này chứa 116 file của snapshot trước triển khai. Các liên kết theo tuần xác nhận snapshot đó có trên GitHub. Số bài và trạng thái ở cột local lấy từ cây làm việc tại thời điểm kiểm thử. Biên nhận Canvas và thời điểm nộp vẫn chưa xác minh. [Commit nền](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/commit/25a05266ce097728e0f40149e535bf7dd5703ff4).

| Week | Yêu cầu chính thức | Số bài hợp lệ đã hoàn thành | Đáp ứng local | Minh chứng nộp GitHub | Phần còn thiếu |
| --- | --- | --- | --- | --- | --- |
| Week 01 | UNKNOWN - chưa có số bài nộp cụ thể. | UNKNOWN | UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. | [Week 01 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2001) | Thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. |
| Week 02 | Có W2-Bài tập. Số tối thiểu UNKNOWN. | UNKNOWN | UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. | [Week 02 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2002) | Thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. |
| Week 03 | Làm 2 trong 4 và tải lên GitHub. Nhóm đúng là Bài 2 Balanced Brackets, Bài 3 Queue Using Two Stacks, Bài 4 Simple Text Editor và Bài 5 Equal Stacks. | 4/4 | Đạt local - 4 bài hợp lệ hoàn thành, ngưỡng 2. | [Week 03 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2003) | Cả bốn bài đều đạt kiểm tra local. Ví dụ một cặp hợp lệ là W03-B02 và W03-B03. |
| Week 04 | Hoàn thành ít nhất 2 bài trong Elementary Sorts và nộp GitHub. | 11/17 | Đạt local - 11 bài hợp lệ hoàn thành, ngưỡng 2. | [Week 04 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2004) | W04-B01 và W04-B02 là một cặp hợp lệ. Có báo cáo, số liệu và kiểm thử. |
| Week 05 | Số bài nộp riêng UNKNOWN. Project CUTOFF có danh mục sản phẩm riêng. | UNKNOWN | UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. | [Week 05 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2005) | Thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. |
| Week 06 | Có W6-Baitap. Số tối thiểu UNKNOWN. | UNKNOWN | UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. | [Week 06 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2006) | Thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. |
| Week 07 | Có W7-Baitap. Số tối thiểu UNKNOWN. | UNKNOWN | UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. | [Week 07 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2007) | Thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. |
| Week 08 | Thi giữa kỳ. Canvas dặn xem các chủ đề liên quan trong tài liệu ôn tập. | N/A | N/A - tuần thi và ôn tập. | [Week 08 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2008) | Phạm vi ôn tập được báo riêng. |
| Week 09 | Hoàn thành ít nhất 2 bài trong BST, Balanced Trees và nộp GitHub. Xét phần BST thuộc W09. | 19/31 | Đạt local - 19 bài hợp lệ hoàn thành, ngưỡng 2. | [Week 09 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2009) | W09-B03 và W09-B04 là một cặp hợp lệ. Cả hai API đã chạy kiểm thử. |
| Week 10 | Có W10-Baitap. Số tối thiểu UNKNOWN. | UNKNOWN | UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. | [Week 10 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2010) | Thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. |
| Week 11 | Chọn 2 trong 3 để nộp GitHub. Bài 4 Pairs dùng hash, Bài 5 Missing Numbers đủ ba cách kèm phân tích, Bài 6 Running Median dùng BST. | 3/3 | Đạt local - 3 bài hợp lệ hoàn thành, ngưỡng 2. | [Week 11 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2011) | Cả B04, B05, B06 đều đạt. B05 tính một lần cho ba phương pháp và phần phân tích. |
| Week 12 | Cải tiến Floyd để lưu vết đường đi. | 1/1 | Đạt local - 1 bài hợp lệ hoàn thành, ngưỡng 1. | [Week 12 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2012) | File Floyd có trong snapshot main. Thông tin Canvas cung cấp chưa nêu cách nộp. |
| Week 13 | Có W13-Baitap. Số tối thiểu UNKNOWN. | UNKNOWN | UNKNOWN - thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. | [Week 13 trước triển khai ở 25a0526](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/tree/25a05266ce097728e0f40149e535bf7dd5703ff4/Assignments/Week%2013) | Thiếu số tối thiểu hoặc tiêu chí Canvas đầy đủ. |

## VI. Bài trùng lặp và đề dùng chung

| Trường hợp | Cách tính và căn cứ |
|---|---|
| S04 và S05, 2.1.1-2.1.8 | Tám câu cùng chuỗi đầu vào, câu hỏi và hình minh họa. Giữ W04-2.1.1 đến W04-2.1.8. S05 có thêm Mystery Sort, tính một lần ở W04 theo thuật toán và dẫn lời giải tại Week 05. |
| Shared W05-W06, các câu sort tổng hợp | W05-Q01, Q03, Q04, Q05 liên quan Mergesort và các sort khác. W06-Q06 có riêng ý 3-way Quicksort. Ba bảng nhận diện có mảng gốc và cột trung gian khác nhau. W05-Q05 có lời giải ở Week 06. |
| S05 Bài 1, Bài 8 và project | Intro dùng binary search nhưng đứng trong nhóm Bài 1 của tài liệu chung, tính W05. Bài 8 chuẩn bị Priority Queue tính W07, code ở Week 06. Project CUTOFF yêu cầu thực nghiệm Mergesort tự cài, khác benchmark Bài 2 dùng Merge từ algs4. |
| S02 và S03, phần Stack/Queue 1.4 | Một lần tính mỗi bài 1.4 được dẫn sang S02, đồng thời gộp lần nhắc 1.4.37 trong S03 và tham chiếu 1.4.35-36 trong 1.4.43. Hot or cold 1.4.34 xuất hiện qua dải tham chiếu và không dùng stack, ghi ngoài nhóm được chuyển. Số 1.2.29 giữ một ID chưa xác minh, với khả năng là lỗi gõ 1.4.29. |
| W03 Bài 3 và 1.4.27 | Cùng lời giải hai stack. HackerRank xét thao tác và stdout, giảng viên cho phép phương án queue riêng. Textbook đòi hai stack và số thao tác stack khấu hao hằng số. Ràng buộc khác nhau nên giữ hai đề. |
| W03 Bài 2 và 1.3.4 | Cùng lõi cân ngoặc, khác I/O (nhiều truy vấn YES/NO và một chuỗi true/false). Dẫn một lõi ở hai dòng với trạng thái khác. |
| W03 LinkedList tại lớp và về nhà | Một API, phần về nhà viết lại ba hàm bằng helper đệ quy. Chấm một bài gồm hai yêu cầu liên quan. |
| W04 Selection Sort và khảo sát Bài 2 | Lần đầu yêu cầu tự cài thuật toán. Bài 2 cho phép dùng mã mẫu, yêu cầu đo và so sánh. Giữ riêng hai yêu cầu, dùng chung cài đặt tự viết làm minh chứng. |
| W07 Bài 1, 2.4.1 và 2.4.6 | Một chương trình làm thí nghiệm cho Bài 1, tạo đáp án cho chuỗi khóa xóa của 2.4.1 và cung cấp một phần sự kiện cho vết đầy đủ của 2.4.6. Ba yêu cầu đầu ra khác nhau. |
| W07-B05 và W11-B06 | Cùng bài judge Running Median. Hai heap và phân tích cho W07, BST bắt buộc cho W11. Giữ hai ID. Hai file RunningMedian.java thực hiện hai thuật toán khác nhau. |
| W08 First One và W02-1.4.10 | Cùng ý tưởng tìm lần xuất hiện đầu tiên. W08 giới hạn mảng 0/1 và yêu cầu hoàn thành đúng khung với bất biến hai đầu. W02 dùng khóa tùy ý và trả tín hiệu vắng khóa. |
| W08 và tài liệu chính | Các phát biểu đúng/sai về sort, heap và resizing dùng kiến thức các tuần trước nhưng hỏi đầu vào hoặc tính chất khác. Phụ lục Samsung A-D kiểm kê riêng vì nằm ngoài phạm vi giữa kỳ. Không dùng nội dung này thay mẫu số Canvas W12-W13. |
| Shared W09-W10 | Một file S07 phân theo 3.2, 3.3 và AVL. Hai bài Goodrich chiều cao và inorder là W10-G10, W10-G12 và chỉ tính ở W10. Bài Goodrich vẽ ba key 1, 2, 3 là trường hợp N=3 của 3.2.9, gộp vào W09-3.2.9. |
| W13 - đồ thị và phần tiếp | S09 chứa cả đồ thị vô hướng và đồ thị có hướng. Các hình minh họa DFS/BFS giải sẵn bên dưới phần 4.1 sử dụng đồ thị 6 đỉnh và là tài liệu mẫu, còn 4.1.9 và 4.1.11 dùng tinyGex2 12 đỉnh. |
| Code trùng tên và lời giải lệch thư mục | Các Solution.java ở W04 thuộc bài khác nhau, biên dịch tách. Các minh chứng chính khác tuần là W04-MYSTERY tại Week 05, W05-Q05 tại Week 06 và W07-WARM tại Week 06. W05-B02 dùng BenchmarkData và InsertionSort ở Week 04. W11-B01 dùng tinyST.txt ở Week 09. |
| Nội dung ngoài ngân hàng | S02 1.3.5 đã có đáp án đầy đủ. S04 có code minh họa đo thời gian. S05 có hệ thức minh họa dưới 2.2.8, S07 có đáp án get() một phần, S09 có các hình lần bước mẫu, S10 cuối file có pseudocode/dòng nháp thiếu yêu cầu bài độc lập. Các danh mục HackerRank và LeetCode là liên kết luyện thêm mở. HelloWorld, lời giải H-index trong Week4_25021739.java, dữ liệu, tệp IDE và lib/algs4.jar không bổ sung bài vào mẫu số. |

## VII. Danh sách bài chưa hoàn thành

Sắp theo tuần. Trong từng tuần, bài PARTIAL xuất hiện trước bài chưa làm, sau đó ưu tiên bài chính và bài luyện. Các ngưỡng nộp đã biết đều đạt. Các bài chưa làm trong tập ứng viên là lựa chọn bổ sung.

### THEORY

- **Week 02** - [W02-1.4.14](#w02-1.4.14), [W02-1.4.19](#w02-1.4.19), [W02-1.4.23](#w02-1.4.23), [W02-1.4.24](#w02-1.4.24), [W02-1.4.25](#w02-1.4.25), [W02-1.4.26](#w02-1.4.26).
- **Week 03** - [W03-1.4.33](#w03-1.4.33), [W03-1.4.35](#w03-1.4.35), [W03-1.4.36](#w03-1.4.36).
- **Week 04** - [W04-2.1.1](#w04-2.1.1), [W04-2.1.2](#w04-2.1.2), [W04-2.1.3](#w04-2.1.3), [W04-2.1.4](#w04-2.1.4), [W04-2.1.5](#w04-2.1.5), [W04-2.1.8](#w04-2.1.8).
- **Week 06** - [W06-2.3.5](#w06-2.3.5), [W06-2.3.3](#w06-2.3.3), [W06-2.3.7](#w06-2.3.7), [W06-2.3.9](#w06-2.3.9), [W06-2.3.11](#w06-2.3.11), [W06-2.3.13](#w06-2.3.13).
- **Week 07** - [W07-2.4.8](#w07-2.4.8), [W07-2.4.9](#w07-2.4.9), [W07-2.4.11](#w07-2.4.11), [W07-2.4.12](#w07-2.4.12), [W07-2.4.13](#w07-2.4.13), [W07-2.4.14](#w07-2.4.14), [W07-2.4.15](#w07-2.4.15), [W07-2.4.16](#w07-2.4.16), [W07-2.4.17](#w07-2.4.17), [W07-2.4.18](#w07-2.4.18).
- **Week 08** - [W08-Q01](#w08-q01), [W08-Q02](#w08-q02).
- **Week 09** - [W09-3.2.9](#w09-3.2.9), [W09-3.2.23](#w09-3.2.23), [W09-3.2.5](#w09-3.2.5), [W09-3.2.11](#w09-3.2.11), [W09-3.2.16](#w09-3.2.16), [W09-3.2.20](#w09-3.2.20), [W09-3.2.22](#w09-3.2.22), [W09-3.2.24](#w09-3.2.24).
- **Week 10** - [W10-G05](#w10-g05), [W10-G07](#w10-g07), [W10-G10](#w10-g10), [W10-3.3.5](#w10-3.3.5), [W10-3.3.13](#w10-3.3.13), [W10-3.3.22](#w10-3.3.22), [W10-G09](#w10-g09), [W10-3.3.6](#w10-3.3.6), [W10-3.3.8](#w10-3.3.8), [W10-3.3.16](#w10-3.3.16), [W10-3.3.19](#w10-3.3.19).
- **Week 11** - [W11-3.4.6](#w11-3.4.6), [W11-3.4.7](#w11-3.4.7), [W11-3.4.8](#w11-3.4.8), [W11-3.4.13](#w11-3.4.13), [W11-3.4.14](#w11-3.4.14), [W11-3.4.24](#w11-3.4.24).
- **Week 12** - [W12-4.4.9](#w12-4.4.9).
- **Week 13** - [W13-4.1.1](#w13-4.1.1), [W13-4.1.27](#w13-4.1.27), [W13-4.1.28](#w13-4.1.28), [W13-4.2.1](#w13-4.2.1), [W13-4.2.8](#w13-4.2.8), [W13-4.2.12](#w13-4.2.12), [W13-4.2.18](#w13-4.2.18), [W13-4.2.14](#w13-4.2.14).

### CODE

- **Week 02** - [W02-1.4.15](#w02-1.4.15), [W02-1.4.18](#w02-1.4.18), [W02-1.4.20](#w02-1.4.20), [W02-1.4.22](#w02-1.4.22).
- **Week 03** - [W03-1.4.37](#w03-1.4.37), [W03-1.3.9](#w03-1.3.9), [W03-1.3.12](#w03-1.3.12), [W03-1.3.15](#w03-1.3.15), [W03-1.4.28](#w03-1.4.28), [W03-1.4.30](#w03-1.4.30), [W03-1.4.31](#w03-1.4.31), [W03-1.4.43](#w03-1.4.43).
- **Week 07** - [W07-B04](#w07-b04), [W07-2.4.19](#w07-2.4.19).
- **Week 09** - [W09-3.2.8](#w09-3.2.8), [W09-3.2.13](#w09-3.2.13), [W09-3.2.14](#w09-3.2.14), [W09-3.2.21](#w09-3.2.21).
- **Week 11** - [W11-3.4.3](#w11-3.4.3), [W11-3.4.4](#w11-3.4.4), [W11-3.4.22](#w11-3.4.22).
- **Week 13** - [W13-G07](#w13-g07), [W13-G08](#w13-g08), [W13-4.1.3](#w13-4.1.3), [W13-4.1.16](#w13-4.1.16), [W13-4.1.18](#w13-4.1.18), [W13-4.1.29](#w13-4.1.29).

### HYBRID

- **Week 02** - [W02-1.4.39](#w02-1.4.39), [W02-1.4.40](#w02-1.4.40), [W02-1.4.41](#w02-1.4.41), [W02-1.4.42](#w02-1.4.42).

### UNCLASSIFIED

- **Week 03** - [W03-1.2.29](#w03-1.2.29) (UNVERIFIED).

## VIII. Giới hạn kiểm toán

- Đã đọc 11 DOCX, gồm văn bản, ô bảng, công thức, đoạn code, 39 hình nhúng và đích hyperlink. Đã đọc trực tiếp 3 trang UnionFindHandwritten.pdf và 8 trang DSA_Week2.pdf. Không tìm thấy QMD, notebook, HTML report hoặc file hình lời giải độc lập trong snapshot.
- W03-1.2.29 thiếu nội dung và có thể sai số. Một số mục dẫn chéo S02/S03 chỉ ghi số. Sử dụng bản in gốc của tác giả để xác định các mục 1.4.27-1.4.37, với độ tin cậy thấp hơn phần có nguyên văn local. Mục 1.4.37 của nguồn W02 được tính tại W03 theo ghi chú chuyển chủ đề trong nguồn W02. [Algorithms, 4th Edition, chương 1, tr. 211-214](https://zaco.au/lib/tech/programming/Algorithms.pdf).
- Week 10 không có tệp handout Divide and Conquer, Backtracking hoặc AVL độc lập trong cây local. AVL Bài 6 có trong S07. Week 13 chưa có bản local thứ hai mang nhãn Canvas Đồ thị (tiếp). Các mục digraph/phát hiện chu trình và 4.2 hiện có được đối chiếu đầy đủ trong S09.
- Đã kiểm đích URL trong các DOCX. Đường dẫn gốc Validate Binary Tree Nodes từng trả HTTP 403. Đã lấy được nội dung và mẫu qua đường dẫn /description/ trong đợt triển khai. Tham khảo Stack Overflow về PriorityQueue trả HTTP 403. Connected Cells in a Grid trả trang bảo trì tại URL gốc. Hai liên kết Google Drive xác định được tên connected.txt và bfs.txt, chưa đọc được mã mẫu qua bản trích xuất. Hai liên kết nhị phân algs4.jar và algs4-data.zip không trích văn bản được. Đã dùng jar và bốn tệp dữ liệu test local trong kiểm thử. Tóm tắt local của các bài judge tương ứng đủ để kiểm kê và kiểm phần chức năng chính. [Validate Binary Tree Nodes](https://leetcode.com/problems/validate-binary-tree-nodes/), [Connected Cells in a Grid](https://www.hackerrank.com/challenges/connected-cell-in-a-grid), [connected.txt](https://drive.google.com/file/d/0B7mScmczCiHWRGUwWFBITmFNdWc/view), [bfs.txt](https://drive.google.com/file/d/0B7mScmczCiHWcW8xMl9GMUxUVUE/view).
- Với W12-4.4.5, dữ liệu trong hình local sau khi đảo 0→2 chỉ cho một cây ngắn nhất từ đỉnh 2. Đã kiểm bảng tất cả cạnh đến trên chính dữ liệu đó. W13-4.2.13 ghi vô hướng nhưng dùng dấu mũi tên và nằm trong mục 4.2. W09-3.2.4 có chuỗi in 53. W04-2.1.3 dùng chữ false cùng mô tả cập nhật min, cần làm rõ điều kiện khi chấm.
- Kết quả kiểm thử là kiểm local trên JDK 25.0.4.1. DoublingTestPlot đã biên dịch với StdDraw thật, chạy các cấu hình dữ liệu và kiểm tọa độ của hai đồ thị qua lớp ghi nhận lời gọi. Chưa mở cửa sổ đồ họa StdDraw. Các mẫu online judge được đối chiếu theo I/O và thuật toán, gồm cả các yêu cầu bổ sung trong DOCX. Chưa có minh chứng Accepted hoặc bản ghi submission judge. Các đo thời gian phụ thuộc JDK, JVM, JIT và tải máy. SelectionBenchmark hiện tại dùng quy trình khác báo cáo lưu, và cả dữ liệu báo cáo cũ lẫn lần chạy hiện tại đều đã được kiểm riêng.
- Canvas cung cấp tiêu chí nội dung hoặc số lượng cụ thể cho Week 03, 04, 09, 11, 12. Các tuần còn lại được đánh giá UNKNOWN hoặc N/A theo mục V. Chưa kiểm được biên nhận, timestamp nộp, hạn chấm hay bài nào được giảng viên chọn để chấm. Mức có file trên GitHub đã được đối chiếu theo commit.

## IX. Nhật ký kiểm chứng

### Đợt triển khai

| Vòng | Đối chiếu | Kết quả |
|---|---|---|
| 1 - Đề gốc và mẫu số | Đối chiếu báo cáo ban đầu với commit 25a0526, kiểm nguyên bản 11 DOCX và ảnh dùng trong các bài chọn. So lại lời giải Fall 2024, mã Quick và Cycle của Princeton, các trang judge liên quan và yêu cầu Canvas đã cho. | Giữ nguyên 281 bài và tất cả ID. Giải cả hai cách đọc 4.2.13 và ghi rõ cách xử lý số 53 trong 3.2.4. Giữ W03-1.2.29 là UNVERIFIED. |
| 2 - Tính đúng | Biên dịch 83 file Java tách theo nhóm lớp. Chạy 75 ca hồi quy CLI và 11 nhóm kiểm hồi quy API. Chạy các test bổ sung cho bài mới gồm stack/queue, sort, BST, hash, plot và đồ thị. | Xác nhận 47 bài mới và 11 bài sửa từ PARTIAL. Kiểm 32 trạng thái xóa Hibbard, 11 cây LLRB trong vết chèn, 37 bước heap, các vết merge/partition và transitive closure theo hai cách đọc. |
| 3 - Hồi quy và tính nhất quán | Đối chiếu bảng thống kê với từng dòng sổ bài, kiểm file minh chứng và đường dẫn. Kiểm toàn bộ cây Git. Các bản build và harness nằm trong thư mục tạm. | Đạt 74/74 bài chính, strict tối thiểu theo tuần 60,00%, theory tối thiểu 50,00% và code tối thiểu 61,11% trên các tuần có thành phần tương ứng. Độ phủ toàn kỳ 179/281. |

### Kiểm thử bổ sung đã chạy

- Week 02 - Đọc file int thô nhiều dòng và kiểm tiếp CLI cũ. So đếm cặp và tìm kiếm với đối chứng trên 2.500 mảng ngẫu nhiên, thử số cặp vượt int, midpoint gần biên và mảng rỗng. Kiểm log của thời gian dương và xác nhận thang định vị từng điểm trên hai hệ trục.
- Week 03 - Đối chiếu mọi hoán vị pop khả thi của 10 phần tử để phân loại tám chuỗi hỏi trong đề. So queue tự cài với ArrayDeque qua 7.000 thao tác, gồm dung lượng đầy, quấn chỉ số và co/giãn. So 1.000 biểu thức infix/postfix với giá trị tính trực tiếp.
- Week 04-07 - Tính độc lập số đổi chỗ Selection trên mảng giảm, 11 lần merge và 8 lần partition. Kiểm sáu mảng xấu nhất và truy hồi all-equal. So 3.200 mảng ngẫu nhiên với Arrays.sort. Benchmark Quick, Insertion và Merge kiểm 3.680 lượt đo trên cùng dữ liệu. WordFrequency dùng 250.000 token, 4.096 từ phân biệt, kiểm đầu ra của cả hai cây ở mọi lượt.
- Week 09-11 - TestBST chạy 2.000 thao tác so với TreeMap, so đồng thời height và avgCompares giữa bản duyệt và bản cache. Bảng băm chạy 5.000 thao tác với HashMap, kể cả key va chạm và rehash. Kiểm vết xóa BST, black-height và hai bảng linear probing.
- Week 13 - Đối chiếu 450 đồ thị liên thông cho BFS và đỉnh có thể xóa. Kiểm hơn 3.500 ca đồ thị có hướng và cây nhị phân, gồm chu trình tự nối, thành phần rời và dây dài 100.000 đỉnh. Đối chiếu Cycle trực tiếp trên tinyGex2 và tính lại closure bằng ma trận quan hệ.

### Bổ sung Week 05

- Đọc lại ba đề 2.2.5, 2.2.7 và 2.2.8 trong DOCX. Đối chiếu đúng thứ tự 38 lần trộn ở mỗi biến thể khi N=39. Kiểm công thức so sánh xấu nhất trên toàn bộ hoán vị đến N=8, đồng thời thử quy tắc bỏ merge trên đầu vào đã sắp cả với khóa lặp.
- Week 05 tăng từ 8/12 sau đợt đầu lên 11/12. Mục còn lại là project CUTOFF. Toàn kỳ tăng từ 179/281 lên 182/281. Các ID và mẫu số giữ nguyên.
- Cập nhật đường dẫn minh chứng Week 02 theo vị trí hiện tại. Đã biên dịch đủ 11 file Java Week 02 ở vị trí mới.

### Bổ sung project CUTOFF của Week 05

- Đối chiếu các yêu cầu trong S05 ¶013-025. Viết Mergesort top-down với Insertion Sort cho đoạn ngắn, lưu bộ dữ liệu, số đo và đồ thị. Báo cáo mô tả cách chạy lại, cách tính tỷ số và sự khác nhau theo loại đầu vào.
- Đã biên dịch hai file Java mới và chạy ba JVM với 12 ngưỡng trên 30 tổ hợp. Kiểm cấu trúc cả 96 dữ liệu, đủ 9.720 lượt đo và đối chiếu kết quả sắp xếp với Arrays.sort. Bộ kiểm thử riêng đạt 160.446 so sánh đối chứng.
- W05-CUT hoàn thành cả hai thành phần. Week 05 đạt 12/12, toàn kỳ đạt 183/281. Phạm vi xác minh là lời giải, dữ liệu và kết quả local. Việc nộp Canvas chưa xác minh. [Báo cáo project](<Assignments/Week 05/cutoff/REPORT.md>).

### Rà lại số file theo tuần

- Week 02 bỏ phần thực nghiệm 1.4.39 về cải tiến DoublingRatio, gồm file Java và mục kết quả đo. Số file giảm từ 13 xuống 12, số bài hoàn thành còn 21/35. Bài vẫn có ID và nằm trong mẫu số của đề.
- Week 03 nhập lời giải self-printing queue và phần chạy thử Stack/Queue vào cùng StackQueueTheory.md. Số file giảm từ 15 xuống 13, vẫn đủ 19/31 bài.
- Week 04 có 21 file, gồm bốn tệp dữ liệu số nguyên và ba CSV thực nghiệm. Week 05 nhóm toàn bộ mã, bộ dữ liệu, đồ thị và kết quả của CUTOFF trong một thư mục project. Cả hai tuần giữ bộ minh chứng của các bài thực nghiệm.
- Week 11 gộp ghi chú chạy thử bảng băm, vết dò và phân tích Missing Numbers vào HashTableTheory.md. Số file giảm từ 11 xuống 8 và độ phủ vẫn là 15/24.
- Sau khi dọn, toàn kỳ đạt 182/281, bài chính 74/74. Bản trước khi dọn đã có trên GitHub. [Commit 454c2a8](https://github.com/kieran-lucas/2627I_DSA_10_TranAnhDuc/commit/454c2a88d1fda78dbcac81c12f79851b62566c1b).

### Kiểm chứng ở snapshot nền

| Vòng | Cách làm | Kết quả và xử lý sai lệch |
|---|---|---|
| 1 - Source audit | Kiểm kê trước khi đếm. Đọc 11 DOCX theo thứ tự đoạn, mở hình của từng file, đối chiếu các số textbook và đích liên kết. Dò lại các đầu mục có số trong XML để đối chiếu sổ kiểm kê. | Điều chỉnh phạm vi các đề dùng chung và đối chiếu riêng phần Samsung trong đề ôn tập. Tách Floyd thành yêu cầu Canvas. Gộp tám mục 2.1 lặp lại, Goodrich 3 key và các lần dẫn chéo stack. |
| 2 - Solution audit | Đọc toàn bộ 72 Java, 22 Markdown và hai PDF. Đối chiếu lại ảnh, input, thuật toán, API, lập luận và báo cáo với từng ID COMPLETE/PARTIAL. Biên dịch 72 file với dependency của từng bài. Chạy test CLI, harness gọi API, đối chiếu CSV và các ca điều kiện biên. | Test file int thô cho EqualPairs cho 2 thay vì 4. Số lần log và hệ số ở bản viết tay W02 được so lại với bản Markdown. Infix tách 12 thành hai token. WordFrequency và RedBlackTree3315 được chạy lại sau khi sửa kỳ vọng của bộ kiểm thử. |
| 3 - Numerical audit | Tái tính số lượng và tỷ lệ từ các dòng chi tiết. Kiểm ID, mẫu số, nhóm loại, bốn trạng thái, trạng thái thành phần và sự tồn tại của đường dẫn minh chứng. Đối chiếu lại bảng Markdown cuối với bảng chi tiết. | Mỗi bài chỉ mang một ID trong ngân hàng. HYBRID có hai thành phần và chỉ một dòng tính bài. Tổng loại bằng tổng trạng thái, toàn bộ tỷ lệ nằm trong 0-100%, làm tròn hai chữ số. Mọi COMPLETE và PARTIAL có đường dẫn file. |

### Kiểm chứng thực thi tiêu biểu

- Week 02 - ThreeSum không đếm nhầm ca tràn int. Naive ThreeSum chạy ba cỡ. DoublingRatio chạy từng nhóm 10, 100 và 1.000 lượt. Birthday đạt tỷ số mô phỏng/lý thuyết 1.016, 1.026, 1.020 và Coupon Collector đạt 0.993, 1.008, 1.006 ở các cỡ 100, 1.000, 10.000 trong lần audit.
- Week 03-06 - Chạy đủ bốn challenge của W03. So 1.840 hàng CSV thô với 20 nhóm trung bình ở W04. Benchmark hiện tại đối chiếu 920 lượt Insertion, 4.000 lượt ghép Insertion/Selection và 20 nhóm Merge/Insertion. So vết Lomuto với mẫu và median với mảng trùng pivot.
- Week 07-11 - Tái hiện chuỗi xóa max và thứ tự Heapsort. Chạy UniStack với khóa lặp, First One qua mọi ranh giới với độ dài 2-64 và ColorBoundary qua 256 cấu hình không cần đơn điệu. Kiểm bốn kiểu xoay AVL và 3.000 lượt chèn có seed. Kiểm cả ba bản Missing Numbers trên mẫu và miền có độ rộng 100, và median bằng hai TreeSet trên lặp, giá trị âm và biên int.
- Week 12-13 - Floyd trả [0, 1, 2, 3] có khoảng cách 4 qua một cạnh âm, trả rỗng cho cặp không nối, giữ đường tự thân và phát hiện chu trình âm. Kiểm Dijkstra với cạnh song song. Kiểm thứ tự tô pô đúng, sai, có đỉnh lặp, kiểm Kahn trên DAG và cycle, và kiểm BFS trên hai truy vấn với đỉnh cô lập. Cây Git ngoài thư mục bài tập chỉ có thư viện và cấu hình. Không tìm thấy lời giải ngoài Assignments.

### Nguồn ngoài dùng để đối chiếu

- Đề và đáp án COS226 cho những câu đã dẫn số Fall 2024, Spring 2025, Fall 2025. Ưu tiên dữ liệu local khi đề được sửa hoặc đánh lại số. [Fall 2024](https://www.cs.princeton.edu/courses/archive/fall25/cos226/exams/mid-f24-sol.pdf), [Spring 2025](https://www.cs.princeton.edu/courses/archive/fall25/cos226/exams/mid-s25-sol.pdf), [Fall 2025](https://www.cs.princeton.edu/courses/archive/fall25/cos226/exams/mid-f25-sol.pdf), [Spring 2026 Precept 1](https://www.cs.princeton.edu/courses/archive/spring26/cos226/precepts/precept1.pdf).
- Bản công khai của tác giả cho tài liệu giáo trình và class tham chiếu. [Analysis of Algorithms](https://algs4.cs.princeton.edu/14analysis/), [EdgeWeightedDigraph](https://algs4.cs.princeton.edu/44sp/EdgeWeightedDigraph.java.html), [AdjMatrixEdgeWeightedDigraph](https://algs4.cs.princeton.edu/44sp/AdjMatrixEdgeWeightedDigraph.java.html).
- Nguồn judge dùng để kiểm điều kiện miền, nhóm chọn hoặc thứ tự xuất. Yêu cầu về hash, BST và ba cách ở Week 11 lấy từ file S08. [Queue Using Two Stacks](https://www.hackerrank.com/challenges/queue-using-two-stacks), [Pairs](https://www.hackerrank.com/challenges/pairs/problem), [Missing Numbers](https://www.hackerrank.com/challenges/missing-numbers/problem), [Running Median](https://www.hackerrank.com/challenges/find-the-running-median/problem), [Course Schedule](https://leetcode.com/problems/course-schedule/).
