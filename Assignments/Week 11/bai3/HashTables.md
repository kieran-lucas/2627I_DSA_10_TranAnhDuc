# Bài 3 · Vết bảng băm

Dùng `h(k) = k mod 17` với các khóa nguyên đã cho.

## a. Linear probing

| Khóa chèn | Vị trí đã dò | Vị trí đặt |
|---:|---|---:|
| 3 | 3 | 3 |
| 13 | 13 | 13 |
| 6 | 6 | 6 |
| 7 | 7 | 7 |
| 23 | 6 → 7 → 8 | 8 |
| 16 | 16 | 16 |
| 33 | 16 → 0 | 0 |

Các ô khác rỗng. Tìm **6** gặp ngay ô 6, tìm **33** đi từ ô 16 đến ô 0. Tìm **40** đi qua 6, 7, 8 đến ô 9 rỗng nên dừng.

## b. Separate chaining

Mỗi khóa được thêm vào đầu danh sách của bucket.

| Bucket | Thay đổi khi chèn |
|---:|---|
| 3 | 3 |
| 13 | 13 |
| 6 | 6, sau đó 23 → 6 |
| 7 | 7 |
| 16 | 16, sau đó 33 → 16 |

Tìm **6** trong bucket 6 phải đi qua 23. Tìm **33** gặp ngay đầu bucket 16. Tìm **40** trong bucket 6 đi hết 23 → 6 mà không gặp khóa.
