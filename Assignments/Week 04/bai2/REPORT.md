# Bài 2 — Khảo sát Selection Sort

Số liệu ngày 11/10/2026 đến từ `SelectionBenchmark.java` ở commit `b7d8f42` trong
`Assignments/week4/bai2`. Lần đó dùng cùng máy, JDK, dữ liệu, seed và số lượt như
Bài 1. Mỗi trường hợp có 20 lượt khởi động. Đồng hồ chỉ bao quanh `SelectionSort.sort`.
Insertion và Selection chạy ở hai JVM riêng nên tải hệ thống có thể khác nhau.
[Số đo từng lượt](runs.csv) · [Bảng trung bình](../ketqua.csv)

[SelectionBenchmark.java](SelectionBenchmark.java) hiện đo cặp Insertion và Selection
trong cùng JVM. Chương trình đảo thứ tự hai thuật toán qua các lượt, đo năm khối
20 lượt cho mỗi điều kiện và in kết quả mới ra stdout.

## So sánh trực tiếp

Đơn vị: mili giây. I = Insertion Sort, S = Selection Sort.

| Dữ liệu | n | I (ms) | S (ms) |
|---|---:|---:|---:|
| File Princeton | 1000 | 0.053210 | 0.478300 |
| File Princeton | 2000 | 0.175570 | 1.862620 |
| File Princeton | 4000 | 0.619330 | 4.848230 |
| File Princeton | 8000 | 2.332030 | 32.756790 |
| Ngẫu nhiên | 1000 | 0.039170 | 0.467440 |
| Ngẫu nhiên | 2000 | 0.141180 | 2.347900 |
| Ngẫu nhiên | 4000 | 0.553730 | 8.029960 |
| Ngẫu nhiên | 8000 | 3.246290 | 32.778930 |
| Tăng dần | 1000 | 0.000970 | 0.581578 |
| Tăng dần | 2000 | 0.001896 | 2.187038 |
| Tăng dần | 4000 | 0.002176 | 9.871142 |
| Tăng dần | 8000 | 0.005591 | 23.200906 |
| Giảm dần | 1000 | 0.081550 | 0.244870 |
| Giảm dần | 2000 | 0.355630 | 1.022540 |
| Giảm dần | 4000 | 1.116030 | 3.986010 |
| Giảm dần | 8000 | 4.761300 | 16.045440 |
| Bằng nhau | 1000 | 0.000590 | 0.249639 |
| Bằng nhau | 2000 | 0.001115 | 1.027925 |
| Bằng nhau | 4000 | 0.002548 | 4.002358 |
| Bằng nhau | 8000 | 0.003693 | 23.779033 |

## Nhận xét

- Selection Sort luôn duyệt phần chưa sắp xếp để tìm nhỏ nhất: n(n−1)/2 phép so sánh,
  Θ(n²) ở cả năm loại dữ liệu, chỉ O(n) lần đổi chỗ. Tăng dần hoặc bằng nhau cũng
  không giúp thuật toán bỏ qua việc tìm nhỏ nhất.
- Ngẫu nhiên: từ 1.000 lên 8.000, Selection tăng khoảng 70 lần; Insertion tăng khoảng
  83 lần trong phép đo này. Xu hướng tăng nhanh phù hợp với độ phức tạp bậc hai;
  tỷ lệ cụ thể bị ảnh hưởng bởi JIT, cache và tải máy.
- File: cả hai tăng nhanh khi n tăng. Insertion nhanh hơn Selection ở cả bốn kích thước;
  tại 8.000, lần lượt khoảng 2,33 ms và 32,76 ms.
- Tăng dần và bằng nhau: Insertion chỉ kiểm tra mỗi phần tử, Θ(n), nên nhanh hơn rất nhiều.
  Selection vẫn phải so sánh toàn bộ các cặp thuộc phần chưa sắp xếp.
- Giảm dần: Insertion phải dịch n(n−1)/2 phần tử; Selection vẫn so sánh n(n−1)/2 lần.
  Dù Selection đổi chỗ ít hơn, ở 8.000 phần tử nó vẫn chậm hơn (16,05 ms so với 4,76 ms).
  Ít lần ghi không bảo đảm nhanh hơn, vì cách truy cập và chi phí từng phép toán khác nhau.
- Cùng độ phức tạp không có nghĩa cùng thời gian; Selection còn có khác biệt giữa các
  loại dữ liệu do nhánh so sánh và cập nhật chỉ số nhỏ nhất. Không suy ra Selection luôn
  nhanh hơn trên dữ liệu giảm dần hoặc luôn chậm hơn trên mọi máy chỉ từ khảo sát này.

## Kiểm thử

`SelectionSortTest.java` ở commit `b7d8f42` đối chiếu 208 ca cho cả `SelectionSort`
và `Selection` phiên bản `Comparable[]`.
Bao gồm mảng rỗng, một phần tử, số âm, trùng lặp, biên `int` và 200 mảng ngẫu nhiên.
Mỗi lượt benchmark kiểm tra mảng tăng dần. Đã đối chiếu đủ 920 lượt/20 dòng trung bình
ở mỗi bài; trung bình CSV khớp tổng các lượt đo chia số lượt.

Mã hiện tại còn đối chiếu hai thuật toán với `Arrays.sort` cho từng lượt đo
và tám mảng kiểm thử trước khi đo.

## 2.1.7 - Mảng sắp xếp giảm dần

Xét $N$ khóa phân biệt theo thứ tự giảm dần. Selection và Insertion chuẩn đều gọi phép so sánh khóa đúng $\binom{N}{2}$ lần. Selection chủ động quét toàn đoạn chưa sắp. Với Insertion chuẩn, ở lần chèn $i$, khóa mới nhỏ hơn cả $i$ khóa phía trước, nên vòng trong dừng tại biên sau đúng $i$ phép so sánh khóa.

| Cài đặt | So sánh khóa | Đổi chỗ hoặc dịch |
|---|---:|---|
| Selection trong giáo trình | $\binom{N}{2}$ | $N$ lần gọi `exch`, gồm $\lfloor N/2\rfloor$ lần đổi hai vị trí khác nhau. |
| Insertion trong giáo trình | $\binom{N}{2}$ | $\binom{N}{2}$ lần đổi hai ô kề nhau. |
| Insertion dùng trong benchmark | $\binom{N}{2}$ | $\binom{N}{2}$ lần dịch khóa sang phải và $N-1$ lần ghi khóa đang chèn vào chỗ trống. |

Selection chuẩn chỉ cần đổi thực sự các cặp đối xứng từ hai đầu. Phép đổi để đặt khóa nhỏ nhất cũng đưa khóa lớn nhất còn lại vào vị trí cuối của đoạn tương ứng. Khi phần giữa đã đúng thứ tự, các lượt quét còn lại chỉ đổi một ô với chính nó.

Theo mô hình đếm thao tác của giáo trình, chọn **Selection Sort** vì hai phương pháp có cùng số so sánh và Selection dùng ít lần đổi chỗ hơn. Cả hai vẫn có thời gian $\Theta(N^2)$. Kết quả đo của [benchmark Insertion](../bai1/REPORT.md) và kết quả Selection ở trên phụ thuộc cài đặt, nhất là khác biệt giữa đổi chỗ và dịch một chiều.
