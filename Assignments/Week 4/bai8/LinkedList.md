# Bài 8 · Sort và LinkedList

**Insertion Sort.** LinkedList dùng được. Nếu iterator đã ở vị trí chèn, việc nối nút tốn O(1). Tìm vị trí đó vẫn tốn O(n) trong trường hợp xấu nhất, nên toàn bộ phép sắp xếp vẫn có thể tốn O(n²). Với mảng, việc chèn có thể phải dịch O(n) phần tử. Trên mảng tăng dần hoặc toàn khóa bằng nhau, mỗi lượt không phải dịch nên tổng thời gian là O(n). Danh sách cũng đạt O(n) trên dãy khóa đã tăng dần nếu chỉ cần kiểm tra từng nút với nút đứng trước.

**Selection Sort.** Mảng phù hợp hơn. LinkedList không giảm được số phép so sánh. Mỗi lượt vẫn phải quét phần chưa sắp, tổng cộng n(n−1)/2 phép so sánh. Trên mảng, mỗi lượt chỉ đổi chỗ hai phần tử, nên khả năng nối hoặc xóa nút nhanh của LinkedList ít có ích. Mảng còn truy cập theo chỉ số trong O(1), lưu phần tử liên tiếp và tránh tốn bộ nhớ cho liên kết giữa các nút.

`ListIterator` của LinkedList giữ vị trí đang duyệt và cho phép tiến, lùi hay sửa tại đó trong O(1). Nếu thay mỗi lần truy cập mảng bằng `get(i)` hoặc `set(i, value)` trong hai vòng lặp lồng nhau, chi phí duyệt đến nút có thể làm thời gian tăng lên O(n³). [Tài liệu Java LinkedList](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedList.html)
