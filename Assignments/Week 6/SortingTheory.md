# Câu 5 · So sánh trên mảng xen kẽ

Mảng dài 2n có dạng `1, n+1, 2, n+2, …, n, 2n`.

| Thuật toán | Số phép so sánh |
|---|---:|
| Selection Sort | ∼ 2n² |
| Insertion Sort | ∼ ½n² |
| Merge Sort top-down | ∼ ³⁄₂ n lg n |

Selection Sort có `(2n)(2n−1)/2` phép so sánh. Với Insertion Sort, mỗi lần dịch thành công tương ứng với một nghịch thế. Chỉ số `n+i` đứng trước và lớn hơn `n−i` khóa thuộc nửa giá trị thấp. Tổng bằng `n(n−1)/2`. Mỗi lượt chèn có thể thêm một lần so sánh thất bại, tổng phần này là O(n).

Khi merge hai nửa đã sắp xếp của một đoạn độ dài m, merge lần lượt lấy các khóa thấp của nửa trái, các khóa thấp của nửa phải, rồi các khóa cao của nửa trái. Các khóa cao còn lại của nửa phải được chép thẳng. Mỗi nửa chứa xấp xỉ m/4 khóa cao, nên số so sánh trên một lượt là `3m/4 + O(1)`. Trên mỗi tầng, các đoạn có tổng độ dài 2n, cho hạng chính 3n/2. Có khoảng lg n tầng và tổng sai số O(n).
