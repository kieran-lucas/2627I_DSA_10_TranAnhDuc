# Câu 2 · Đổi cây đỏ đen sang cây 2–3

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
