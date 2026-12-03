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
