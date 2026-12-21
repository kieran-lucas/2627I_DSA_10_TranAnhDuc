# Câu 5 · So sánh trên mảng xen kẽ

Mảng dài 2n có dạng `1, n+1, 2, n+2, …, n, 2n`.

| Thuật toán | Số phép so sánh |
|---|---:|
| Selection Sort | ∼ 2n² |
| Insertion Sort | ∼ ½n² |
| Merge Sort top-down | ∼ ³⁄₂ n lg n |

Selection Sort có `(2n)(2n−1)/2` phép so sánh. Với Insertion Sort, mỗi lần dịch thành công tương ứng với một nghịch thế. Khóa `n+i` đứng trước `n−i` khóa nhỏ hơn nó. Tổng số nghịch thế bằng `n(n−1)/2`. Mỗi lượt chèn có thể thêm một lần so sánh thất bại, tổng phần này là O(n).

Khi merge hai nửa đã sắp xếp của một đoạn độ dài m, merge lần lượt lấy các khóa thấp của nửa trái, các khóa thấp của nửa phải, rồi các khóa cao của nửa trái. Các khóa cao còn lại của nửa phải được chép thẳng. Mỗi nửa chứa xấp xỉ m/4 khóa cao, nên số so sánh trên một lượt là `3m/4 + O(1)`. Trên mỗi tầng, các đoạn có tổng độ dài 2n, cho hạng chính 3n/2. Có khoảng lg n tầng và tổng sai số O(n).

## COS226 Fall 2024, câu 7 - Số phép so sánh

Đặt $m=4n$ và $k=\lg n$. Nửa trái có $2n$ khóa bằng $2n$. Nửa phải dài $2n$, đã tăng dần và mọi khóa đều nhỏ hơn $2n$.

| Thuật toán chuẩn | Kết quả |
|---|---:|
| Selection Sort | $\sim 8n^2$ |
| Insertion Sort | $\sim 4n^2$ |
| Mergesort top-down | $\sim 2n\lg n$ |
| 3-way Quicksort sau shuffle giảm dần | $\Theta(n)$ |

- **Selection.** Mỗi lượt xét toàn bộ phần chưa sắp. Tổng là $\binom{4n}{2}=8n^2-2n$.
- **Insertion.** Có đúng $(2n)(2n)=4n^2$ nghịch thế giữa hai nửa, và không có nghịch thế nội bộ. Mỗi nghịch thế ứng với một so sánh thành công trong vòng dịch hoặc đổi chỗ. Các so sánh kết thúc lượt chèn đóng góp thêm nhiều nhất $4n-1$.
- **Merge.** Các lần trộn nằm hoàn toàn trong một nửa đều có hai run đã theo thứ tự tương đối. Do chọn run trái khi bằng nhau, lần trộn độ dài $s$ có $s/2$ so sánh. Mỗi tầng trong mỗi nửa do đó dùng $n$ so sánh, với $\lg(2n)$ tầng. Lần trộn cuối lấy hết nửa phải trong $2n$ so sánh. Tổng là $2n\lg n+4n$.
- **Quicksort ba ngả.** Mảng sau shuffle theo giả thiết gồm các khối giảm dần. Pivot đầu là $2n$. Khi quét mỗi khóa nhỏ hơn, thuật toán đưa nó qua biên trái theo thứ tự gặp, nên phần còn lại vẫn giảm dần. Khối bằng pivot được đặt xong, chỉ còn bài toán dài $2n$. Tiếp tục gặp các đoạn có độ dài $4n,2n,n,\ldots,2$. Mỗi đoạn dài $s$ dùng đúng $s-1$ lần gọi `compareTo` ở thuật toán chuẩn. Tổng nhỏ hơn $8n$ và lần đầu đã dùng $4n-1$.

[Đáp án COS226 Fall 2024, câu 7](https://www.cs.princeton.edu/courses/archive/fall25/cos226/exams/mid-f24-sol.pdf).

## 2.3.1 - Vết Hoare partition

Đánh số 0-11 và lấy pivot `E` ở ô 0. Mũi trái dừng ở khóa $\ge E$, mũi phải dừng ở khóa $\le E$. Hai mũi đều tiến ít nhất một ô trong mỗi lượt quét.

| i | j | a[i] | a[j] | Trước phép đổi | Sau phép đổi |
|---:|---:|---|---|---|---|
| 2 | 6 | S | E | `E A S Y Q U E S T I O N` | Đổi 2 và 6 → `E A E Y Q U S S T I O N` |
| 3 | 2 | Y | E | `E A E Y Q U S S T I O N` | Hai chỉ số vượt nhau. Đổi 0 và 2 → `E A E Y Q U S S T I O N`. |

Hàm trả về `j = 2`. Ô 0 và 2 đều chứa `E` ngay trước lần đổi pivot, nên quan sát theo giá trị thì mảng giữ nguyên. Phần bên trái là `E A` và phần bên phải chỉ có khóa lớn hơn pivot.

## 2.3.2 - Vết Quicksort không shuffle

Dùng đúng partition của 2.3.1, phân hoạch đoạn trái trước đoạn phải. Mỗi dòng là trạng thái sau khi đưa pivot về vị trí `j`. Đoạn dài 0 hoặc 1 không gọi partition.

| lo | hi | pivot | j | Toàn bộ mảng sau partition |
|---:|---:|---|---:|---|
| 0 | 11 | E | 2 | `E A E Y Q U S S T I O N` |
| 0 | 1 | E | 1 | `A E E Y Q U S S T I O N` |
| 3 | 11 | Y | 11 | `A E E N Q U S S T I O Y` |
| 3 | 10 | N | 4 | `A E E I N U S S T Q O Y` |
| 5 | 10 | U | 10 | `A E E I N O S S T Q U Y` |
| 5 | 9 | O | 5 | `A E E I N O S S T Q U Y` |
| 6 | 9 | S | 7 | `A E E I N O Q S T S U Y` |
| 8 | 9 | T | 9 | `A E E I N O Q S S T U Y` |

## 2.3.4 - Sáu đầu vào xấu nhất

Có thể chọn sáu mảng tăng chặt dưới đây. Đề không yêu cầu chúng dùng cùng tập khóa.

| Mảng |
|---|
| `0 1 2 3 4 5 6 7 8 9` |
| `-5 -4 -3 -2 -1 0 1 2 3 4` |
| `1 3 5 7 9 11 13 15 17 19` |
| `0 1 4 9 16 25 36 49 64 81` |
| `1 2 4 8 16 32 64 128 256 512` |
| `10 20 21 22 40 41 42 70 80 100` |

Trên mỗi đoạn, pivot đầu là khóa nhỏ nhất. Mũi phải đi hết về pivot, pivot nằm nguyên chỗ và lần sau còn một đoạn ngắn hơn đúng một phần tử. Với đoạn dài $m$, hai mũi cộng lại thực hiện nhiều nhất $m+1$ lần gọi hàm so sánh `less`, vì mỗi lần gọi dịch đúng một mũi và hai mũi dừng khi gặp hoặc vừa vượt nhau. Mỗi đoạn của sáu mảng đều đạt $m+1$ lời gọi, tính cả lời gọi với chính pivot làm lính canh. Tổng là $\sum_{m=2}^{10}(m+1)=63$. Nếu chỉ tính lời gọi `compareTo` giữa hai khóa khác nhau, bỏ lời gọi lính canh và được 54. Hai trường hợp đều cho bậc $\Theta(N^2)$ khi tăng $N$.

## 2.3.8 - Mọi khóa bằng nhau

Ở partition Hoare chuẩn, mỗi mũi dừng ngay ở ô tiếp theo vì phép so sánh là nghiêm ngặt. Hai mũi dịch đối xứng, nên pivot cuối cùng nằm gần giữa. Không shuffle cũng cho cùng kết quả.

Với đoạn $m\ge2$, số lời gọi `less` trong partition là $2\lceil m/2\rceil$. Hai đoạn con có $\lfloor m/2\rfloor$ và $m-1-\lfloor m/2\rfloor$ phần tử. Do đó

$$
C(m)=C(\lfloor m/2\rfloor)+C(m-1-\lfloor m/2\rfloor)+2\lceil m/2\rceil,\qquad C(0)=C(1)=0.
$$

Có $\lg N+O(1)$ tầng. Chi phí theo độ dài đoạn giảm dần vì mỗi partition loại một pivot, tổng phần chênh lệch trên mọi tầng là $O(N)$. Chi phí do làm tròn ở từng partition cũng cộng lại thành $O(N)$. Kết quả $C(N)=N\lg N+O(N)=\Theta(N\log N)$. Quy tắc dừng ở khóa bằng pivot là điều giúp tránh chia lệch. Phiên bản ba ngả chỉ cần một lần phân hoạch và mất $\Theta(N)$ trên đầu vào này.
