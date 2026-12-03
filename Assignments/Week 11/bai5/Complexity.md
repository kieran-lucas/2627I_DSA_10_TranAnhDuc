# Bài 5 · So sánh ba cách tìm Missing Numbers

Đặt `n = |A|`, `m = |B|`, u là số giá trị phân biệt, r là số giá trị cần in và `R = max(B) − min(B) + 1 ≤ 101`.

| Cách | Thời gian | Bộ nhớ |
|---|---|---|
| HashMap | O(n + m + u + r log r) kỳ vọng. Hai lượt đếm tốn O(n + m), duyệt bảng tốn O(u) và sắp r kết quả tốn O(r log r). | O(u + r) |
| Sort | O(n log n + m log m) để sắp xếp, cộng O(n + m) để đối chiếu hai dãy. | O(n + m) cho hai mảng, cộng bộ nhớ của phép sắp xếp. |
| Counting Sort | O(n + m + R). Hai lượt đếm tốn O(n + m), duyệt miền giá trị tốn O(R). | O(101) cho mảng đếm. |

Các mức bộ nhớ trong bảng chưa tính chuỗi đầu ra. Hai khóa phân biệt trong miền của B có hiệu tuyệt đối từ 1 đến 100, nên chúng có phần dư khác nhau modulo 101. Vì vậy mảng 101 ô lưu được tần suất riêng của từng khóa.
