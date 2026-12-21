# Bài tập đường đi ngắn nhất

## 4.4.1 · Cộng cùng một trọng số vào mọi cạnh

**Sai.** Cho cạnh `s→t` trọng số 3 và hai cạnh `s→u`, `u→t` cùng trọng số 1. Ban đầu đường qua u dài 2, ngắn hơn đường trực tiếp dài 3. Sau khi cộng 2 vào mỗi cạnh, đường qua u dài 6 còn đường trực tiếp dài 5. Vậy đường đi ngắn nhất đã thay đổi.

## 4.4.4 · Xóa đỉnh 7 trong tinyEWD

Nguồn là đỉnh 0. Bảng ghi cây đường đi ngắn nhất sau khi bỏ đỉnh 7, theo chiều cạnh gốc và theo chiều đảo.

| Đỉnh | edgeTo, chiều ban đầu | distTo | edgeTo, đảo toàn bộ cạnh còn lại | distTo khi đảo |
|---:|---|---:|---|---:|
| 0 | – | 0 | – | 0 |
| 1 | 5→1 | 1,05 | 3→1 | 1,39 |
| 2 | 0→2 | 0,26 | – | ∞ |
| 3 | 1→3 | 1,34 | 6→3 | 1,10 |
| 4 | 0→4 | 0,38 | 5→4 | 2,06 |
| 5 | 4→5 | 0,73 | 1→5 | 1,71 |
| 6 | 3→6 | 1,86 | 0→6 | 0,58 |

Theo chiều gốc, cây có hai nhánh `0 → 2` và `0 → 4 → 5 → 1 → 3 → 6`. Theo chiều đảo, cây là `0 → 6 → 3 → 1 → 5 → 4`. Đỉnh 2 không tới được từ 0.

## 4.4.5 · Đảo cạnh 0→2

Cạnh mới `2→0` vẫn có trọng số 0,26. Với mỗi cạnh vào `u→v`, độ dài ứng viên từ đỉnh 2 là `distTo[u] + w(u,v)`.

| Đỉnh | Ứng viên theo cha và tổng độ dài | Cha tối ưu |
|---:|---|---:|
| 0 | 2 cho 0,26 và 6 cho 1,83 | 2 |
| 1 | 5 cho 0,94 | 5 |
| 3 | 7 cho 0,73 và 1 cho 1,23 | 7 |
| 4 | 0 cho 0,64, 5 cho 0,97 và 6 cho 2,18 | 0 |
| 5 | 7 cho 0,62 và 4 cho 0,99 | 7 |
| 6 | 3 cho 1,25 | 3 |
| 7 | 2 cho 0,34, 4 cho 1,01 và 5 cho 0,90 | 2 |

Mỗi đỉnh ngoài nguồn có đúng một cha tối ưu. Do đó dữ liệu trong hình chỉ cho **một** cây đường đi ngắn nhất từ 2.

## 4.4.6 · Vết Dijkstra từ đỉnh 2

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

## 4.4.7 · Tìm một đường ngắn nhất thứ hai

Đề gốc yêu cầu trả `null` nếu chỉ có một đường đạt độ dài ngắn nhất. Chẳng hạn, nếu `s → a → t` có độ dài 2 và `s → t` có độ dài 3 thì kết quả là `null`. Nếu cả hai cùng có độ dài 2 thì hàm trả đường còn lại sau khi `pathTo(t)` đã chọn một đường. [Algorithms, 4th Edition, tr. 684](https://zaco.au/lib/tech/programming/Algorithms.pdf#page=698)

Gọi $P$ là đường từ `pathTo(t)`. Một đường đi đơn khác $P$ phải bỏ qua ít nhất một cạnh của $P$. Bỏ lần lượt từng cạnh của $P$, chạy lại Dijkstra và trả kết quả đầu tiên có khoảng cách bằng `distTo(t)`. Nếu có đường ngắn nhất khác $P$, ít nhất một lần bỏ cạnh vẫn giữ được đường đó. Trường hợp không tới được `t` cũng trả `null`.

Với $k$ cạnh trên $P$, hàm chạy lại Dijkstra tối đa $k$ lần và giữ một đồ thị tạm mỗi lần. Nó dùng trọng số không âm và so sánh khoảng cách `double` do cùng cài đặt Dijkstra tính. [SecondShortestPath.java](4.4.7/SecondShortestPath.java) · [DijkstraSP.java](https://algs4.cs.princeton.edu/44sp/DijkstraSP.java.html)

## 4.4.11 · Bộ nhớ của EdgeWeightedDigraph

Theo mô hình 64 bit, header đối tượng chiếm 16 byte, header mảng 24 byte, tham chiếu 8 byte, `int` 4 byte và `double` 8 byte. Với bản danh sách kề trong algs4, mỗi cạnh thuộc đúng một danh sách.

| Thành phần | Bộ nhớ |
|---|---:|
| Đối tượng đồ thị, hai int và hai tham chiếu | 40 byte |
| Mảng tham chiếu tới các Bag | 24 + 8V byte |
| Mảng indegree | 24 + 4V byte, làm tròn tới bội của 8 |
| V đối tượng Bag | 32V byte |
| E nút trong các Bag | 32E byte |
| E đối tượng DirectedEdge | 32E byte |

Cộng các hạng phụ thuộc vào V và E được **44V + 64E byte**. Nếu cài đặt không lưu mảng `indegree`, tổng còn xấp xỉ **40V + 64E byte**.

## 4.4.13 · Dijkstra từ 0 sau khi xóa cạnh 5→7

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
