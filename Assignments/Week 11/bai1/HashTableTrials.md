# Bài 1 · Chạy thử hai bảng băm

Dãy khóa trong `tinyST.txt` là `S E A R C H E X A M P L E`, đánh số từ 0.

| Bảng băm | Thứ tự in khóa |
|---|---|
| `SeparateChainingHashST` | L H P M X A E S C R |
| `LinearProbingHashST` | E A C L M H P S R X |

Cả hai bảng lưu cùng các cặp khóa–giá trị.

| Khóa | A | C | E | H | L | M | P | R | S | X |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Giá trị | 8 | 4 | 12 | 5 | 11 | 9 | 10 | 3 | 0 | 7 |

Khóa lặp giữ chỉ số của lần xuất hiện cuối. Chẳng hạn, E xuất hiện ở các vị trí 1, 6 và 12 nên cuối cùng có giá trị 12.
