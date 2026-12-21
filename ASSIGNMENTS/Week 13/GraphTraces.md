# tinyGex2 · Danh sách kề và vết duyệt từ 0

## 4.1.2 · Danh sách kề

Vì `Graph` của algs4 chèn vào đầu danh sách, các láng giềng của mỗi đỉnh xuất hiện theo thứ tự ngược với thứ tự các cạnh trong hình.

| Đỉnh | Các đỉnh kề theo thứ tự duyệt |
|---:|---|
| 0 | 5, 2, 6 |
| 1 | 4, 8, 11 |
| 2 | 5, 6, 0, 3 |
| 3 | 10, 6, 2 |
| 4 | 1, 8 |
| 5 | 0, 10, 2 |
| 6 | 2, 3, 0 |
| 7 | 8, 11 |
| 8 | 1, 11, 7, 4 |
| 9 | – |
| 10 | 5, 3 |
| 11 | 8, 7, 1 |

## 4.1.9 · DFS

Thứ tự thăm lần đầu là `0, 5, 10, 3, 6, 2`.

```text
dfs(0)
  5 chưa thăm → dfs(5)
    0 đã thăm
    10 chưa thăm → dfs(10)
      5 đã thăm
      3 chưa thăm → dfs(3)
        10 đã thăm
        6 chưa thăm → dfs(6)
          2 chưa thăm → dfs(2)
            5, 6, 0, 3 đều đã thăm
          3, 0 đã thăm
        2 đã thăm
    2 đã thăm
  2, 6 đã thăm
```

Cây DFS là đường `0 → 5 → 10 → 3 → 6 → 2`.

## 4.1.11 · BFS

Ban đầu queue là `[0]`. Thứ tự lấy đỉnh ra là `0, 5, 2, 6, 10, 3`.

| Đỉnh vừa lấy ra | Đỉnh mới được đưa vào | Queue sau lượt |
|---:|---|---|
| 0 | 5, 2, 6 | 5, 2, 6 |
| 5 | 10 | 2, 6, 10 |
| 2 | 3 | 6, 10, 3 |
| 6 | – | 10, 3 |
| 10 | – | 3 |
| 3 | – | rỗng |

Cây `edgeTo` có ba con 5, 2, 6 dưới gốc 0. Đỉnh 10 là con của 5 và đỉnh 3 là con của 2.

| Duyệt | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| edgeTo sau DFS | – | – | 6 | 10 | – | 0 | 3 | – | – | – | 5 | – |
| edgeTo sau BFS | – | – | 0 | 2 | – | 0 | 0 | – | – | – | 5 | – |

Dấu `–` dùng cho gốc hoặc đỉnh chưa được thăm.

## 4.1.12 · Khoảng cách giữa hai đỉnh trong cây BFS

Gọi `s` là gốc, `d_G` là khoảng cách trong đồ thị và `d_T` là khoảng cách dọc theo cây BFS. Độ sâu của mỗi đỉnh bằng khoảng cách ngắn nhất từ `s`, nên bất đẳng thức tam giác cho cận dưới `|d_G(s,v) − d_G(s,w)| ≤ d_G(v,w)`. Đường đi trong cây cũng là một đường đi trong đồ thị, nên `d_G(v,w) ≤ d_T(v,w)`.

Ví dụ, với các cạnh `s–v` và `s–w`, hai đỉnh `v` và `w` cách nhau hai cạnh. Thêm cạnh `v–w` giữ nguyên cây BFS từ `s` và giảm khoảng cách giữa chúng xuống một cạnh. Khi hai cận trùng nhau, ta xác định được khoảng cách chính xác từ cây BFS.

## 4.1.14 · Thay queue bằng stack

**Không.** Cho các cạnh vô hướng `s–a, s–b, a–t, b–c, c–t`. Nếu a được đưa vào stack trước b và các đỉnh được đánh dấu khi đưa vào, b sẽ được lấy ra trước. Khi đến lượt a, t đã được đánh dấu theo đường `s → b → c → t` dài ba cạnh. Đường ngắn nhất `s → a → t` chỉ dài hai cạnh.

## 4.1.19 · Tìm thành phần liên thông

Vòng ngoài xét các đỉnh từ 0 đến 11. Mỗi khi gặp một đỉnh chưa đánh dấu, `CC` gọi DFS và gán cùng một mã thành phần cho mọi đỉnh vừa thăm. DFS dùng thứ tự danh sách kề ở bài 4.1.2.

| Đỉnh bắt đầu DFS | Thứ tự thăm trong lần gọi | Mã thành phần |
|---:|---|---:|
| 0 | 0, 5, 10, 3, 6, 2 | 0 |
| 1 | 1, 4, 8, 11, 7 | 1 |
| 9 | 9 | 2 |

Các đỉnh còn lại đã được đánh dấu khi vòng ngoài xét đến. Kết quả có **3 thành phần liên thông** và mảng `id[0..11]` là `[0, 1, 0, 0, 1, 0, 0, 1, 1, 2, 0, 1]`.

## 4.1.10 - Một đỉnh có thể xóa mà vẫn liên thông

Chạy DFS từ 0 trên đồ thị vô hướng liên thông. Các cạnh lần đầu tới một đỉnh tạo thành cây khung. Chọn đỉnh được khám phá cuối cùng. Nó không thể có con trong cây DFS vì bất kỳ con nào cũng phải được khám phá sau nó. Khi xóa một lá khỏi cây khung, cây còn lại vẫn nối tất cả các đỉnh còn lại, và mọi cạnh của cây còn lại cũng thuộc đồ thị đã xóa đỉnh. Do đó đồ thị vẫn liên thông. Nếu đầu vào chỉ có đỉnh 0, hàm trả 0 vì không còn cặp đỉnh nào bị mất đường nối.

[RemovableVertex.java](4.1.10/RemovableVertex.java) dùng stack các iterator để duyệt đúng thứ tự danh sách kề và lưu đỉnh được khám phá cuối. Thời gian $O(V+E)$ và bộ nhớ phụ $O(V)$. Trên tinyGex2 chưa nối lại các thành phần, đồ thị không liên thông nên hàm báo lỗi. Nếu xét riêng thành phần chứa 0 thì đỉnh được chọn là 2.

## 4.1.13 - BreadthFirstPaths.distTo()

[BreadthFirstPaths.java](4.1.13/BreadthFirstPaths.java) gán `distance[source] = 0` trước khi enqueue. Khi duyệt cạnh `v-w` đến đỉnh chưa thăm, lưu `previous[w] = v` và `distance[w] = distance[v] + 1`. FIFO xử lý đỉnh theo lớp, nên lần gán đầu tiên là số cạnh ít nhất. Ví dụ trên tinyGex2, từ 0 tới 10 có khoảng cách 2 qua `0 → 5 → 10`. Đỉnh 9 không tới được nên có `Integer.MAX_VALUE` và `pathTo(9)` trả `null`.

Tiền xử lý mất $O(V+E)$ và bộ nhớ phụ $O(V)$. Mỗi lần gọi `distTo` đọc đúng một ô mảng sau kiểm tra chỉ số, mất $O(1)$.

## 4.1.20 - Tìm chu trình trong tinyGex2

Giai đoạn kiểm tra cạnh tự nối và cạnh song song của lớp Cycle không phát hiện cạnh như vậy. Sau đó, DFS duyệt theo danh sách kề 4.1.2. Trong bảng, stack ghi gốc đến đỉnh đang xét, còn đỉnh cha là đối số thứ nhất của DFS.

| Stack DFS | Đỉnh cha của đỉnh cuối | Các láng giềng xét trước khi đi tiếp | edgeTo mới |
|---|---:|---|---|
| 0 | -1 | 5 chưa thăm | edgeTo[5]=0 |
| 0,5 | 0 | 0 là cha, 10 chưa thăm | edgeTo[10]=5 |
| 0,5,10 | 5 | 5 là cha, 3 chưa thăm | edgeTo[3]=10 |
| 0,5,10,3 | 10 | 10 là cha, 6 chưa thăm | edgeTo[6]=3 |
| 0,5,10,3,6 | 3 | 2 chưa thăm | edgeTo[2]=6 |
| 0,5,10,3,6,2 | 6 | 5 đã thăm và khác cha 6 | Cạnh ngược 2-5 |

Đã đánh dấu 0, 5, 10, 3, 6, 2 tại thời điểm tìm thấy. Lần theo `edgeTo` từ 2 về 5 và đóng bằng cạnh 5-2, thu được chu trình `2 → 5 → 10 → 3 → 6 → 2` theo thứ tự iterator của stack Cycle. Sau khi tìm thấy chu trình, code không phát hiện thêm đỉnh trong nhánh DFS đang xét. Vòng ngoài vẫn có thể gọi DFS cho các đỉnh chưa đánh dấu, nhưng chu trình đầu tiên giữ nguyên.

Bậc tăng xấu nhất của constructor là $\Theta(V+E)$. Các lượt kiểm tra self-loop và cạnh song song quét các danh sách kề, và DFS tốn nhiều nhất $O(V+E)$. Một rừng không có chu trình buộc giai đoạn duyệt xét mọi đỉnh và cạnh của rừng. [Cycle.java](https://algs4.cs.princeton.edu/41graph/Cycle.java.html), [tinyGex2.txt](https://algs4.cs.princeton.edu/41graph/tinyGex2.txt).
