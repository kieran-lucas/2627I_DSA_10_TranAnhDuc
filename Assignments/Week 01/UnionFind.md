# Bài 3 và 4 · Weighted Quick-Union

## Bài 3

Các cặp hợp lệ là **(4, 0), (5, 0) và (8, 9)**.

- Ngay trước khi thêm cạnh `0 → 4`, hai cây gốc 0 và 4 đều có bốn nút. Trong `union(5, 0)`, `find(5) = 4` và `find(0) = 0`. Khi hai kích thước bằng nhau, gốc ứng với đối số thứ hai trỏ tới gốc ứng với đối số thứ nhất, nên lệnh gán `parent[0] = 4`. `union(4, 0)` cho cùng kết quả. Đổi thứ tự thành `union(0, 4)` thì `parent[4] = 0`.
- `union(8, 9)` có thể nối hai nút đơn sau khi đã hình thành cây gốc 4.
- Với `(2, 3)` và `(5, 7)`, cạnh cần tạo sẽ trỏ tới 2 hoặc 5, nhưng ở thời điểm ngay trước lệnh cuối các nút đó đã có cha. Union chỉ nối hai gốc.
- Nếu `(4, 5)` là lệnh cuối, phía gốc 4 phải chứa sẵn nhánh gốc 0. Khi thiếu nhánh 5, phía gốc 4 có tối đa hai nút trước lúc nhận nhánh 0 có bốn nút, nên cạnh `0 → 4` không thể được tạo. Tương tự, nếu `(6, 4)` là lệnh cuối, bên gốc 4 có tối đa ba nút trước khi nhận nhánh 0.

## Bài 4

`parent[8]` có thể là **0, 4 hoặc 8**. Nút 8 có thể đứng riêng với con 9, hoặc cả cây hai nút có thể nối vào một trong hai cây gốc 0 và 4. Các nút 1, 2, 3, 6 và 7 đều là lá, nên gốc đơn của chúng không nhận được cây hai nút. Nếu 8 trỏ tới 5, cây gốc 5 sẽ có bốn nút vào lúc nối với 4, trong khi phía 4 chỉ có tối đa hai nút. Nếu 8 trỏ tới 9 thì tạo chu trình.
