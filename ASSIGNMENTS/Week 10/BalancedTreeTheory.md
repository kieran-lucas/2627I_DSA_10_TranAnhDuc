# Lý thuyết cây tìm kiếm cân bằng

## Câu 2 · Đổi cây đỏ đen sang cây 2–3

**B.** Sau khi gộp các nút nối bằng cạnh đỏ, gốc vẫn là 30. Con trái là `[13, 20]`, có ba con `[9, 10]`, `[14, 17]` và `[25]`. Con phải là 50, có hai con `[45]` và `[52, 57]`.

## 3.3.1 · Chèn E A S Y Q U T I O N vào cây 2–3

Khi một nút tạm có ba khóa, tách nút thành hai và đưa khóa giữa lên nút cha.

| Sau khi chèn | Lần tách nút |
|---|---|
| S | Nút `[A E S]` tách, `E` lên làm gốc. |
| Q | Nút `[Q S Y]` tách, đưa `S` lên gốc `[E S]`. |
| T | Nút `[T U Y]` tách, đưa `U` lên. Gốc tạm `[E S U]` cũng tách, `S` lên làm gốc mới. |
| O | Nút `[I O Q]` tách, đưa `O` lên nút `[E O]`. |

Sau khi chèn `N` vào lá `[I]`, cây cuối cùng là

```text
[S]
├─ [E O]
│  ├─ [A]
│  ├─ [I N]
│  └─ [Q]
└─ [U]
   ├─ [T]
   └─ [Y]
```

## Goodrich & Tamassia · Bài 6 · Thứ tự chèn vào cây 2–3

**James sai.** Cùng bốn khóa `1, 2, 3, 4` cho hai cây khác nhau.

| Thứ tự chèn | Gốc | Con trái | Con phải |
|---|---|---|---|
| `1, 2, 3, 4` | `[2]` | `[1]` | `[3 4]` |
| `4, 3, 2, 1` | `[3]` | `[1 2]` | `[4]` |

Ở thứ tự đầu, ba khóa đầu tạo nút tạm `[1 2 3]`, nên `2` được đưa lên làm gốc. Ở thứ tự sau, nút tạm là `[2 3 4]`, nên `3` được đưa lên làm gốc. Khóa cuối được chèn vào một lá còn chỗ trong cả hai trường hợp.

## Goodrich & Tamassia · Bài 11 · Sắp xếp bằng cây đỏ đen

Chèn lần lượt các khóa vào cây đỏ đen, rồi duyệt inorder để xuất chúng theo thứ tự tăng dần. Nếu một khóa xuất hiện nhiều lần, lưu số lần xuất hiện tại nút của khóa đó và xuất khóa đủ số lần khi duyệt.

Mỗi lần chèn hoặc cập nhật mất O(log n) trong trường hợp xấu nhất vì cây đỏ đen có chiều cao O(log n). Duyệt cây và xuất n khóa mất O(n), nên tổng thời gian là **O(n log n)** trong trường hợp xấu nhất.

## Goodrich & Tamassia · Bài 12 · Kết quả duyệt inorder

Trong BST thường và cây đỏ đen, mọi khóa ở cây con trái nhỏ hơn khóa ở nút hiện tại, còn mọi khóa ở cây con phải lớn hơn. Vì vậy, thứ tự `trái → khóa → phải` xuất các khóa theo thứ tự tăng dần.

Quy tắc tương tự áp dụng cho cây 2–3. Với nút chứa hai khóa `a < b`, duyệt theo thứ tự `con trái → a → con giữa → b → con phải`. Ba cây chứa cùng một tập khóa đều cho cùng một dãy tăng dần khi duyệt inorder.

## Goodrich & Tamassia - Bài 8

Ký hiệu `[a b](L,M,R)` là nút 3 của cây 2-3. Trong LLRB, `kR` và `kB` ghi màu liên kết đi vào nút khóa `k`, và gốc luôn đen. Nút lá chỉ ghi khóa, hoặc cặp khóa đối với cây 2-3. Dấu `-` biểu thị con rỗng.

| Khóa vừa chèn | Cây 2-3 | Cây đỏ đen nghiêng trái |
|---:|---|---|
| 5 | `[5]` | `5B` |
| 16 | `[5 16]` | `16B(5R,-)` |
| 22 | `[16]([5], [22])` | `16B(5B,22B)` |
| 45 | `[16]([5], [22 45])` | `16B(5B,45B(22R,-))` |
| 2 | `[16]([2 5], [22 45])` | `16B(5B(2R,-),45B(22R,-))` |
| 10 | `[5 16]([2], [10], [22 45])` | `16B(5R(2B,10B),45B(22R,-))` |
| 18 | `[16]([5]([2], [10]), [22]([18], [45]))` | `16B(5B(2B,10B),22B(18B,45B))` |
| 30 | `[16]([5]([2], [10]), [22]([18], [30 45]))` | `16B(5B(2B,10B),22B(18B,45B(30R,-)))` |
| 50 | `[16]([5]([2], [10]), [22 45]([18], [30], [50]))` | `16B(5B(2B,10B),45B(22R(18B,30B),50B))` |
| 12 | `[16]([5]([2], [10 12]), [22 45]([18], [30], [50]))` | `16B(5B(2B,12B(10R,-)),45B(22R(18B,30B),50B))` |
| 1 | `[16]([5]([1 2], [10 12]), [22 45]([18], [30], [50]))` | `16B(5B(2B(1R,-),12B(10R,-)),45B(22R(18B,30B),50B))` |

Chèn 22 đẩy 16 thành gốc. Chèn 10 tách lá `[2 5 10]` và đưa 5 lên gốc. Chèn 18 đưa 22 lên và làm gốc tách, đẩy 16 lên làm gốc mới. Chèn 50 đưa 45 lên cha chứa 22. Mọi lá của cây 2-3 cuối cùng ở độ sâu 2. Trong LLRB không có link phải đỏ hoặc hai link đỏ nối tiếp, và mọi đường từ gốc đến link rỗng có cùng số nút đen.

## Bài 6 - Chèn vào cây AVL

Chèn lần lượt `30, 10, 20`. Khi chèn 20, nút 30 lệch trái nhưng con trái 10 lệch phải. Xoay trái tại 10 đưa 20 lên làm con trái của 30. Xoay phải tại 30 cho cây `20(10,30)`. Mỗi lần xoay cập nhật chiều cao của nút hạ xuống trước, rồi dùng chiều cao đó để cập nhật nút mới lên trên. [SelfBalancingTree.java](bai6/SelfBalancingTree.java)

## 3.3.4 - Cận chiều cao cây 2-3

Gọi $h$ là chiều cao theo số cạnh. Cây có tất cả lá cùng độ sâu. Nếu mọi nút là nút 2 thì tầng $i$ có $2^i$ khóa. Đó là số khóa nhỏ nhất tại độ cao $h$ vì mỗi nút có ít nhất một khóa và mỗi nút trong có ít nhất hai con. Tương tự, với toàn nút 3, tầng $i$ có $2\cdot3^i$ khóa và đạt số khóa lớn nhất. Do đó

$$
2^{h+1}-1\le N\le 3^{h+1}-1
\quad\Longrightarrow\quad
\lceil\log_3(N+1)\rceil-1\le h\le\lfloor\log_2(N+1)\rfloor-1.
$$

Cận dưới có hạng chính $\log_3 N\approx0.631\lg N$ và cận trên có hạng chính $\lg N$.

## 3.3.9 - Kiểm tra bốn cây trong hình

| Hình | Hợp lệ | Lý do |
|---|---|---|
| (i) | Không | Đường qua `C-A` có ít nút đen hơn đường qua `C-Y-H`. |
| (ii) | Không | Đường `E-D-C-A` có E và C đen, trong khi `E-H-G` có E, H, G đen. |
| (iii) | Có | Cây BST và mọi link đều đen. Các link rỗng ở cùng độ sâu. |
| (iv) | Có | Các link đỏ nằm bên trái C và Y, và không nối tiếp. Mọi đường có H và đúng một trong C hoặc Y là hai nút đen trước link rỗng. |

Đếm số nút đen không gồm link rỗng. Nếu tính link rỗng đen, mọi đường cùng cộng thêm 1.

## 3.3.20 - Internal path length của cây hoàn hảo

Với $N=2^{h+1}-1$, tầng $d$ có đúng $2^d$ nút. Tổng độ sâu là

$$
P_h=\sum_{d=0}^{h}d\,2^d
=(h-1)2^{h+1}+2
=(N+1)(\lg(N+1)-2)+2.
$$

Có thể suy ra bằng cách lấy $2P_h$ trừ $P_h$ theo từng tầng. Kết quả là $h2^{h+1}-\sum_{d=1}^h2^d$, tức công thức trên, và cho 0 khi $N=1$.
