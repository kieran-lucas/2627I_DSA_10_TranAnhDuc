# Bảng băm

## Câu COS226 f25 1a · Bộ nhớ LinearProbingHashST

Đặt M là chiều dài mỗi mảng. Đối tượng chiếm 40 byte cho header, hai tham chiếu, biến `int` và phần đệm. Hai mảng chiếm xấp xỉ `24 + 4M` và `24 + 8M` byte. Bộ nhớ do bảng cấp phát là khoảng `88 + 12M` byte.

Ngay trước khi giảm kích thước, `n = M/8 + 1`, nên M xấp xỉ 8n. Do đó, trong trường hợp xấu nhất, bảng dùng xấp xỉ **96n byte**.

## 3.4.5 · hashCode luôn trả 17

**Hợp lệ.** Hai đối tượng bằng nhau đều có mã băm 17. Tuy nhiên, mọi khóa đều có cùng mã băm, nên chúng dồn vào một bucket khi nối chuỗi hoặc một cụm khi dò tuyến tính. Một lần tìm kiếm có thể phải xét Θ(n) khóa.

## 3.4.11 · Linear probing có tăng kích thước

Với A = 1, …, Z = 26, vị trí băm là `h(k) = 11k mod M`. Các ô không có trong bảng đều rỗng.

| Sau khi chèn | M | Các ô có khóa |
|---|---:|---|
| A | 8 | 3:A, 7:E |
| Y | 16 | 1:S, 3:Y, 7:E, 11:A |
| I | 32 | 3:I, 7:U, 11:A, 17:S, 19:Y, 23:E, 27:Q, 28:T |
| N | 32 | 3:I, 5:O, 7:U, 11:A, 17:S, 19:Y, 23:E, 26:N, 27:Q, 28:T |

Ở M = 16, Q băm vào 11 nhưng phải dò tới 12 vì có A. T băm vào 12 rồi dò tới 13. Khi I làm bảng đầy một nửa, cả hai khóa được băm lại theo M = 32.
