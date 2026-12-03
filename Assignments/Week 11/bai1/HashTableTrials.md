# Bài 1 · Chạy thử hai bảng băm

Dùng hai lớp `SeparateChainingHashST` và `LinearProbingHashST` trong thư viện môn học. Tệp JAR của repository chứa cả mã nguồn Java và lớp đã biên dịch dưới `edu/princeton/cs/algs4/`.

Chạy từ thư mục gốc với dữ liệu `tinyST.txt` ở Week 9.

```powershell
$hashInput = Get-Content -LiteralPath 'Assignments/Week 9/bai1/tinyST.txt' -Raw
$hashInput | java -cp 'lib/algs4.jar' edu.princeton.cs.algs4.SeparateChainingHashST
$hashInput | java -cp 'lib/algs4.jar' edu.princeton.cs.algs4.LinearProbingHashST
```

- Separate chaining in khóa theo thứ tự `L H P M X A E S C R`.
- Linear probing in khóa theo thứ tự `E A C L M H P S R X`.

Sắp xếp lại kết quả của hai lượt theo khóa cho cùng bảng dưới đây. Khóa xuất hiện nhiều lần giữ chỉ số của lần xuất hiện cuối cùng.

| Khóa | A | C | E | H | L | M | P | R | S | X |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Giá trị | 8 | 4 | 12 | 5 | 11 | 9 | 10 | 3 | 0 | 7 |
