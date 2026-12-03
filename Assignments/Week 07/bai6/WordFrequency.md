# Bài 6 - Đếm từ

Chương trình mặc định dùng `RedBlackBST` với hai chế độ bổ sung. `--treemap` in cùng bảng tần suất bằng `TreeMap`. `--compare` đo hai cấu trúc, kiểm tra từng khóa và tần suất theo cùng thứ tự. Cả hai bản tách từ UTF-8, bỏ dấu câu, chuẩn hóa Unicode NFC và gộp chữ hoa/thường. Ví dụ `Áo áo, x! XE xe.` cho `x 1`, `xe 2` và `áo 2` trên ba dòng theo thứ tự Java String.

## Đo trên văn bản lớn

Dữ liệu tự sinh với seed 2627, 250.000 token và từ điển 4.096 từ chữ thường dạng `t` cộng ba chữ cái. Chọn chỉ số từ bằng phần nguyên của $4096u^2$ với $u$ phân bố đều trong $[0,1)$. Tệp văn bản sinh lại từ tham số trên. Đã chạy hết hai cấu trúc trên cùng luồng từ.

| Token | Từ phân biệt | Lượt đo | RedBlackBST TB (ms) | TreeMap TB (ms) |
|---:|---:|---:|---:|---:|
| 250.000 | 4.096 | 8 | 93,599 | 37,287 |

Đo trên OpenJDK 25.0.4.1 với ba lượt khởi động, tám lượt đo và đổi thứ tự chạy sau mỗi lượt. Đồng hồ chỉ đo xây bảng tra cứu, tách từ và kiểm tra đầu ra ở ngoài khoảng đo. Hai biến thể tạo đúng cùng 4.096 cặp từ-tần suất ở mọi lượt.

Với $N$ token và $U$ từ khác nhau, cả hai dùng $O(N\log(U+1))$ phép so sánh khóa trong trường hợp xấu nhất. Chế độ đếm trực tiếp dùng $O(U)$ mục bộ nhớ và xuất theo thứ tự cây. Chế độ đo lưu thêm $O(N)$ tham chiếu để cấp hai cấu trúc cùng dữ liệu. TreeMap nhanh hơn khoảng 2,5 lần trong lần đo này. Kết quả phản ánh cài đặt cụ thể, kể cả `merge` của TreeMap và hai lần tra cứu `get/put` của RedBlackBST.
