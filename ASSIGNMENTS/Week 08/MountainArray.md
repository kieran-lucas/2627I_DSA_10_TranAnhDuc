# Câu 6 · Mảng dạng núi

**a.** Nửa trái đọc từ đầu và nửa phải đọc từ cuối tạo thành hai dãy tăng dần. Hai con trỏ lần lượt bắt đầu ở 0 và 2n − 1. Mỗi lượt, phần tử nhỏ hơn được ghi vào mảng kết quả và con trỏ tương ứng tiến về giữa. Khi một nửa hết, phần còn lại của nửa kia được chép tiếp. Mỗi con trỏ đi qua n phần tử, nên thời gian và bộ nhớ phụ đều là O(n).

**b.** Với `Comparable[]`, nếu tạo được dạng núi trong O(n) bằng phép so sánh thì ghép với ý a sẽ sắp xếp được mảng bất kỳ trong O(n). Điều này trái với cận dưới Ω(n log n) của sắp xếp bằng so sánh.

Với `int` 32 bit, radix sort ổn định qua bốn byte rồi đảo nửa phải của mảng đã sắp sẽ tạo dạng núi. Khi tính khóa radix, đổi bit dấu để số âm đứng trước số không âm. Bốn lượt sắp xếp và một lượt đảo nửa mảng tốn O(n) thời gian và O(n) bộ nhớ phụ.
