# Lý thuyết về heap

## Câu 1 · Swim

Sau khi đổi 0 thành 77, các phép so sánh theo thứ tự là **(77, 10), (77, 75), (77, 80)**. Hai lần đầu đổi chỗ. Tới cha 80 thì dừng.

## Câu 2 · Delete-max

Sau khi xóa 80, khóa cuối 50 lên gốc. Các cặp được so sánh theo thứ tự **(75, 70), (50, 75), (10, 55), (50, 55), (20, 30), (50, 30)**. Khóa 50 lần lượt xuống dưới 75 và 55 rồi dừng vì 50 > 30.

## Câu 3 · Kiểm tra hình dạng

Cây trong hình không phải max-heap. Tầng cuối có con của 35 ở bên phải, trong khi hai vị trí con của 65 nằm trước chúng vẫn trống. Cây nhị phân đầy đủ đến tầng áp chót phải lấp tầng cuối từ trái sang phải.

## Câu 4 · Chi phí của MinPQ

**Θ(n log n)** trong trường hợp xấu nhất. Mỗi lần `insert` hoặc `delMin` đi qua tối đa O(log n) tầng của heap. Trong cả chuỗi thao tác, các lần tăng gấp đôi và giảm một nửa kích thước mảng sao chép tổng cộng O(n) phần tử, vì kích thước ở các lần đổi mảng tạo thành các cấp số nhân.

Nếu chèn n khóa phân biệt theo thứ tự giảm dần, khóa thứ k là khóa nhỏ nhất mới và đi từ đáy lên gốc qua ⌊lg k⌋ tầng. Chỉ riêng n lần chèn đã tốn Θ(n log n).

## 2.4.4 · Mảng giảm dần và max-heap

**Có.** Heap lưu theo thứ tự từng tầng, nên chỉ số của nút cha luôn nhỏ hơn chỉ số của các nút con. Trong mảng sắp xếp giảm dần, khóa tại ô trước luôn lớn hơn hoặc bằng khóa tại ô sau. Vì vậy mọi nút cha đều có khóa lớn hơn hoặc bằng khóa của các nút con.

## 2.4.2 - Vì sao chỉ lưu max đã thấy là chưa đủ

Với queue, enqueue 9 rồi 3 và dequeue một lần. Với stack, push 3 rồi 9 và pop một lần. Cả hai còn khóa 3, trong khi biến `max` chỉ theo dõi lịch sử chèn vẫn giữ 9. Muốn trả max hiện thời sau khi xoá phải có thông tin về các khóa còn lại, chẳng hạn lưu max theo từng prefix đối với stack.

## 2.4.5 - Chèn EASYQUESTION vào max-heap

Mảng đánh số từ 1. Phần tử mới được đưa vào cuối, rồi swim qua các chỉ số ghi ở cột giữa.

| Chèn | Đổi chỉ số | Mảng heap |
|---|---|---|
| E | - | `E` |
| A | - | `E A` |
| S | 3↔1 | `S A E` |
| Y | 4↔2, 2↔1 | `Y S E A` |
| Q | - | `Y S E A Q` |
| U | 6↔3 | `Y S U A Q E` |
| E | - | `Y S U A Q E E` |
| S | 8↔4 | `Y S U S Q E E A` |
| T | 9↔4, 4↔2 | `Y T U S Q E E A S` |
| I | - | `Y T U S Q E E A S I` |
| O | - | `Y T U S Q E E A S I O` |
| N | 12↔6 | `Y T U S Q N E A S I O E` |

Heap cuối cùng, với con trái đứng trước con phải

```text
             Y
        /         \
       T           U
     /   \       /   \
    S     Q     N     E
   / \   / \   /
  A   S I   O E
```

## 2.4.6 - Vết heap khi xen kẽ insert và delMax

Mỗi dòng ghi heap theo thứ tự mức, gồm đủ thao tác kể cả khi rỗng. Trong delMax, đổi ô 1 với cuối trước rồi sink. Hai con bằng nhau thì chọn con trái. `1↔1` đánh dấu thao tác trên heap một phần tử.

| Lệnh | Khóa lấy ra | Đổi chỉ số | Mảng heap sau lệnh |
|---|---|---|---|
| `P` | - | - | `P` |
| `R` | - | 2↔1 | `R P` |
| `I` | - | - | `R P I` |
| `O` | - | - | `R P I O` |
| `*` | R | 1↔4, 1↔2 | `P O I` |
| `R` | - | 4↔2, 2↔1 | `R P I O` |
| `*` | R | 1↔4, 1↔2 | `P O I` |
| `*` | P | 1↔3, 1↔2 | `O I` |
| `I` | - | - | `O I I` |
| `*` | O | 1↔3 | `I I` |
| `T` | - | 3↔1 | `T I I` |
| `*` | T | 1↔3 | `I I` |
| `Y` | - | 3↔1 | `Y I I` |
| `*` | Y | 1↔3 | `I I` |
| `*` | I | 1↔2 | `I` |
| `*` | I | 1↔1 | `rỗng` |
| `Q` | - | - | `Q` |
| `U` | - | 2↔1 | `U Q` |
| `E` | - | - | `U Q E` |
| `*` | U | 1↔3, 1↔2 | `Q E` |
| `*` | Q | 1↔2 | `E` |
| `*` | E | 1↔1 | `rỗng` |
| `U` | - | - | `U` |
| `*` | U | 1↔1 | `rỗng` |
| `E` | - | - | `E` |

Thứ tự các khóa đã lấy là `R R P O T Y I I U Q E U`. Heap còn `E`.

## 2.4.7 - Vị trí của khóa lớn thứ k

Trong heap đủ 31 nút, nút tại vị trí $i$ có $d=\lfloor\lg i\rfloor$ tổ tiên. Tất cả những tổ tiên bắt buộc lớn hơn nó. Vì vậy để giữ hạng $k$, độ sâu phải nhỏ hơn $k$. Gốc luôn mang khóa lớn nhất.

| $k$ | Vị trí có thể | Vị trí không thể |
|---:|---|---|
| 2 | 2-3 | 1 và 4-31 |
| 3 | 2-7 | 1 và 8-31 |
| 4 | 2-15 | 1 và 16-31 |

Để dựng một ví dụ tại vị trí hợp lệ, đặt tổ tiên của nó trước, theo đường từ gốc. Nếu còn thiếu số khóa lớn hơn, chọn thêm từ nhánh bên kia, luôn đặt cha trước con, cho đến khi có đúng $k-1$ nút. Đặt khóa hạng $k$ vào vị trí đã chọn. Gán các khóa nhỏ hơn cho các nút còn lại theo thứ tự cha trước con. Nhánh bên kia đủ lớn cho mọi trường hợp trên.

## 2.4.10 - Chỉ số heap bắt đầu từ 0

Nút `pq[k]` có con trái tại $2k+1$, con phải tại $2k+2$ nếu chỉ số còn trong mảng. Nếu $k>0$, cha nằm tại $\lfloor(k-1)/2\rfloor$. Gốc $k=0$ không có cha.

## 2.4.20 - Cận build heap bằng sink

Xét một heap có $N$ vị trí. Độ cao của nút ở vị trí $i$ là số mức tối đa có thể sink. Có đúng $\lfloor N/2^j\rfloor$ nút có độ cao ít nhất $j$, vì hậu duệ trái nhất sau $j$ cạnh có chỉ số $2^ji$. Cộng độ cao qua tất cả nút được

$$
\sum_{j\ge1}\lfloor N/2^j\rfloor < N
$$

với $N\ge1$, do chuỗi chỉ có hữu hạn số hạng dương và tổng hình học vô hạn bằng $N$. Một lần sink dùng tối đa một đổi chỗ và hai so sánh khóa mỗi mức. Hai so sánh đó chọn con lớn hơn và so cha với con đã chọn. Vì build-heap gọi sink một lần cho mỗi nút trong, tổng ít hơn $N$ đổi chỗ và $2N$ so sánh.
