# Ba câu lý thuyết về max-heap

## Câu 1 · Swim

Sau khi đổi 0 thành 77, các phép so sánh theo thứ tự là **(77, 10), (77, 75), (77, 80)**. Hai lần đầu đổi chỗ. Tới cha 80 thì dừng.

## Câu 2 · Delete-max

Đổi 80 với 50 ở vị trí cuối, bỏ 80 rồi chạy `sink` từ gốc. Các cặp theo thứ tự là **(75, 70), (50, 75), (10, 55), (50, 55), (20, 30), (50, 30)**. Mỗi bước chọn con lớn hơn. Khóa 50 xuống dưới 75 rồi 55 và dừng vì lớn hơn 30.

## Câu 3 · Kiểm tra hình dạng

Cây trong hình không phải max-heap. Tầng cuối có con của 35 ở bên phải, trong khi hai vị trí con của 65 nằm trước chúng vẫn trống. Cây nhị phân đầy đủ đến tầng áp chót phải lấp tầng cuối từ trái sang phải.
