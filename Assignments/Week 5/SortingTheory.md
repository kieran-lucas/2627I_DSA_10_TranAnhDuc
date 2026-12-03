# Lý thuyết sắp xếp

## Câu 1 · Nhận diện vết sắp xếp

Các cột từ trái sang phải là **A, C, D, F, E, B, G**.

| Cột | Dấu hiệu |
|---|---|
| 2 · Insertion | 16 phần tử đầu đã được sắp thứ tự và đúng là 16 phần tử đầu của mảng gốc. Phần đuôi chưa đổi. |
| 3 · Merge top-down | Các đoạn liên tiếp dài 12, 6 và 6 đã có thứ tự riêng. |
| 4 · Heap | Toàn bộ 24 phần tử tạo max-heap. Gốc là 95, mỗi cha lớn hơn hoặc bằng hai con. |
| 5 · Quick | Pivot đầu 37 đã về vị trí thứ 7. Bên trái toàn số nhỏ hơn 37 và bên phải toàn số lớn hơn. |
| 6 · Selection | 13 vị trí đầu đã chứa đúng 13 khóa nhỏ nhất theo thứ tự. |

## Câu 2 · Mystery Sort

- **a.** Chọn phát biểu 2 và 4. Mỗi lượt đẩy phần tử lớn nhất còn lại tới cuối đoạn đang xét. Vì vậy khi bắt đầu lượt i, i phần tử cuối đã đúng thứ tự và là i phần tử lớn nhất.
- **b.** Có. Chỉ dùng biến đếm, cờ và bộ nhớ hằng số để đổi chỗ.
- **c.** Có. Hai phần tử bằng nhau chỉ có thể đổi thứ tự tương đối nếu bị đổi chỗ khi kề nhau. Điều kiện `less` nghiêm ngặt loại trường hợp đó.
- **d.** Mảng tăng dần có **0** lần đổi chỗ. Trường hợp tốt nhất có **n − 1 ∼ n** lần gọi `less`. Trường hợp xấu nhất có **n(n − 1)/2 ∼ ½n²** lần, chẳng hạn với mảng giảm dần.
