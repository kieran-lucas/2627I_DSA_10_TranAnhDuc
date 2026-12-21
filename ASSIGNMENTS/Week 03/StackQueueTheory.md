# Stack và Queue

## 1.3.3 - Chuỗi pop hợp lệ

Tiến hành đẩy theo thứ tự 0 đến 9. Khi cần lấy ra một khóa chưa được đẩy, đẩy đến khóa đó rồi pop. Nếu khóa đã được đẩy và còn nằm dưới đỉnh thì không thể lấy nó ra trước khóa ở đỉnh.

| Phương án | Kết quả | Kiểm tra |
|---|---|---|
| a | Có thể | Khóa lớn nhất đã push trước mỗi pop lần lượt là `4 4 4 4 4 9 9 9 9 9`. |
| b | Không thể | Sau khi pop `4 6 8 7 5 3 2 9`, đỉnh là 1 nhưng đề cần pop 0. |
| c | Có thể | Mốc push `2 5 6 7 7 8 9 9 9 9`. |
| d | Có thể | Mốc push `4 4 4 4 4 5 6 7 8 9`. |
| e | Có thể | Mốc push `1 2 3 4 5 6 9 9 9 9`. |
| f | Không thể | Sau khi pop `0 4 6 5 3 8`, stack từ đáy lên là `1 2 7`, cần pop 1. |
| g | Không thể | Sau khi pop `1 4 7 9 8 6 5 3`, stack còn `0 2`, cần pop 0. |
| h | Có thể | Mốc push `2 2 4 4 6 6 8 8 9 9`. |

Vậy các chuỗi không thể có là **b, f, g**. Các mốc của những chuỗi còn lại xác định một lịch push/pop cụ thể.

## 1.3.6 - Dùng stack biến đổi queue

Nếu queue ban đầu theo thứ tự đầu đến cuối là $q_1,\ldots,q_n$, vòng đầu lấy $q_1$ trước và $q_n$ cuối. Lúc đó stack có $q_n$ ở đỉnh. Vòng sau pop theo thứ tự $q_n,\ldots,q_1$ và enqueue từng phần tử vào queue đang rỗng. Queue kết quả đảo ngược thứ tự ban đầu. Hai vòng dùng $\Theta(n)$ thời gian và $\Theta(n)$ bộ nhớ phụ.

## 1.3.13 - Chuỗi dequeue hợp lệ

Queue theo FIFO. Nếu đã in đủ mười giá trị, thứ tự bắt buộc là `0 1 2 3 4 5 6 7 8 9`, bất kể thời điểm xen kẽ hai thao tác. Vậy chỉ a có thể xuất hiện. Các phương án **b, c và d** lấy 4, 2 hoặc 4 trước 0, trái với invariant FIFO.

## 1.4.32 - Truy cập mảng khấu hao của resizing-array stack

Gọi $n$ là số phần tử và $m$ là dung lượng hiện tại. Mảng tăng gấp đôi khi đầy và giảm nửa khi còn một phần tư. Mỗi lần chuyển một phần tử cần hai truy cập mảng, một lần đọc và một lần ghi. Dùng thế năng

$$
\Phi(n,m)=
\begin{cases}
2(2n-m), & n\ge m/2,\\
2(m/2-n), & n<m/2.
\end{cases}
$$

- Không đổi kích thước thì số truy cập trực tiếp và độ tăng thế năng đều bị chặn bởi hằng số.
- Khi push vào mảng đầy, trước thao tác $\Phi=2m$. Sau đổi dung lượng thành $2m$ rồi thêm phần tử, $\Phi=4$. Độ giảm thế năng trả cho $2m$ lượt truy cập của việc chép, còn một hằng số.
- Khi pop làm $n$ giảm từ $m/4+1$ xuống $m/4$, thế năng cũ là $m/2-2$ và thế năng mới là 0. Việc chép $m/4$ phần tử tốn $m/2$ lượt truy cập, cũng chỉ còn một hằng số sau khi trừ thế năng. Các dung lượng nhỏ nhất là trường hợp hằng số.

Cộng chi phí khấu hao của $M$ thao tác được $O(M)$. Stack bắt đầu với dung lượng hằng số và $\Phi\ge0$, nên tổng truy cập thật là $O(M)$. Mỗi thao tác hợp lệ cũng có ít nhất một truy cập ô dữ liệu, cho cận dưới $\Omega(M)$.

## Chi phí các bài thực hành

Stack dung lượng cố định, stack liên kết và queue mảng vòng dung lượng cố định mất $O(1)$ cho mỗi thao tác cơ bản. Với queue tăng giảm kích thước, chi phí là $O(1)$ khấu hao vì giữa hai lần đổi kích thước có đủ thao tác để trả chi phí chép. Kiểm tra ngoặc, chuyển infix và tính postfix đều dùng $O(n)$ thời gian và $O(n)$ bộ nhớ phụ theo độ dài đầu vào.

## 1.3.10 và 1.3.11 - Infix và postfix

Trong `12 + 3 * 4`, giữ `12` thành một token. Khi gặp `*`, dấu `+` còn trong stack vì có độ ưu tiên thấp hơn. Kết quả là `12 3 4 * +`. Dấu `-` đứng ở vị trí đang chờ toán hạng được ghi `u-` để trình tính chỉ lấy một số khỏi stack.

| Infix | Postfix | Giá trị |
|---|---|---:|
| `12 + 3 * 4` | `12 3 4 * +` | 24 |
| `-2 ^ 2` | `2 2 ^ u-` | −4 |
| `2 ^ -3` | `2 3 u- ^` | 0,125 |
| `2 ^ 3 ^ 2` | `2 3 2 ^ ^` | 512 |

Khi gặp dấu `^` thứ hai, dấu `^` thứ nhất vẫn chờ trong stack. Do đó `3 ^ 2` được tính trước. Chương trình chuyển đổi cũng nhận tên biến để tạo postfix, còn trình tính nhận toán hạng là số. [Chuyển infix](w3_tailop_25021739.java) · [Tính postfix](EvaluatePostfix.java)

## Self-printing queue - COS226 Fall 2024, câu 6

**a)** Hàng đợi được in sau mỗi ba thao tác.

| Sau thao tác thứ | Nội dung được in |
|---:|---|
| 3 | `1` |
| 6 | `2 3` |
| 9 | `3 4 5` |
| 12 | `4 5 6 7` |

Chuỗi kết quả là `1 2 3 3 4 5 4 5 6 7`.

**b)** Nếu một lần `enqueue` kích hoạt in, chương trình in cả $n+1$ phần tử trong hàng đợi. Thời gian xấu nhất của một thao tác là $\Theta(n)$.

**c)** Với $n$ thao tác, có $k = \lfloor n/3 \rfloor$ lượt in. Sau thao tác thứ $3j$, hàng đợi có nhiều nhất $3j$ phần tử. Dãy toàn `enqueue` đạt cận này ở mọi lượt in, nên số phần tử được in trong trường hợp xấu nhất là

$$
3 + 6 + \cdots + 3k = \frac{3k(k+1)}{2}.
$$

Tính cả $n$ thao tác trên hàng đợi, tổng chi phí là $\Theta(n^2)$. Chi phí khấu hao mỗi thao tác là $\Theta(n)$.

## Bài 1 - Thử nghiệm các cài đặt Stack và Queue

Cả bốn chương trình đọc cùng dãy từ stdin. Mỗi dấu `-` tương ứng với một lần lấy phần tử ra.

```text
to be or not to - be - - that - - - is
```

| Lớp mẫu trong `edu.princeton.cs.algs4` | Kết quả chạy |
|---|---|
| Stack | `to be not that or be (2 left on stack)` |
| ResizingArrayStack | `to be not that or be (2 left on stack)` |
| Queue | `to be or not to be (2 left on queue)` |
| ResizingArrayQueue | `to be or not to be (2 left on queue)` |

Hai bản stack in cùng thứ tự LIFO. Hai bản queue in cùng thứ tự FIFO. Kết thúc mỗi lượt còn hai phần tử trong cấu trúc.
