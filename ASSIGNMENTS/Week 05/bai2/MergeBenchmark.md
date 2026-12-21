# Bài 2 · Khảo sát Merge Sort

Thí nghiệm so sánh `Merge.sort` của algs4 với Insertion Sort ở Week 4 trên cùng dữ liệu. Năm loại dữ liệu, bốn kích thước và seed đều lấy theo khảo sát Week 4. Thứ tự chạy hai thuật toán được đảo sau mỗi lượt. Thời gian chỉ tính lời gọi sắp xếp. Merge Sort xử lý `Integer[]` và Insertion Sort xử lý `int[]`, nên kiểu mảng cũng ảnh hưởng đến số đo.

Thời gian trung bình tính bằng **ms** trên OpenJDK 25. Mỗi trường hợp có 10 lượt đo, riêng mảng tăng dần và mảng toàn khóa bằng nhau có 100 lượt.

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

Trên mảng giảm dần, Merge Sort nhanh hơn ở cả bốn cỡ. Với dữ liệu tệp và ngẫu nhiên, ở N = 8.000, Merge Sort mất khoảng một nửa thời gian của Insertion Sort. Ở mảng tăng dần và mảng toàn khóa bằng nhau, Insertion Sort nhanh hơn vì không phải dịch phần tử. Riêng số đo Merge Sort trên tệp 1.000 phần tử cao hơn tệp 2.000 phần tử, nên tỷ lệ ở hai cỡ nhỏ còn dao động.
