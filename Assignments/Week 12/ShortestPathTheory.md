# Bài tập đường đi ngắn nhất

## 4.4.1 · Cộng cùng một trọng số vào mọi cạnh

Sai. Giả sử có đường trực tiếp `s → t` trọng số 3 và đường `s → u → t` với mỗi cạnh trọng số 1. Ban đầu đường qua u ngắn hơn, độ dài 2 so với 3. Cộng 2 vào mỗi cạnh thì đường trực tiếp dài 5 và đường qua u dài 6. Đường có nhiều cạnh bị tăng tổng trọng số nhiều hơn.

## 4.4.4 · Xóa đỉnh 7 trong tinyEWD

Nguồn là 0. Xóa đỉnh 7 và mọi cạnh kề trước khi chạy. Dấu `–` là không có cạnh cha.

| Đỉnh | edgeTo, chiều ban đầu | distTo | edgeTo, đảo toàn bộ cạnh còn lại | distTo khi đảo |
|---:|---|---:|---|---:|
| 0 | – | 0 | – | 0 |
| 1 | 5→1 | 1,05 | 3→1 | 1,39 |
| 2 | 0→2 | 0,26 | – | ∞ |
| 3 | 1→3 | 1,34 | 6→3 | 1,10 |
| 4 | 0→4 | 0,38 | 5→4 | 2,06 |
| 5 | 4→5 | 0,73 | 1→5 | 1,71 |
| 6 | 3→6 | 1,86 | 0→6 | 0,58 |

- Cây ban đầu có hai nhánh từ 0. Một nhánh là `0 → 2`, nhánh kia là `0 → 4 → 5 → 1 → 3 → 6`.
- Sau khi đảo cạnh, cây là `0 → 6 → 3 → 1 → 5 → 4`. Đỉnh 2 không tới được.

## 4.4.5 và 4.4.6 · Đảo cạnh 0→2

Giữ trọng số 0,26 khi đổi `0→2` thành `2→0`. Chạy Dijkstra từ 2. Mỗi dòng cho biết đỉnh được lấy ra với khoảng cách nhỏ nhất và các cập nhật phát sinh.

| Lấy đỉnh | Khoảng cách | Cạnh làm giảm khoảng cách |
|---:|---:|---|
| 2 | 0 | 2→0 cho 0,26 và 2→7 cho 0,34 |
| 0 | 0,26 | 0→4 cho 0,64 |
| 7 | 0,34 | 7→5 cho 0,62 và 7→3 cho 0,73 |
| 5 | 0,62 | 5→1 cho 0,94 |
| 4 | 0,64 | – |
| 3 | 0,73 | 3→6 cho 1,25 |
| 1 | 0,94 | – |
| 6 | 1,25 | – |

Bảng sau so sánh mọi ứng viên đi vào các đỉnh ngoài nguồn theo công thức `distTo[u] + w(u,v)`.

| Đỉnh | Ứng viên theo cha và tổng độ dài | Cha tối ưu |
|---:|---|---:|
| 0 | 2 cho 0,26 và 6 cho 1,83 | 2 |
| 1 | 5 cho 0,94 | 5 |
| 3 | 7 cho 0,73 và 1 cho 1,23 | 7 |
| 4 | 0 cho 0,64, 5 cho 0,97 và 6 cho 2,18 | 0 |
| 5 | 7 cho 0,62 và 4 cho 0,99 | 7 |
| 6 | 3 cho 1,25 | 3 |
| 7 | 2 cho 0,34, 4 cho 1,01 và 5 cho 0,90 | 2 |

Mỗi hàng có đúng một giá trị nhỏ nhất. Hình tinyEWD trong đề vì thế chỉ cho một cây đường đi ngắn nhất từ 2, dù câu 4.4.5 yêu cầu hai cây.

## 4.4.11 · Bộ nhớ của EdgeWeightedDigraph

Xét bản danh sách kề trong `algs4.jar`. Mô hình 64 bit dùng header 16 byte, tham chiếu 8 byte, `int` 4 byte, `double` 8 byte và header mảng 24 byte.

| Thành phần | Bộ nhớ |
|---|---:|
| Đối tượng đồ thị, hai int và hai tham chiếu | 40 byte |
| Mảng tham chiếu tới các Bag | 24 + 8V byte |
| Mảng indegree | 24 + 4V byte, làm tròn tới bội của 8 |
| V đối tượng Bag | 32V byte |
| E nút trong các Bag | 32E byte |
| E đối tượng DirectedEdge | 32E byte |

Tổng xấp xỉ **44V + 64E byte**. Bản danh sách kề không lưu mảng indegree dùng khoảng **40V + 64E byte**. Mỗi cạnh có hướng nằm trong đúng một danh sách kề.

## 4.4.13 · Xóa cạnh 5→7

Chạy Dijkstra từ 0 trên tinyEWD sau khi bỏ cạnh 5→7.

| Lấy đỉnh | Khoảng cách | Cạnh làm giảm khoảng cách |
|---:|---:|---|
| 0 | 0 | 0→4 cho 0,38 và 0→2 cho 0,26 |
| 2 | 0,26 | 2→7 cho 0,60 |
| 4 | 0,38 | 4→5 cho 0,73 |
| 7 | 0,60 | 7→3 cho 0,99 |
| 5 | 0,73 | 5→1 cho 1,05 |
| 3 | 0,99 | 3→6 cho 1,51 |
| 1 | 1,05 | – |
| 6 | 1,51 | – |

Cây kết quả có hai nhánh `0 → 2 → 7 → 3 → 6` và `0 → 4 → 5 → 1`.
