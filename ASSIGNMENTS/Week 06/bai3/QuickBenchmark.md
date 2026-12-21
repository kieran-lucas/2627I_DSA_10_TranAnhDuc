# Bài 3 - Khảo sát QuickSort

Đo trên Windows với OpenJDK 25.0.4.1. Cả hai bản Quicksort dùng pivot đầu và partition hai mũi của giáo trình. Phiên bản có shuffle chạy Fisher-Yates với seed xác định lấy từ chỉ số lượt đo. Bản không shuffle giữ thứ tự đầu vào. Hai bản đệ quy vào đoạn nhỏ hơn và dùng vòng lặp cho đoạn còn lại, nên stack tối đa $O(\log N)$ ngay cả khi thời gian xấu nhất là $O(N^2)$.

Bài 6 yêu cầu Lomuto với pivot cuối và in mảng sau mỗi partition theo thứ tự đệ quy trái rồi phải. Ví dụ, với `[3, 1, 2]`, lần partition đầu chọn `2` và in `[1, 2, 3]`. [QuicksortInPlace.java](../bai6/QuicksortInPlace.java)

Cả bốn thuật toán nhận bản sao của cùng dãy ở mỗi lượt, cùng năm loại và bốn kích thước với khảo sát Week 04. Insertion dùng cài đặt Week 04. Merge dùng `Merge.sort` như Week 05. Boxing cho Merge, sao chép mảng, sinh dữ liệu và so kết quả nằm ngoài thời gian đo. Shuffle nằm trong thời gian của bản Quicksort có shuffle. Đảo vị trí chạy bằng cách xoay thứ tự bốn thuật toán qua các lượt. Có 120 lượt khởi động chung và 12 lượt khởi động cho mỗi điều kiện. File, random và giảm dần có 10 lượt đo mỗi cỡ, còn tăng dần và toàn khóa bằng nhau có 100 lượt. Đã đối chiếu 3.680 kết quả đo với `Arrays.sort`.

[Kết quả đo trung bình của đủ 20 điều kiện](QuickBenchmark.csv) dùng đơn vị nano giây. Dưới đây là nhóm $N=8.000$, đổi sang mili giây.

| Dữ liệu | Quick shuffle | Quick giữ thứ tự | Insertion | Merge |
|---|---:|---:|---:|---:|
| File | 0,841 | 0,745 | 4,847 | 1,753 |
| Ngẫu nhiên | 0,921 | 0,781 | 5,603 | 2,011 |
| Tăng dần | 0,962 | 18,825 | 0,011 | 1,021 |
| Giảm dần | 1,355 | 57,467 | 18,052 | 1,734 |
| Bằng nhau | 0,386 | 0,229 | 0,014 | 1,658 |

- File và ngẫu nhiên đều cho hai bản Quick nhanh hơn Merge và Insertion ở cỡ 8.000. Shuffle có chi phí tăng thêm khi đầu vào vốn đã đủ xáo trộn.
- Trên dãy tăng hoặc giảm, pivot đầu thường ở một đầu của thứ tự. Bản giữ nguyên thứ tự tăng nhanh khi tăng $N$. Với dãy giảm, thời gian đo của bản giữ thứ tự tăng từ khoảng 1,010 ms ở $N=1.000$ tới 57,467 ms ở $N=8.000$. Shuffle giảm nguy cơ chia lệch.
- Với mảng tăng hoặc toàn khóa bằng nhau, Insertion gần tuyến tính vì không dịch khóa. Với mọi khóa bằng nhau, Quicksort hai mũi vẫn chia tương đối đều và các lần shuffle không thay đổi thứ tự khóa quan sát được.
- Merge có giới hạn $O(N\log N)$ và cần mảng phụ $O(N)$. Nó dùng `Integer[]`; ba phép đo còn lại dùng `int[]`. Kiểu dữ liệu, JIT và nhiễu hệ thống ảnh hưởng số đo tuyệt đối.

Từ thư mục Week 04, chạy `QuickBenchmark` với classpath gồm `algs4.jar` và thư mục đã biên dịch `BenchmarkData`, `InsertionSort` và `QuickBenchmark`. Chương trình đọc `algs4-data` và in CSV ra stdout.
