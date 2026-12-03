# Week 05 - Thực nghiệm chọn cutoff cho Mergesort

Trong lần đo lưu ở `measurements.csv`, cutoff **96** có tỷ số thời gian tổng hợp thấp nhất trong 12 ngưỡng, **0,4738** so với Mergesort chuẩn ở cutoff 1. Nếu đầu vào thường giảm dần, kết quả riêng của nhóm đó trong lần đo này ủng hộ cutoff **10**.

## Cài đặt

[MergeCutoff.java](MergeCutoff.java) dùng Mergesort top-down với một mảng đệm chung. Mỗi đoạn có độ dài không quá cutoff được sắp bằng Insertion Sort trên chính đoạn đó. Các đoạn dài hơn được tách đôi, sắp từng nửa rồi trộn. Mỗi lần trộn chọn khóa nhỏ hơn trong hai đầu run, ưu tiên run trái khi bằng nhau. Insertion Sort chỉ dịch khóa lớn hơn khóa đang chèn, nên cả hai bước đều giữ thứ tự tương đối của các khóa bằng nhau.

Cutoff 1 cho cây đệ quy của Mergesort chuẩn. Cả hai phiên bản đều trộn ở mọi nút trong để tách ảnh hưởng của cutoff khỏi tối ưu bỏ trộn trên mảng đã sắp. Với $1\le c\le N$, thời gian xấu nhất là $O\big(N\log(N/c)+Nc\big)$ với cutoff $c$. Các đoạn lá đóng góp tối đa $O(Nc)$ vì mỗi phần tử được chèn trong đoạn dài không quá $c$. Mảng đệm dùng $O(N)$ bộ nhớ. Stack đệ quy dùng $O(1+\log(N/c))$ bộ nhớ.

## Dữ liệu và cách đo

- Đo ngày 04/12/2026 trên Windows, Intel Core 7 245HX, Microsoft OpenJDK 25.0.4.1. Mỗi JVM chạy với heap ban đầu và tối đa 256 MiB.
- Có sáu cỡ $N$ là 1.000, 1.500, 2.000, 4.000, 5.300 và 8.000. Cỡ 1.500 và 5.300 tạo thêm độ dài đoạn con giữa các điểm chia của bộ kích thước ban đầu.
- Dùng năm loại đầu vào gồm tệp Princeton, ngẫu nhiên, tăng dần, giảm dần và mọi khóa bằng nhau. Bốn cỡ gốc đọc đúng tệp trong [algs4-data](<../../Week 04/algs4-data>). Cỡ 1.500 lấy 1.500 giá trị đầu của tệp 2K, cỡ 5.300 lấy 5.300 giá trị đầu của tệp 8K.
- Tiến trình thứ $f$ dùng bốn dãy ngẫu nhiên cho mỗi cỡ. Seed của mẫu $s$ là $20\,261\,011+100N+10\,000f+s$ với $s=0,1,2,3$. Dữ liệu được tạo bằng [BenchmarkData.java](<../../Week 04/BenchmarkData.java>), sau đó đóng gói. [data.zip](data.zip) chứa đúng 96 mảng mà các tiến trình đọc lại để đo.
- Thử các cutoff 1, 4, 7, 10, 12, 16, 24, 32, 48, 64, 96 và 128. Mỗi trong ba JVM chạy bốn vòng khởi động và chín vòng đo cho mọi tổ hợp. Thứ tự workload và cutoff được xáo lại theo seed trong từng vòng. Trong cùng workload, các cutoff nhận bản sao của cùng 12 mảng trong mỗi lượt đo.
- Đồng hồ đo toàn bộ lời gọi sắp xếp, gồm cấp phát buffer. Đọc ZIP, nhân bản dữ liệu và kiểm tra kết quả với `Arrays.sort` diễn ra ngoài khoảng đo. [measurements.csv](measurements.csv) lưu 9.720 lượt đo, tương ứng 116.640 lần sắp xếp có kiểm tra kết quả.
- Chia thời gian mỗi lượt cho 12 để lấy thời gian trung bình của một lần sắp xếp. Trong từng nhóm cùng loại dữ liệu, kích thước và JVM, lấy trung vị chín lượt để giảm ảnh hưởng của một lượt đo bất thường. Chia trung vị mỗi cutoff cho trung vị cutoff 1 của chính nhóm đó.
- Điểm tổng hợp là trung bình nhân của các tỷ số. Cách tính này cho mỗi nhóm trọng số bằng nhau trên thang tỷ lệ. Chẳng hạn, nhanh gấp đôi ở một nhóm (0,5) và chậm gấp đôi ở nhóm kia (2) cho điểm chung là 1. Điểm càng nhỏ thì thời gian tương đối càng thấp.

## Kết quả

| Cutoff | Tổng hợp | Princeton | Ngẫu nhiên | Tăng dần | Giảm dần | Bằng nhau |
|---:|---:|---:|---:|---:|---:|---:|
| 1 | 1,0000 | 1,0000 | 1,0000 | 1,0000 | 1,0000 | 1,0000 |
| 4 | 0,6632 | 0,7471 | 0,8407 | 0,5869 | 0,6194 | 0,5617 |
| 7 | 0,6226 | 0,7261 | 0,8171 | 0,5224 | 0,5798 | 0,5206 |
| 10 | 0,5667 | 0,6722 | 0,7851 | 0,4637 | **0,5396** | 0,4426 |
| 12 | 0,5562 | 0,6422 | 0,7717 | 0,4366 | 0,5422 | 0,4537 |
| 16 | 0,5322 | 0,6067 | 0,7276 | 0,4256 | 0,5551 | 0,4095 |
| 24 | 0,5075 | 0,5707 | 0,7106 | 0,3888 | 0,5590 | 0,3817 |
| 32 | 0,4888 | 0,5512 | 0,6737 | 0,3613 | 0,6100 | 0,3409 |
| 48 | 0,4901 | 0,5482 | 0,6591 | 0,3454 | 0,6909 | 0,3279 |
| 64 | 0,4821 | **0,5346** | 0,6453 | 0,3163 | 0,8220 | 0,2904 |
| 96 | **0,4738** | 0,5381 | **0,6299** | 0,2927 | 0,9153 | 0,2630 |
| 128 | 0,4849 | 0,5928 | 0,6391 | **0,2442** | 1,1702 | **0,2475** |

![Tỷ số thời gian tổng hợp và theo loại dữ liệu](cutoff.png)

- Cutoff 10 có điểm nhỏ hơn cutoff 7 trong lần đo. Cutoff 96 giảm thêm khoảng 16,4% thời gian tổng hợp so với cutoff 10. So với cutoff 64, chênh lệch chỉ khoảng 1,7%.
- Với dãy tăng hoặc toàn phần tử bằng nhau, Insertion Sort trên mỗi đoạn lá thường chỉ kiểm tra một lần cho mỗi phần tử cần xét. Cutoff lớn giảm số lần trộn. Với dãy giảm, các đoạn lá dài khiến số phép dịch tăng nhanh. Cutoff 128 chậm hơn cả mốc cutoff 1 trên loại dữ liệu này.
- Riêng từng JVM, các điểm tốt nhất lần lượt ở cutoff 128, 24 và 128. Cutoff 96 đứng đầu khi tổng hợp cả ba JVM. Cỡ đầu vào, cách phân bố khóa, JIT và thu gom bộ nhớ đều ảnh hưởng thứ hạng, đặc biệt ở các ngưỡng có điểm gần nhau.

## Chạy lại

Từ thư mục này, chạy `.\run.ps1` để tạo lại `data.zip` và `measurements.csv`. Script biên dịch vào thư mục tạm và chạy ba JVM. Dùng `-OutputDirectory` để ghi kết quả của lần thử mới ở nơi khác. Cần JDK và `algs4.jar` hiện có trong repository.

Chạy `python summarize.py` để tính lại bảng tỷ số từ CSV. Dùng `python summarize.py --plot cutoff.png` để tạo lại hình nếu môi trường có Matplotlib.

Khi chạy lại, `CutoffBenchmark` đối chiếu từng kết quả sắp xếp với `Arrays.sort`. `summarize.py` kiểm tra các nhóm trong CSV có cùng tập cutoff, đủ lượt đo và có cutoff 1 để đối chiếu.
