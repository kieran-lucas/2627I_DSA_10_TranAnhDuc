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
