# Bảng băm

## Câu COS226 f25 1a · Bộ nhớ LinearProbingHashST

Gọi M là độ dài mảng. Theo mô hình 64 bit, đối tượng giữ hai tham chiếu và một biến `int`, tốn 40 byte sau khi làm tròn. Hai mảng tốn khoảng `24 + 4M` và `24 + 8M` byte. Các đối tượng String do client cấp phát.

Trường hợp xấu nhất xảy ra ngay trước ngưỡng giảm kích thước, khi n chỉ lớn hơn M/8 một đơn vị. Khi đó M gần bằng 8n. Tổng bộ nhớ ổn định sau thao tác, tính cả tham chiếu, xấp xỉ **96n byte**.

## 3.4.5 · hashCode luôn trả 17

Hợp lệ theo hợp đồng `equals` và `hashCode` vì hai đối tượng bằng nhau luôn có cùng mã băm. Mọi khóa dồn vào một bucket hoặc một cụm dò tuyến tính. Với bảng băm kiểu danh sách liên kết hoặc linear probing, một phép tìm có thể phải xét Θ(n) khóa.

## 3.4.11 · Linear probing có tăng kích thước

Dùng A = 1, B = 2, …, Z = 26 và `h(k) = 11k mod M`. Đọc các dòng từ trên xuống. Chỉ số mảng bắt đầu từ 0, các ô không liệt kê đều rỗng.

| Sau khi chèn | M sau khi rehash | Nội dung |
|---|---:|---|
| A | 8 | 3:A, 7:E |
| Y | 16 | 1:S, 3:Y, 7:E, 11:A |
| I | 32 | 3:I, 7:U, 11:A, 17:S, 19:Y, 23:E, 27:Q, 28:T |
| N | 32 | 3:I, 5:O, 7:U, 11:A, 17:S, 19:Y, 23:E, 26:N, 27:Q, 28:T |

Ở M = 16, Q băm vào 11 nhưng phải dò tới 12 vì có A. T băm vào 12 rồi dò tới 13. Khi I làm bảng đầy một nửa, cả hai khóa được băm lại theo M = 32.
