# Đồ thị có hướng

## 4.2.2 · Danh sách kề của tinyDGex2

Dùng thứ tự cạnh trong hình và cách chèn đầu danh sách của `Digraph` trong algs4. Mỗi hàng ghi các đỉnh nhận cạnh đi từ đỉnh ở cột đầu.

| Đỉnh | Láng giềng ra |
|---:|---|
| 0 | 6 |
| 1 | 11 |
| 2 | 0, 3 |
| 3 | 10, 6 |
| 4 | 1 |
| 5 | 10, 2 |
| 6 | 2 |
| 7 | 8, 11 |
| 8 | 1, 4 |
| 9 | – |
| 10 | 3 |
| 11 | 8 |

## 4.2.15 · Thành phần liên thông mạnh trong DAG

Mỗi đỉnh tự tạo thành một thành phần liên thông mạnh, kể cả đỉnh cô lập. Nếu hai đỉnh phân biệt u và v thuộc cùng một thành phần thì có đường u→v và v→u. Ghép hai đường tạo một lối đi có hướng khép kín, trong đó có chu trình. Điều đó mâu thuẫn với giả thiết DAG.
