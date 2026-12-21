# Ôn tập đồ thị

## A · Xử lý ảnh

`floodFill(image, row, col, color)` dùng BFS từ ô `(row, col)` trên ảnh hình chữ nhật, xét bốn ô kề theo hàng hoặc cột. Mỗi ô được đổi màu ngay khi đưa vào hàng đợi, nên chỉ được đưa vào một lần. Hàm trả lại ảnh đã cập nhật. Nếu vùng được tô có $k$ ô, thời gian và bộ nhớ phụ là $O(k)$. [FloodFill.java](flood-fill/FloodFill.java)

## B · Sắp xếp tô pô và BFS

Xét DAG có các cạnh `s → a`, `s → b`, `a → c` và `c → b`. Từ `s`, BFS cho khoảng cách tới `b` bằng 1 và tới `c` bằng 2. Xếp theo khoảng cách tăng dần đặt `b` trước `c`, trong khi cạnh `c → b` yêu cầu thứ tự ngược lại.

## B · Sắp xếp tô pô dùng hàng đợi

`sort(graph)` lấy các đỉnh bậc vào 0 từ hàng đợi. Khi lấy một đỉnh ra, hàm giảm bậc vào còn lại của các đỉnh kề theo các cạnh đi ra. Nếu hàng đợi cạn khi vẫn còn đỉnh chưa xếp, phần đồ thị còn lại có chu trình và hàm trả về `null`. Thời gian là $O(V+E)$ và bộ nhớ phụ là $O(V)$. [QueueTopologicalSort.java](queue-topological-sort/QueueTopologicalSort.java)

## D · Trọng số đỉnh

Giữ nguyên các đỉnh và chiều cạnh. Gán cho mỗi cạnh $u \to v$ trọng số $w'(u,v)=w(v)$, với $w(v)$ là trọng số đỉnh $v$. Trên đường đi $s=v_0\to v_1\to\cdots\to v_k=t$, chi phí mới là $\sum_{i=1}^{k} w(v_i)$. Cộng thêm $w(s)$ thu lại chi phí theo trọng số đỉnh, kể cả khi $s=t$ và đường đi có 0 cạnh.

Với cùng nguồn $s$, hạng $w(s)$ cố định nên đường đi có tổng trọng số cạnh nhỏ nhất cũng có tổng trọng số đỉnh nhỏ nhất. Các trọng số cạnh mới không âm, nên có thể dùng Dijkstra.

## D · Tất cả các đường đi ngắn nhất trên một trục

Chọn một đỉnh đầu mút $r$ rồi duyệt dọc theo trục. Lưu `prefix[r] = 0`. Khi đi từ $u$ sang đỉnh tiếp theo $v$, đặt `prefix[v] = prefix[u] + w(u, v)` và lưu vị trí `pos[v]` trên trục.

Giữa hai đỉnh chỉ có một đường đi đơn. Nếu `pos[u] > pos[v]`, đổi chỗ $u$ và $v$. Khoảng cách cần trả là `prefix[v] - prefix[u]`, bằng tổng trọng số đoạn trục giữa hai đỉnh. Tiền xử lý mất $O(V+E)=O(V)$ thời gian và $O(V)$ bộ nhớ. Mỗi truy vấn mất $O(1)$ thời gian.
