# Bài 5 · So sánh ba cách tìm Missing Numbers

Gọi n và m là kích thước hai danh sách, u là số giá trị phân biệt đã gặp, r là số giá trị cần in và R là độ rộng miền giá trị của B tính cả hai đầu. Theo đề, A là danh sách sau khi bỏ một số lần xuất hiện khỏi B và R ≤ 101.

| Cách | Thời gian | Bộ nhớ |
|---|---|---|
| HashMap | O(n + m + u + r log r) kỳ vọng. Cập nhật hiệu tần suất cho từng giá trị, duyệt u mục rồi sort r giá trị thiếu. | O(u + r) |
| Sort | O(n log n + m log m) cho hai lượt sắp xếp, cộng một lượt quét hai mảng O(n + m). | O(n + m) để lưu hai mảng theo mã hiện tại, cộng bộ nhớ nội bộ của sort. |
| Counting Sort | O(n + m + R). Đếm trực tiếp khi đọc và in theo thứ tự tăng trong miền của B. | O(101) cho mảng đếm của bản hiện tại. |

Cả ba chương trình còn dùng bộ nhớ cho chuỗi đầu ra. Counting Sort có lợi khi miền giá trị hẹp. Hai khóa khác nhau trong miền con dài tối đa 101 không trùng phần dư modulo 101, nên phép đánh chỉ số bằng phần dư vẫn cho số đếm chính xác.
