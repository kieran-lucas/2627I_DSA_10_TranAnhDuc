# Câu 6 · Mảng dạng núi

**a. Sắp xếp trong O(n).** Đặt một con trỏ ở đầu mảng và một con trỏ ở cuối. Chúng lần lượt đọc nửa trái theo chiều xuôi và nửa phải theo chiều ngược, nên cả hai dãy đọc được đều tăng dần. Mỗi bước đưa giá trị nhỏ hơn vào kết quả rồi tiến con trỏ tương ứng. Khi một nửa hết, chép phần còn lại của nửa kia. Mỗi phần tử được đọc một lần và ghi một lần, dùng O(n) bộ nhớ cho kết quả.

**b. Tạo mảng dạng núi.** Với API `Comparable[]` và mô hình chỉ so sánh, không thể bảo đảm O(n). Nếu tạo dạng núi trong O(n), ghép với ý a sẽ sắp xếp mọi đầu vào bằng so sánh trong O(n), trái với cận dưới Ω(n log n).

Nếu đầu vào là `int` 32 bit và được phép xét bit, có thể dùng radix sort ổn định bốn lượt theo từng byte, đổi bit dấu khi lấy khóa để số âm đứng trước. Sau đó đảo nửa phải của mảng đã sắp. Số lượt là hằng số, nên toàn bộ chạy trong O(n) với O(n) bộ nhớ phụ.
