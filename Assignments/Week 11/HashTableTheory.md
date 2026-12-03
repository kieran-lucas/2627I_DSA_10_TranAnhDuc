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

## 3.4.1 - Separate chaining, M=5

Mã hóa A=1 đến Z=26. Dùng $h(k)=11k\bmod 5$ và nối khóa mới vào đầu bucket. Dấu mũi tên đi từ đầu đến cuối danh sách.

| Khóa chèn | Bucket | Danh sách mới tại bucket |
|---|---:|---|
| E | 0 | `E` |
| A | 1 | `A` |
| S | 4 | `S` |
| Y | 0 | `Y → E` |
| Q | 2 | `Q` |
| U | 1 | `U → A` |
| T | 0 | `T → Y → E` |
| I | 4 | `I → S` |
| O | 0 | `O → T → Y → E` |
| N | 4 | `N → I → S` |

Từ bucket 0 đến 4, kết quả là `O → T → Y → E`, `U → A`, `Q`, rỗng, `N → I → S`.

## 3.4.10 - Linear probing, M=16 và M=10

Đánh số 0 đến $M-1$, dùng $h(k)=11k\bmod M$. Dò từ trái sang phải theo vòng tròn đến ô trống đầu tiên. Mảng có kích thước cố định trong bài này. Dấu `-` là ô trống.

### M=16

| Khóa | Chỉ số đã dò | Chỗ đặt | Toàn bộ bảng sau chèn |
|---|---|---:|---|
| E | 7 | 7 | `- - - - - - - E - - - - - - - -` |
| A | 11 | 11 | `- - - - - - - E - - - A - - - -` |
| S | 1 | 1 | `- S - - - - - E - - - A - - - -` |
| Y | 3 | 3 | `- S - Y - - - E - - - A - - - -` |
| Q | 11 → 12 | 12 | `- S - Y - - - E - - - A Q - - -` |
| U | 7 → 8 | 8 | `- S - Y - - - E U - - A Q - - -` |
| T | 12 → 13 | 13 | `- S - Y - - - E U - - A Q T - -` |
| I | 3 → 4 | 4 | `- S - Y I - - E U - - A Q T - -` |
| O | 5 | 5 | `- S - Y I O - E U - - A Q T - -` |
| N | 10 | 10 | `- S - Y I O - E U - N A Q T - -` |

### M=10

| Khóa | Chỉ số đã dò | Chỗ đặt | Toàn bộ bảng sau chèn |
|---|---|---:|---|
| E | 5 | 5 | `- - - - - E - - - -` |
| A | 1 | 1 | `- A - - - E - - - -` |
| S | 9 | 9 | `- A - - - E - - - S` |
| Y | 5 → 6 | 6 | `- A - - - E Y - - S` |
| Q | 7 | 7 | `- A - - - E Y Q - S` |
| U | 1 → 2 | 2 | `- A U - - E Y Q - S` |
| T | 0 | 0 | `T A U - - E Y Q - S` |
| I | 9 → 0 → 1 → 2 → 3 | 3 | `T A U I - E Y Q - S` |
| O | 5 → 6 → 7 → 8 | 8 | `T A U I - E Y Q O S` |
| N | 4 | 4 | `T A U I N E Y Q O S` |

## 3.4.15 - Số so sánh xấu nhất khi chèn N khóa

Cho $N$ khóa phân biệt luôn băm vào cùng một ô, kể cả sau mỗi lần tăng dung lượng. Sau khi chèn $i$ khóa, cụm dài $i$ phải được dò hết để xác nhận khóa mới vắng mặt. Riêng $N$ lần chèn chính đã dùng ít nhất $\sum_{i=0}^{N-1}i=N(N-1)/2$ phép so sánh khóa, chưa kể rehash.

Một lần chèn vào bảng giữ load factor tối đa $1/2$ dò qua nhiều nhất toàn bộ số khóa hiện có và một ô trống. Tổng chi phí chèn chính là $O(N^2)$. Khi resize, dựng lại bảng có $m$ khóa cũng chỉ tốn $O(m^2)$ ở trường hợp xấu nhất. Vì các kích cỡ resize tăng theo cấp số nhân, tổng các $m^2$ vẫn $O(N^2)$. Cả hai cận cho kết quả $\Theta(N^2)$.

## 3.4.23 - Hoán vị ký tự với R=256, M=255

Vì $256\equiv1\pmod{255}$, sau khi đọc ký tự thứ $i$ ta có $h_i\equiv h_{i-1}+s[i]\pmod{255}$. Với $h_0=0$, kết quả cuối là tổng mọi mã ký tự lấy modulo 255. Phép cộng giao hoán, nên bất kỳ hoán vị ký tự nào của chuỗi cũng có cùng hash. Chẳng hạn `ABC` và `CBA` tạo cùng bucket dù là hai khóa phân biệt.

## 3.4.2 - Cài trực tiếp các danh sách nối chuỗi

[SeparateChainingHashST.java](3.4.9/SeparateChainingHashST.java) lưu đầu mỗi danh sách ngay trong bảng bucket. Mỗi nút giữ key, value và nút kế. Cập nhật key thay value tại đúng nút. Khi thay dung lượng, duyệt tất cả nút và nối lại theo chỉ số băm mới. Resize tốn $O(M+N)$ với $M$ bucket và $N$ mục. Get, put và delete có chi phí kỳ vọng khấu hao $O(1)$ khi phân bố băm đều, và có thể dò $O(N)$ nút khi mọi key va chạm.
