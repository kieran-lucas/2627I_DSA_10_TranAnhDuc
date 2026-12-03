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
