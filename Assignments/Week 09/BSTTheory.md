# Câu 1 · Kiểm tra BST

Cây trong hình không phải BST. Khóa 28 nằm trong cây con trái của gốc 25, nên nó phải nhỏ hơn 25. Khóa 20 cũng vi phạm theo chiều ngược lại vì nằm trong cây con phải của 25. Kiểm tra riêng các cạnh cha–con không phát hiện được các vi phạm với tổ tiên này.

## 3.2.1 · Chèn E A S Y Q U E S T I O N

Theo `BST.put`, mỗi nút được thăm dùng một lần `compareTo`. Khi gặp lại `E` hoặc `S`, ta cập nhật giá trị của khóa đã có.

| Khóa chèn | Các nút được so sánh theo thứ tự | Số lần |
|---|---|---:|
| E | – | 0 |
| A | E | 1 |
| S | E | 1 |
| Y | E, S | 2 |
| Q | E, S | 2 |
| U | E, S, Y | 3 |
| E | E | 1 |
| S | E, S | 2 |
| T | E, S, Y, U | 4 |
| I | E, S, Q | 3 |
| O | E, S, Q, I | 4 |
| N | E, S, Q, I, O | 5 |

Tổng cộng **28 phép so sánh khóa**. Cây thu được như sau, với `L` là con trái và `R` là con phải.

```text
E
├─ L: A
└─ R: S
   ├─ L: Q
   │  └─ L: I
   │     └─ R: O
   │        └─ L: N
   └─ R: Y
      └─ L: U
         └─ L: T
```

## Goodrich & Tamassia - Bài 1, 2 và 4

Ký hiệu `K(L,R)` là nút khóa `K`, con trái `L` và con phải `R`. Dấu `-` là cây rỗng. Nút lá chỉ ghi khóa.

**Bài 1.** Sau khi chèn A, B, C, D, E, BST là một dây con phải, từ gốc đi xuống theo thứ tự `A → B → C → D → E`. Mỗi khóa mới lớn hơn tất cả khóa đã có.

**Bài 2.**

| Khóa vừa chèn | Cây |
|---:|---|
| 30 | `30` |
| 40 | `30(-,40)` |
| 24 | `30(24,40)` |
| 58 | `30(24,40(-,58))` |
| 48 | `30(24,40(-,58(48,-)))` |
| 26 | `30(24(-,26),40(-,58(48,-)))` |
| 11 | `30(24(11,26),40(-,58(48,-)))` |
| 13 | `30(24(11(-,13),26),40(-,58(48,-)))` |

**Bài 4.** Trên tập khóa A, B, C, chèn A B C tạo cây `A(-,B(-,C))`. Chèn B A C tạo `B(A,C)`. Hai cây khác cả gốc lẫn chiều cao, nên ví dụ bác bỏ khẳng định của Jack.

## 3.2.2 - Chèn AXCSERH và các thứ tự xấu nhất

Cây thu được là `A(-,X(C(-,S(E(-,R(H,-)),-)),-))`. Đường duy nhất từ gốc lần lượt là A, X, C, S, E, R, H. Cạnh luân phiên phải, trái, phải, trái, phải, trái.

Một cây $N$ nút có chiều cao cực đại $N-1$ khi tất cả nút trong chỉ có một con. Trong mỗi tập khóa còn lại, nếu khóa vào trước là phần tử nhỏ nhất hoặc lớn nhất, toàn bộ khóa còn lại đi vào cùng một nhánh. Nếu khóa vào trước nằm giữa hai khóa còn lại, hai nhánh đều sẽ có nút. Điều kiện này áp dụng lặp đến lá.

Sáu thứ tự đạt chiều cao 6 là

- `A C E H R S X`
- `X S R H E C A`
- `A X C S E R H`
- `X A S C R E H`
- `A C X S E R H`
- `X S A C R H E`

## 3.2.3 - Năm thứ tự tốt nhất

Bảy khóa cần ít nhất ba tầng, vì hai tầng chỉ chứa tối đa ba nút. Chọn H làm gốc, C làm gốc nhánh trái với hai lá A, E và S làm gốc nhánh phải với hai lá R, X. Mỗi thứ tự sau đưa mọi cha vào trước các con, tạo cây chiều cao 2.

- `H C S A E R X`
- `H S C X R E A`
- `H C A E S R X`
- `H S X R C A E`
- `H C S R X E A`

## 3.2.4 - Các đường tìm khóa 5

Tại mỗi nút, khóa 5 quyết định nhánh kế tiếp. Mọi khóa còn lại trên đường phải thuộc khoảng mở tích lũy từ các tổ tiên.

| Chuỗi | Kết luận |
|---|---|
| a | Hợp lệ. Luôn đi trái và các khóa giảm dần về 5. |
| b | Đề in `53`, nằm ngoài miền 1–10. Nếu số cuối là `5` thì `4,10,8,7,5` hợp lệ. |
| c | Hợp lệ. Các cận dưới tăng dần, các cận trên giảm dần và 5 nằm trong mọi khoảng cho tới khi tìm thấy. |
| d | Không hợp lệ. Sau `2,7,3`, nhánh kế tiếp phải có khóa trong $(3,7)$, nên không thể là 8. |
| e | Hợp lệ. Các bước đều tuân theo các khoảng $(1,10)$, $(2,10)$ rồi $(4,8)$ trước khi đến 5. |

Với đề đúng như in, chọn **b và d**. Nếu b kết thúc bằng 5 thì chỉ chọn **d**.

## 3.2.6 và 3.2.7 - Height và số so sánh trung bình

Phần tra cứu, chèn và xóa dựa trên mã mẫu của Sedgewick và Wayne theo đề Bài 1. Các mục dưới đây bổ sung chiều cao và tổng độ sâu. [BST.java của Princeton](https://algs4.cs.princeton.edu/32bst/BST.java.html)

[BST.java](bai1/BST.java) có hai cách tính mỗi đại lượng. Với cây rỗng, height là $-1$ và quy ước số so sánh trung bình là 0. `height()` và `avgCompares()` duyệt mọi nút, dùng $O(n)$ thời gian và $O(h+1)$ stack lời gọi.

Bản lưu ở nút dùng quan hệ $H=1+\max(H_L,H_R)$ và $P=P_L+P_R+n_L+n_R$. Khi hai cây con gắn vào gốc, độ sâu của mỗi hậu duệ tăng một. Từ đó `heightCached()` đọc $H$ và `avgComparesCached()` trả $1+P/n$ trong $O(1)$. Mỗi lần chèn hoặc xóa chỉ sửa thông tin trên đường bị thay đổi, với $O(1)$ công việc bổ sung tại mỗi nút. Hai trường lưu thêm dùng $O(n)$ bộ nhớ. [TestBST.java](bai1/TestBST.java) kiểm tra hai cách tính cùng kết quả sau các cập nhật và bao phủ các phương thức ở 3.2.10.

Ví dụ với `4(2(1,-),6)`, cây con gốc 2 có hai nút và tổng độ sâu 1. Cây con gốc 6 có một nút và tổng độ sâu 0. Vậy tại gốc 4, `P = 1 + 0 + 2 + 1 = 4` và mỗi lần tìm thành công dùng trung bình `1 + 4/4 = 2` phép so sánh.

## 3.2.15 - Trace trên cây gốc E trong hình

Thứ tự inorder của cây là `A D E J M Q S T`. Dùng cài đặt BST của giáo trình và chỉ số rank bắt đầu tại 0.

| Lệnh | Nút đã xét | Kết quả |
|---|---|---|
| `floor("Q")` | E → Q | Q |
| `select(5)` | E → Q | Q |
| `ceiling("Q")` | E → Q | Q |
| `rank("J")` | E → Q → J | 3 |
| `size("D","T")` | `get(T)` E → Q → T, `rank(T)` E → Q → T, `rank(D)` E → D | $7-1+1=7$ |
| `keys("D","T")` | E → D → Q → J → M → T → S | D E J M Q S T |

Trong `select`, cây con trái của E có hai nút. Sang Q với rank cục bộ 2. Cây trái của Q gồm J, M nên trả Q. Trong `keys`, bỏ nhánh chứa A tại D, rồi phát khóa theo inorder.

## 3.2.17, 3.2.18 và 3.2.19 - Vết xóa Hibbard

Dùng đúng cây cuối của 3.2.1. Khi nút có hai con, thay bằng khóa nhỏ nhất của cây con phải rồi xóa khóa đó ở chỗ cũ. Hai lần chèn lặp E và S trong chuỗi ban đầu chỉ cập nhật giá trị, nên lần xóa thứ hai của mỗi khóa đó giữ nguyên cây.

### 3.2.17 - Thứ tự đưa vào trong đề

| Xóa | Cây sau xóa |
|---|---|
| E | `I(A,S(Q(O(N,-),-),Y(U(T,-),-)))` |
| A | `I(-,S(Q(O(N,-),-),Y(U(T,-),-)))` |
| S | `I(-,T(Q(O(N,-),-),Y(U,-)))` |
| Y | `I(-,T(Q(O(N,-),-),U))` |
| Q | `I(-,T(O(N,-),U))` |
| U | `I(-,T(O(N,-),-))` |
| E | `I(-,T(O(N,-),-))` |
| S | `I(-,T(O(N,-),-))` |
| T | `I(-,O(N,-))` |
| I | `O(N,-)` |
| O | `N` |
| N | `-` |

### 3.2.18 - Thứ tự bảng chữ cái

Mỗi khóa được xóa một lần theo thứ tự tăng.

| Xóa | Cây sau xóa |
|---|---|
| A | `E(-,S(Q(I(-,O(N,-)),-),Y(U(T,-),-)))` |
| E | `S(Q(I(-,O(N,-)),-),Y(U(T,-),-))` |
| I | `S(Q(O(N,-),-),Y(U(T,-),-))` |
| N | `S(Q(O,-),Y(U(T,-),-))` |
| O | `S(Q,Y(U(T,-),-))` |
| Q | `S(-,Y(U(T,-),-))` |
| S | `Y(U(T,-),-)` |
| T | `Y(U,-)` |
| U | `Y` |
| Y | `-` |

### 3.2.19 - Xóa gốc cho tới khi rỗng

| Gốc bị xóa | Cây sau xóa |
|---|---|
| E | `I(A,S(Q(O(N,-),-),Y(U(T,-),-)))` |
| I | `N(A,S(Q(O,-),Y(U(T,-),-)))` |
| N | `O(A,S(Q,Y(U(T,-),-)))` |
| O | `Q(A,S(-,Y(U(T,-),-)))` |
| Q | `S(A,Y(U(T,-),-))` |
| S | `T(A,Y(U,-))` |
| T | `U(A,Y)` |
| U | `Y(A,-)` |
| Y | `A` |
| A | `-` |
