# Câu 1 · Kiểm tra BST

Cây trong hình không phải BST. Khóa 28 nằm trong cây con trái của gốc 25, nên nó phải nhỏ hơn 25. Khóa 20 cũng vi phạm theo chiều ngược lại vì nằm trong cây con phải của 25. Kiểm tra riêng các cạnh cha–con không phát hiện được các vi phạm với tổ tiên này.

## 3.2.1 · Chèn E A S Y Q U E S T I O N

Theo `BST.put`, mỗi nút được thăm dùng một lần `compareTo`. Khi gặp lại `E` hoặc `S`, ta cập nhật giá trị của khóa đã có.

| Khóa chèn | Các nút được so sánh theo thứ tự | Số lần |
|---|---|---:|
| E | – | 0 |
| A | E | 1 |
| S | E | 1 |
| Y | E, S | 2 |
| Q | E, S | 2 |
| U | E, S, Y | 3 |
| E | E | 1 |
| S | E, S | 2 |
| T | E, S, Y, U | 4 |
| I | E, S, Q | 3 |
| O | E, S, Q, I | 4 |
| N | E, S, Q, I, O | 5 |

Tổng cộng **28 phép so sánh khóa**. Cây thu được như sau, với `L` là con trái và `R` là con phải.

```text
E
├─ L: A
└─ R: S
   ├─ L: Q
   │  └─ L: I
   │     └─ R: O
   │        └─ L: N
   └─ R: Y
      └─ L: U
         └─ L: T
```
