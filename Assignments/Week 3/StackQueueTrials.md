# Bài 1 · Thử nghiệm Stack và Queue

Dùng các chương trình mẫu trong `lib/algs4.jar`. Mỗi lần chạy đều đọc chuỗi dưới đây từ stdin. Ký tự `-` lấy một phần tử khỏi cấu trúc.

```text
to be or not to - be - - that - - - is
```

| Lớp mẫu trong `edu.princeton.cs.algs4` | Kết quả chạy |
|---|---|
| Stack | `to be not that or be (2 left on stack)` |
| ResizingArrayStack | `to be not that or be (2 left on stack)` |
| Queue | `to be or not to be (2 left on queue)` |
| ResizingArrayQueue | `to be or not to be (2 left on queue)` |

Stack liên kết và stack mảng co giãn cho cùng thứ tự LIFO. Hai queue cho cùng thứ tự FIFO. `StackQueueDemo.java` đối chiếu thêm bản tự cài bằng danh sách liên kết với các cấu trúc mẫu.

Chạy từ thư mục gốc bằng `java -cp lib/algs4.jar edu.princeton.cs.algs4.Stack`, rồi thay tên lớp để lặp lại ba lượt còn lại.
