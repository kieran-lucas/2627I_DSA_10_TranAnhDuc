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

## A · Liên thông cạnh

Dùng thuật toán Tarjan (DFS với hai mảng `disc[]` và `low[]`) để phát hiện cầu (bridge). Truyền chỉ số cạnh cha `parentEdgeId` thay vì đỉnh cha để xử lý đúng trường hợp có cạnh song song. Đồ thị là liên thông cạnh khi và chỉ khi liên thông (`visitedCount == V`) và không có cạnh nào thỏa `low[v] > disc[u]`. Thời gian $O(V+E)$, bộ nhớ $O(V+E)$. [EdgeConnected.java](edge-connected/EdgeConnected.java)

## B · Đường đi Hamilton trong DAG

Chạy sắp xếp tô pô bằng hàng đợi (Kahn) trong $O(V+E)$. Nếu đồ thị có chu trình, trả về `false`. Ngược lại, kiểm tra mọi cặp đỉnh liên tiếp `(order[i], order[i+1])` đều có cạnh có hướng `order[i] → order[i+1]`. Điều kiện này vừa cần vừa đủ để DAG tồn tại đường đi Hamilton, đồng thời tương đương với việc thứ tự tô pô là duy nhất (`hasUniqueTopologicalOrder`). Thời gian $O(V+E)$, bộ nhớ $O(V)$. [DagHamiltonianPath.java](dag-hamiltonian-path/DagHamiltonianPath.java)

## C · Thuật toán xóa ngược

Sắp xếp các cạnh theo thứ tự trọng số giảm dần. Lần lượt tạm xóa từng cạnh `e = (u, v)` và dùng BFS kiểm tra `u` có còn đi tới `v` hay không. Nếu mất liên thông, giữ lại cạnh `e`; ngược lại xóa hẳn. Sử dụng mảng `active[]` theo chỉ số cạnh nên hỗ trợ đúng cả cạnh song song. [ReverseDeleteMST.java](reverse-delete-mst/ReverseDeleteMST.java)

**Chứng minh đúng đắn:** Khi xét cạnh `e` đang thuộc một chu trình (tức `u` và `v` vẫn liên thông sau khi tạm xóa `e`), mọi cạnh còn lại trong chu trình đó đều có trọng số không lớn hơn `e` (vì các cạnh nặng hơn đã được xét trước). Theo tính chất chu trình, có thể xóa `e` mà vẫn bảo toàn tồn tại MST. Khi không thể xóa `e`, `e` là cầu của đồ thị còn lại nên bắt buộc thuộc mọi MST của đồ thị còn lại.

**Độ phức tạp:** Số phép so sánh trọng số cạnh khi sắp xếp là $O(E \log E)$. Tổng thời gian kiểm tra liên thông là $O(E(V + E))$ khi dùng BFS/DFS trực tiếp.

## D · Đường đi dài nhất tại DAG

Đảo dấu trọng số mọi cạnh (`-e.weight()`) để đưa bài toán tìm đường đi dài nhất về tìm đường đi ngắn nhất trên DAG. Lấy thứ tự tô pô bằng `Topological`, khởi tạo `distTo[source] = 0`, các đỉnh khác bằng $+\infty$, rồi dãn cạnh theo đúng thứ tự tô pô. Đổi dấu ngược lại khi trả về khoảng cách và lưu cạnh gốc khi truy vết đường đi. Hoạt động đúng cả khi đồ thị gốc có trọng số âm. Thời gian và bộ nhớ $O(V+E)$. [DagLongestPath.java](dag-longest-path/DagLongestPath.java)
