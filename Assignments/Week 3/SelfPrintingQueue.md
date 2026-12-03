# Bài 1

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
