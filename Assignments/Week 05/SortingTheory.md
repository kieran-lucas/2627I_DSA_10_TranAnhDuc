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

## Câu 3 · Nhận diện vết sắp xếp (COS226 s25, bài 3)

Các cột từ trái sang phải là **A, F, D, B, E, C, G**.

| Cột | Dấu hiệu |
|---|---|
| 2 · Heapsort | 12 khóa lớn nhất nằm ở cuối mảng theo thứ tự tăng dần. 12 khóa đầu vẫn tạo max-heap có gốc 45. |
| 3 · Mergesort | Hai nửa dài 12 đã được sắp xếp riêng. Mỗi nửa chứa đúng các khóa trong nửa tương ứng của mảng gốc. |
| 4 · Selection Sort | 12 vị trí đầu chứa đúng 12 khóa nhỏ nhất theo thứ tự. Khóa kế tiếp là 50, trong khi 46 vẫn nằm phía sau. |
| 5 · Quicksort | Pivot đầu tiên 66 về vị trí thứ 17. Mọi khóa bên trái nhỏ hơn 66 và mọi khóa bên phải lớn hơn 66. |
| 6 · Insertion Sort | 16 phần tử đầu của mảng gốc đã được sắp xếp. Tám phần tử còn lại vẫn ở vị trí ban đầu. |

## Câu 4 · Nhận diện vết sắp xếp (COS226 f24, bài 3)

Các cột từ trái sang phải là **A, D, C, E, B, F, G**.

| Cột | Dấu hiệu |
|---|---|
| 2 · Mergesort | Hai đoạn đầu dài 6 đã được sắp xếp riêng thành `14 22 45 49 57 97` và `24 40 63 65 68 93`. Đây là trạng thái ngay trước khi trộn hai đoạn ấy. |
| 3 · Insertion Sort | 16 phần tử đầu của mảng gốc đã được sắp xếp. Tám phần tử cuối vẫn ở vị trí ban đầu. |
| 4 · Quicksort | Pivot đầu tiên 49 về vị trí thứ 10. Các khóa nhỏ hơn 49 nằm bên trái và các khóa lớn hơn nằm bên phải. |
| 5 · Selection Sort | 12 vị trí đầu chứa đúng 12 khóa nhỏ nhất theo thứ tự. Sau khóa 57 là 75, trong khi 58 vẫn nằm phía sau. |
| 6 · Heapsort | 12 khóa lớn nhất nằm ở cuối mảng theo thứ tự tăng dần. 12 khóa đầu vẫn tạo max-heap có gốc 57. |

## 2.2.2 · Vết chạy Mergesort top-down

Mảng ban đầu là `E A S Y Q U E S T I O N`. Chỉ số bắt đầu từ 0. Với mỗi đoạn `lo..hi`, lấy `mid = ⌊(lo + hi)/2⌋`, sắp xếp nửa trái rồi nửa phải, sau đó trộn hai nửa.

| `merge(lo, mid, hi)` | Toàn bộ mảng sau khi trộn |
|---|---|
| `(0, 0, 1)` | `A E S Y Q U E S T I O N` |
| `(0, 1, 2)` | `A E S Y Q U E S T I O N` |
| `(3, 3, 4)` | `A E S Q Y U E S T I O N` |
| `(3, 4, 5)` | `A E S Q U Y E S T I O N` |
| `(0, 2, 5)` | `A E Q S U Y E S T I O N` |
| `(6, 6, 7)` | `A E Q S U Y E S T I O N` |
| `(6, 7, 8)` | `A E Q S U Y E S T I O N` |
| `(9, 9, 10)` | `A E Q S U Y E S T I O N` |
| `(9, 10, 11)` | `A E Q S U Y E S T I N O` |
| `(6, 8, 11)` | `A E Q S U Y E I N O S T` |
| `(0, 5, 11)` | `A E E I N O Q S S T U Y` |
