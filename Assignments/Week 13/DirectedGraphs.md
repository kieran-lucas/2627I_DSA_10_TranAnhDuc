# Đồ thị có hướng

## 4.2.2 · Danh sách kề của tinyDGex2

Vì `Digraph` của algs4 chèn vào đầu danh sách kề, các láng giềng ra của mỗi đỉnh xuất hiện theo thứ tự ngược với thứ tự cạnh trong hình.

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

**Mỗi đỉnh là một thành phần liên thông mạnh.** Nếu hai đỉnh phân biệt u và v cùng thành phần, tồn tại đường từ u đến v và từ v về u. Ghép hai đường cho một đường đi khép kín có chứa chu trình có hướng, trái với giả thiết DAG.
