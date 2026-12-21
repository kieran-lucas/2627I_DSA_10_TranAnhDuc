# Bài 6 - Đếm từ

Chương trình mặc định dùng `RedBlackBST` với hai chế độ bổ sung. `--treemap` in cùng bảng tần suất bằng `TreeMap`. `--compare` đo hai cấu trúc, kiểm tra từng khóa và tần suất theo cùng thứ tự. Cả hai bản tách từ UTF-8, bỏ dấu câu, chuẩn hóa Unicode NFC và gộp chữ hoa/thường. Ví dụ `Áo áo, x! XE xe.` cho `x 1`, `xe 2` và `áo 2` trên ba dòng theo thứ tự Java String.

## Đo trên dữ liệu tự sinh

Script sinh 10.000 dòng, mỗi dòng 25 từ. Từ điển gồm `t` nối với ba chữ cái từ `a` đến `p`. Với seed 2627, script lấy số ngẫu nhiên $u$ trong $[0,1)$ rồi chọn từ ở chỉ số $\lfloor4096u^2\rfloor$. Các từ ở đầu từ điển vì vậy lặp nhiều hơn. [generate_corpus.py](generate_corpus.py)

| Token | Từ phân biệt | Lượt đo | RedBlackBST TB (ms) | TreeMap TB (ms) |
|---:|---:|---:|---:|---:|
| 250.000 | 4.096 | 8 | 61,737 | 27,672 |

Lần đo trên dùng Python 3.14.7 và Microsoft OpenJDK 25.0.4.1. Từ thư mục này, chạy lệnh sau trong PowerShell với JDK 11 trở lên.

```powershell
python generate_corpus.py | java --class-path '../../../lib/algs4.jar' WordFrequency.java --compare
```

Chương trình khởi động ba lượt, đo tám lượt và đổi thứ tự chạy sau mỗi lượt. Đồng hồ chỉ tính thời gian xây bảng. Sau mỗi lượt, chương trình so từng khóa và tần suất giữa hai cây. CSV in thời gian trung bình bằng nano giây, còn bảng trên đã đổi sang mili giây. Trong lần đo này, `TreeMap` nhanh hơn khoảng 2,2 lần. Hai cách cập nhật khác nhau, với `TreeMap.merge` và cặp `get/put` của `RedBlackBST`.

Với $N$ token và $U$ từ khác nhau, cả hai cách đếm dùng $O(N\log(U+1))$ phép so sánh khóa trong trường hợp xấu nhất. Bảng có $O(U)$ mục. Chế độ đo giữ thêm $O(N)$ tham chiếu để chạy hai cây trên đúng cùng dãy từ.
