# Phân tích thuật toán

## Câu 1 · Đếm số lần gọi op()

| Đoạn | Cách đếm | Xấp xỉ | Bậc tăng |
|---|---|---|---|
| 1 | Một lượt trên mỗi hai giá trị từ 10 đến dưới n + 5 | n/2 | Θ(n) |
| 2 | i chạy qua lũy thừa của 2 đến n², có ⌊lg(n²)⌋ + 1 lượt | 2 lg n | Θ(lg n) |
| 3 | 100 lượt trong mỗi lượt ngoài | 100n | Θ(n) |
| 4 | ⌈√n⌉ lượt ngoài, mỗi lượt có ⌈log₃ n⌉ lượt trong | √n log₃ n | Θ(√n log n) |
| 5 | n lượt ngoài, mỗi lượt có ⌈lg n⌉ lượt trong | n lg n | Θ(n lg n) |
| 6 | Với mỗi cặp i, j có n + (n − 1) + … + 1 lượt | 50n³ | Θ(n³) |

Đính chính đoạn 6 ở trang 1 của [bản viết tay](DSA_Week2.pdf). Với mỗi cặp `(i, j)`, khi `k = 0` thì vòng `l` chạy `n` lần, khi `k = 1` thì chạy `n − 1` lần, và khi `k = n − 1` thì chạy đúng một lần. Có `100n` cặp, nên tổng là `100n × n(n + 1)/2 = 50n²(n + 1) ∼ 50n³`.

## 1.4.5 · Ký hiệu xấp xỉ

| Ý | Biểu thức | Kết quả khi N → ∞ |
|---|---|---|
| a | N + 1 | ∼ N |
| b | 1 + 1/N | ∼ 1 |
| c | (1 + 1/N)(1 + 2/N) | ∼ 1 |
| d | 2N³ − 15N² + N | ∼ 2N³ |
| e | lg(2N)/lg N | ∼ 1 |
| f | lg(N² + 1)/lg N | ∼ 2 |
| g | N¹⁰⁰/2ᴺ | Tiến về 0, tức o(1). Ký hiệu ∼ 0 không xác định vì mẫu bằng 0. |

Ý f dùng `lg(N² + 1) = 2 lg N + lg(1 + 1/N²)`. Ở ý g, logarit của biểu thức là `100 ln N − N ln 2`, tiến về âm vô cực.

## 1.4.7 · Chi phí của ThreeSum

Đặt `C₂ = N(N−1)/2`, `C₃ = N(N−1)(N−2)/6` và gọi Z là số bộ ba có tổng bằng 0. Ba vòng lặp duyệt các chỉ số `i < j < k`.

| Phần | Phép cộng | Phép so sánh |
|---|---:|---:|
| Vòng i | N | N + 1 |
| Vòng j, gồm khởi tạo bằng i + 1 | N + C₂ | N + C₂ |
| Vòng k, gồm khởi tạo bằng j + 1 | C₂ + C₃ | C₂ + C₃ |
| Tính tổng và so với 0 | 2C₃ | C₃ |
| Tăng biến đếm khi tổng bằng 0 | Z | 0 |
| **Tổng** | **2N + 2C₂ + 3C₃ + Z** | **2N + 2C₂ + 2C₃ + 1** |

Mỗi vòng lặp có một phép kiểm tra kết thúc tương ứng với mỗi lần khởi tạo. Số phép cộng và số phép so sánh đều là Θ(N³), kể cả khi Z = 0.

## 1.4.13 · Bộ nhớ theo mô hình 64 bit

Theo mô hình 64 bit, header đối tượng chiếm 16 byte, header mảng 24 byte, tham chiếu 8 byte, `int` 4 byte và `double` 8 byte. Kích thước mỗi đối tượng được làm tròn lên bội số của 8. Các trường trong bảng là của bản algs4 dùng trong bài.

| Kiểu | Đối tượng chính | Nếu tính cả dữ liệu tham chiếu được sở hữu |
|---|---:|---|
| Accumulator | 40 B, hai double và một int | 40 B |
| Transaction | 40 B, hai tham chiếu và một double | 72 B nếu cộng Date 32 B. Cộng thêm bộ nhớ String theo độ dài nếu chuỗi thuộc đối tượng. |
| FixedCapacityStackOfStrings | 32 B, một tham chiếu và một int | 56 + 8C B kể cả mảng C ô. Nếu stack sở hữu các chuỗi thì cộng kích thước của từng chuỗi khác nhau trong N phần tử. |
| Point2D | 32 B, hai double | 32 B |
| Interval1D | 32 B, hai double | 32 B |
| Interval2D | 32 B, hai tham chiếu | 96 B nếu sở hữu hai Interval1D riêng. |
| Double | 24 B, một double | 24 B |

Theo mô hình String trong giáo trình, một chuỗi dài L gồm đối tượng 40 byte và mảng char cỡ `24 + 2L` byte trước khi làm tròn. Dữ liệu do đối tượng khác sở hữu chỉ tính phần tham chiếu đã có trong cột thứ hai. Trường static thuộc lớp, không tính cho mỗi đối tượng.

## 1.4.3 · Đồ thị của DoublingTest

Từ thư mục Week 02, dùng JDK 11 trở lên để in CSV cho `N = 250, 500, 1000`, mỗi cỡ đo ba lần.

```powershell
java --class-path '../../lib/algs4.jar' DoublingTestPlot.java --data 1000 3
```

Bỏ `--data` để mở cửa sổ vẽ. Hai đồ thị lấy cùng số đo và tự chọn khoảng trục theo các điểm. Nếu tăng gấp đôi `N` làm thời gian tăng gấp tám, độ dốc giữa hai điểm log–log là `log₁₀(8)/log₁₀(2) = 3`. [DoublingTestPlot.java](DoublingTestPlot.java)
