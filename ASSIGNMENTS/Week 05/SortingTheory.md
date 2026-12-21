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

## 2.2.3 - Vết chạy Mergesort bottom-up

Bắt đầu với `E A S Y Q U E S T I O N`. Mỗi vòng ghép hai run kề nhau, lần lượt với độ dài run $1,2,4,8$. Chỉ số bắt đầu từ 0. Khi hai khóa bằng nhau, lấy khóa ở run trái trước.

| Độ dài run | merge(lo, mid, hi) | Toàn bộ mảng sau merge |
|---:|---|---|
| 1 | (0, 0, 1) | `A E S Y Q U E S T I O N` |
| 1 | (2, 2, 3) | `A E S Y Q U E S T I O N` |
| 1 | (4, 4, 5) | `A E S Y Q U E S T I O N` |
| 1 | (6, 6, 7) | `A E S Y Q U E S T I O N` |
| 1 | (8, 8, 9) | `A E S Y Q U E S I T O N` |
| 1 | (10, 10, 11) | `A E S Y Q U E S I T N O` |
| 2 | (0, 1, 3) | `A E S Y Q U E S I T N O` |
| 2 | (4, 5, 7) | `A E S Y E Q S U I T N O` |
| 2 | (8, 9, 11) | `A E S Y E Q S U I N O T` |
| 4 | (0, 3, 7) | `A E E Q S S U Y I N O T` |
| 8 | (0, 7, 11) | `A E E I N O Q S S T U Y` |

Ở vòng độ dài 4, run `I N O T` ở cuối đã đúng thứ tự và đứng riêng. Vòng độ dài 8 trộn run đó với tám phần tử đầu.

## 2.2.5 - Kích thước các lần merge khi N = 39

Mỗi số bên dưới là tổng độ dài hai đoạn truyền vào một lần `merge`. Đoạn dài 1 không gọi `merge`.

**Top-down.** Đoạn gốc tách thành nửa trái dài 20 và nửa phải dài 19. Xử lý đệ quy trái trước, phải sau, rồi trộn hai nửa. Với mỗi đoạn dài $m$, hai đoạn con có độ dài $\lceil m/2\rceil$ và $\lfloor m/2\rfloor$.

| Phần đang xử lý | Kích thước các lần merge theo thứ tự gọi |
|---|---|
| Nửa trái dài 20 | `2 3 2 5 2 3 2 5 10 2 3 2 5 2 3 2 5 10 20` |
| Nửa phải dài 19 | `2 3 2 5 2 3 2 5 10 2 3 2 5 2 2 4 9 19` |
| Trộn hai nửa gốc | `39` |

**Bottom-up.** Duyệt từ trái sang phải ở mỗi lượt. Một run cuối đứng riêng được giữ nguyên. Nếu run cuối ghép được với run trước nhưng bị ngắn hơn độ dài chuẩn, lấy đúng số phần tử còn lại. Ký hiệu $\times$ trong bảng là số lần lặp.

| Độ dài run chuẩn | Kích thước các lần merge theo thứ tự | Cặp độ dài được ghép |
|---:|---|---|
| 1 | $2\times 19$ | 19 cặp $(1,1)$, một run dài 1 đứng riêng |
| 2 | $4\times 9$, rồi 3 | 9 cặp $(2,2)$, rồi $(2,1)$ |
| 4 | $8\times 4$, rồi 7 | 4 cặp $(4,4)$, rồi $(4,3)$ |
| 8 | $16\times 2$ | 2 cặp $(8,8)$, một run dài 7 đứng riêng |
| 16 | 32 | $(16,16)$, một run dài 7 đứng riêng |
| 32 | 39 | $(32,7)$ |

Mỗi cách có 38 lần merge, vì mỗi lần ghép hai run thành một và cuối cùng chỉ còn một run từ 39 phần tử ban đầu.

## 2.2.7 - Số phép so sánh xấu nhất tăng theo N

Gọi $C(N)$ là số lần so sánh khóa tối đa của Mergesort top-down chuẩn trên mảng $N$ phần tử. Với hai nửa có tổng độ dài $N$, một lần trộn dùng nhiều nhất $N-1$ so sánh. Cận này đạt được khi hai khóa lớn nhất thuộc về hai nửa khác nhau. Khi đó sau $N-2$ lượt lấy khóa, hai nửa vẫn còn mỗi bên một khóa để so sánh. Chọn tập khóa của hai nửa theo điều kiện đó, rồi sắp các khóa trong mỗi nửa theo một hoán vị đạt trường hợp xấu nhất của bài con. Cách chọn này có thể thực hiện đồng thời tại mọi nút đệ quy vì chỉ cần giữ thứ tự tương đối của khóa trong mỗi nửa.

Do đó $C(0)=C(1)=0$ và với $N\ge 2$,

$$
C(N)=C(\lceil N/2\rceil)+C(\lfloor N/2\rfloor)+N-1.
$$

Đặt $D(N)=C(N+1)-C(N)$. Với $N\ge 2$, đặt $k=\lfloor N/2\rfloor$. Khi $N$ tăng thêm một, kích thước hai bài con chuyển từ $(k,k)$ sang $(k+1,k)$ nếu $N$ chẵn, hoặc từ $(k+1,k)$ sang $(k+1,k+1)$ nếu $N$ lẻ. Cả hai trường hợp đều cho $D(N)=D(k)+1$. Ta có $D(1)=1$. Vì $1\le k<N$, quy nạp cho $D(N)>0$ với mọi $N>0$.

Số so sánh trên một đầu vào cụ thể còn phụ thuộc thứ tự khóa. Chẳng hạn trường hợp xấu nhất ở $N=8$ là 17, còn mảng tăng dần ở $N=9$ dùng 16. Tính đơn điệu ở đây áp dụng cho $C(N)$ theo mô hình trường hợp xấu nhất.

## 2.2.8 - Bỏ merge khi hai nửa đã theo thứ tự

Xét đầu vào đã sắp xếp không giảm. Ở mọi đoạn `a[lo..hi]` dài ít nhất 2, hai phần tử ngay hai bên chỗ tách thỏa `a[mid] <= a[mid+1]`. Hai lời gọi đệ quy giữ nguyên mảng vì điều kiện này cũng đúng tại mọi đoạn con. Mỗi nút trong của cây đệ quy do đó chỉ thực hiện một so sánh khóa và bỏ qua `merge()`.

Cây đệ quy có $N$ lá ứng với các đoạn dài 1. Mỗi nút trong có đúng hai con nên có $N-1$ nút trong. Thuật toán thực hiện chính xác $N-1$ phép so sánh khóa với $N\ge 1$, tức $\Theta(N)$ khi $N$ tăng. Với cài đặt dùng một mảng phụ chung, tổng thời gian trên đầu vào này cũng là $\Theta(N)$ vì không có lần trộn nào để chép dữ liệu. Mảng rỗng và mảng một phần tử đều không có so sánh khóa.
