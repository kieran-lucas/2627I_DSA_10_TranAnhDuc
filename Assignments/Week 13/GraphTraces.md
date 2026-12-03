# tinyGex2 · Danh sách kề và vết duyệt từ 0

## 4.1.2 · Danh sách kề

Nhập cạnh theo thứ tự trong hình. Cài đặt `Graph` của algs4 thêm đầu danh sách, nên láng giềng của mỗi đỉnh xuất hiện theo thứ tự ngược với lần nhập cạnh tương ứng.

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

Đánh dấu đỉnh ngay khi vào hàm. Vết dưới đây ghi lần kiểm tra láng giềng theo thứ tự thực hiện.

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

Thứ tự vào hàm là `0, 5, 10, 3, 6, 2`. Cây `edgeTo` là đường `0 → 5 → 10 → 3 → 6 → 2`.

## 4.1.11 · BFS

Khởi tạo queue bằng đỉnh 0 và đánh dấu ngay khi đưa đỉnh vào queue.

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

## 4.1.14 · Thay queue bằng stack

Stack không bảo đảm đường đi ngắn nhất. Xét các cạnh vô hướng `s–a, s–b, a–t, b–c, c–t`. Khi duyệt s, đưa a vào stack trước b và đánh dấu ngay khi đưa vào. Stack lấy b ra trước, sau đó đi qua c và đánh dấu t theo đường `s → b → c → t` dài ba cạnh. Đến lượt a, t đã được đánh dấu, dù đường `s → a → t` chỉ dài hai cạnh.
