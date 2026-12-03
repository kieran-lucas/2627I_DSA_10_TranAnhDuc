# Bài 3 · Vết bảng băm

Hàm băm cho bảng 17 ô là `h(k) = k mod 17`.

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

Các ô còn lại rỗng. Vết tìm **6** là `6`, vết tìm **33** là `16 → 0`. Vết tìm **40** là `6 → 7 → 8 → 9`. Ô 9 rỗng nên bảng không chứa 40.

## b. Separate chaining

Khóa mới đứng đầu danh sách trong cùng bucket.

| Bucket | Thay đổi khi chèn |
|---:|---|
| 3 | 3 |
| 13 | 13 |
| 6 | 6, sau đó 23 → 6 |
| 7 | 7 |
| 16 | 16, sau đó 33 → 16 |

Tìm **6** trong bucket 6 phải đi qua 23. Tìm **33** gặp ngay đầu bucket 16. Tìm **40** trong bucket 6 đi hết 23 → 6 mà không gặp khóa.
