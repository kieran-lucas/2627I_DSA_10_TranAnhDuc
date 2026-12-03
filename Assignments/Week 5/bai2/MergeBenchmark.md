# Bài 2 · Khảo sát Merge Sort

Dùng `Merge.sort` của algs4 và Insertion Sort ở Week 4. Cả hai xử lý cùng input ở từng lượt. Năm loại dữ liệu, bốn kích thước và seed trùng với khảo sát Week 4. Chạy luân phiên thứ tự hai thuật toán. Đọc tệp, sao chép mảng, boxing và kiểm tra kết quả nằm ngoài đoạn đo. Merge Sort vẫn thao tác trên `Integer[]`, còn Insertion Sort trên `int[]`, nên số đo bao gồm khác biệt chi phí của hai kiểu biểu diễn.

Chạy trên OpenJDK 25. Mỗi tổ hợp ghi trung bình của 10 lượt, riêng mảng tăng dần và bằng nhau là 100 lượt. Mỗi giá trị dưới đây tính bằng **ms**.

| Dữ liệu | N | Lượt đo | Insertion | Merge |
|---|---:|---:|---:|---:|
| Tệp Princeton | 1000 | 10 | 0.058760 | 0.473300 |
| Tệp Princeton | 2000 | 10 | 0.215290 | 0.327780 |
| Tệp Princeton | 4000 | 10 | 0.928830 | 0.861570 |
| Tệp Princeton | 8000 | 10 | 3.069420 | 1.588760 |
| Ngẫu nhiên | 1000 | 10 | 0.052220 | 0.135890 |
| Ngẫu nhiên | 2000 | 10 | 0.210800 | 0.346370 |
| Ngẫu nhiên | 4000 | 10 | 1.006620 | 0.989700 |
| Ngẫu nhiên | 8000 | 10 | 3.685960 | 1.955460 |
| Tăng dần | 1000 | 100 | 0.001156 | 0.090834 |
| Tăng dần | 2000 | 100 | 0.002281 | 0.196023 |
| Tăng dần | 4000 | 100 | 0.003913 | 0.390543 |
| Tăng dần | 8000 | 100 | 0.007905 | 0.852273 |
| Giảm dần | 1000 | 10 | 0.101340 | 0.075500 |
| Giảm dần | 2000 | 10 | 0.459560 | 0.181640 |
| Giảm dần | 4000 | 10 | 1.793340 | 0.429230 |
| Giảm dần | 8000 | 10 | 6.688770 | 0.837120 |
| Bằng nhau | 1000 | 100 | 0.001127 | 0.094476 |
| Bằng nhau | 2000 | 100 | 0.002032 | 0.188331 |
| Bằng nhau | 4000 | 100 | 0.004211 | 0.443570 |
| Bằng nhau | 8000 | 100 | 0.008438 | 0.926316 |

Merge Sort nhanh hơn trên mảng giảm dần ở cả bốn kích thước. Với dữ liệu tệp và ngẫu nhiên, lợi thế xuất hiện ở cỡ lớn trong lần chạy này. Ở cỡ 8.000, Merge mất khoảng một nửa thời gian của Insertion cho hai nhóm đó. Insertion vẫn nhanh hơn rõ rệt với mảng tăng dần và mảng toàn khóa bằng nhau, vì vòng dịch dừng ngay ở mỗi phần tử. Số đo tệp cỡ 1.000 của Merge cao hơn cỡ 2.000 trong lần chạy này, nên chưa thể xem các tỷ lệ ở cỡ nhỏ là ổn định.

Từ thư mục gốc repository, biên dịch vào một thư mục tạm và chạy với thư mục làm việc là `Assignments/Week 4`, nơi chứa `algs4-data`.

```powershell
$dsaBench = Join-Path ([System.IO.Path]::GetTempPath()) ([System.Guid]::NewGuid().ToString())
New-Item -ItemType Directory -Path $dsaBench | Out-Null
javac -cp lib/algs4.jar -d $dsaBench 'Assignments/Week 4/BenchmarkData.java' 'Assignments/Week 4/bai1/InsertionSort.java' 'Assignments/Week 5/bai2/MergeBenchmark.java'
Push-Location 'Assignments/Week 4'
try {
    java -cp "$dsaBench;../../lib/algs4.jar" MergeBenchmark
} finally {
    Pop-Location
}
```
