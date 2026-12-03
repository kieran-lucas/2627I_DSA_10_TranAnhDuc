# Đồ thị có hướng

## 4.2.2 · Danh sách kề của tinyDGex2

Vì `Digraph` của algs4 chèn vào đầu danh sách kề, các láng giềng ra của mỗi đỉnh xuất hiện theo thứ tự ngược với thứ tự cạnh trong hình.

| Đỉnh | Láng giềng ra |
|---:|---|
| 0 | 6 |
| 1 | 11 |
| 2 | 0, 3 |
| 3 | 10, 6 |
| 4 | 1 |
| 5 | 10, 2 |
| 6 | 2 |
| 7 | 8, 11 |
| 8 | 1, 4 |
| 9 | – |
| 10 | 3 |
| 11 | 8 |

## 4.2.15 · Thành phần liên thông mạnh trong DAG

**Mỗi đỉnh là một thành phần liên thông mạnh.** Nếu hai đỉnh phân biệt u và v cùng thành phần, tồn tại đường từ u đến v và từ v về u. Ghép hai đường cho một đường đi khép kín có chứa chu trình có hướng, trái với giả thiết DAG.

## Bài làm thêm - Ba bài về chu trình

- **Phát hiện chu trình có hướng.** [Solution.java](directed-cycle/Solution.java) triển khai DFS với ba trạng thái. Một cạnh tới đỉnh đang nằm trên stack tạo chu trình. Đỉnh đã hoàn tất có thể là đích của nhiều cạnh mà không tạo chu trình. Mỗi cạnh được đọc một lần. API nhận cặp cạnh theo DOCX, và có overload nhận danh sách kề như bản đề trực tuyến hiện tại. Thời gian $O(V+E)$, bộ nhớ $O(V+E)$ khi tính cả danh sách kề dựng từ cặp cạnh.
- **Kiểm tra cây nhị phân.** [Solution.java](validate-binary-tree/Solution.java) kiểm tra mỗi đỉnh có nhiều nhất một cha, có đúng một gốc và duyệt được toàn bộ $n$ đỉnh từ gốc. Một chu trình đi tới được từ gốc sẽ đòi một đỉnh có cha thứ hai. Chu trình ở thành phần rời bị chặn bởi phép đếm đỉnh đã thăm. Thời gian và bộ nhớ $O(n)$.
- **Tìm nút an toàn.** [Solution.java](eventual-safe-states/Solution.java) đảo các cạnh, bắt đầu từ các đỉnh có bậc ra 0. Khi xác nhận đỉnh hiện tại an toàn, giảm số cạnh chưa chứng minh an toàn của mỗi tiền nhiệm. Một đỉnh trở thành an toàn khi mọi đường đi một bước đều tới đỉnh đã xác nhận. Những đỉnh chưa xử lý còn ít nhất một cạnh sang nhóm chưa xử lý, nên có thể tiếp tục đi tới một chu trình. Duyệt các ID tăng dần để xuất kết quả trong $O(V+E)$ thời gian và bộ nhớ.

## 4.2.10 - DFS có thể tạo mọi thứ tự tô pô

Cho trước một thứ tự tô pô $v_1,\ldots,v_V$. Chạy vòng ngoài DFS theo thứ tự ngược $v_V,\ldots,v_1$. Mọi cạnh đi ra từ $v_i$ đều tới $v_j$ với $j>i$, vốn đã hoàn tất trước khi vòng ngoài đến $v_i$. Mỗi lượt chỉ cần xử lý đỉnh mới $v_i$. Vì vậy postorder chính là thứ tự ngược đã chọn. Đảo postorder thu lại thứ tự tô pô ban đầu. Điều này đúng với mọi thứ tự tô pô, bất kể thứ tự quét danh sách kề.

## 4.2.13 - Transitive closure trên 10 đỉnh

Danh sách của đề ghi mũi tên trong mục Đồ thị có hướng nhưng câu mô tả ghi vô hướng. Dưới đây là cả hai cách đọc. Mỗi hàng là các đích tới được từ đỉnh $v$ tương ứng, kể cả $v$ qua đường dài 0. Đặt 1 tại các cột được liệt kê và 0 ở các cột còn lại để thu được ma trận transitive closure.

| $v$ | Đọc theo mũi tên | Đọc vô hướng |
|---:|---|---|
| 0 | `0 2 4 5 6 9` | `0 1 2 4 5 6 9` |
| 1 | `1 4 9` | `0 1 2 4 5 6 9` |
| 2 | `2 4 6 9` | `0 1 2 4 5 6 9` |
| 3 | `3 7 8` | `3 7 8` |
| 4 | `4 9` | `0 1 2 4 5 6 9` |
| 5 | `2 4 5 6 9` | `0 1 2 4 5 6 9` |
| 6 | `4 6 9` | `0 1 2 4 5 6 9` |
| 7 | `7 8` | `3 7 8` |
| 8 | `8` | `3 7 8` |
| 9 | `9` | `0 1 2 4 5 6 9` |

Ở cách đọc có hướng, tính theo thứ tự tô pô ngược từ $\operatorname{Reach}(v)=\{v\}\cup\bigcup_{v\to w}\operatorname{Reach}(w)$. Ví dụ, Reach(2) là hợp của $\{2\}$ với Reach(9) và Reach(6). Nếu dùng định nghĩa chỉ tính đường độ dài dương, bỏ đường chéo ở cột có hướng vì đồ thị là DAG. Ở cách đọc vô hướng, mọi đỉnh có cạnh kề và các thành phần là $\{0,1,2,4,5,6,9\}$ và $\{3,7,8\}$, nên mỗi hàng chứa đúng các đỉnh cùng thành phần.
