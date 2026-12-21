# Cây bao trùm nhỏ nhất

## Bài 1 · Đồ thị tám đỉnh

### a. Đồ thị

```mermaid
graph LR
    A ---|7| B
    A ---|6| C
    A ---|9| D
    B ---|2| C
    B ---|5| E
    B ---|10| F
    C ---|12| D
    C ---|1| G
    D ---|14| G
    D ---|20| H
    E ---|4| F
    E ---|13| H
    F ---|3| G
    F ---|8| H
    G ---|16| H
```

### b. Prim

Bắt đầu tại A. Mỗi lượt lấy cạnh nhẹ nhất nối một đỉnh trong cây với một đỉnh ngoài cây.

| Lượt | Cạnh chọn | Trọng số | Đỉnh trong cây sau lượt |
|---:|---|---:|---|
| 1 | A–C | 6 | A, C |
| 2 | C–G | 1 | A, C, G |
| 3 | C–B | 2 | A, B, C, G |
| 4 | G–F | 3 | A, B, C, F, G |
| 5 | F–E | 4 | A, B, C, E, F, G |
| 6 | F–H | 8 | A, B, C, E, F, G, H |
| 7 | A–D | 9 | A, B, C, D, E, F, G, H |

Tổng trọng số là $6+1+2+3+4+8+9=33$.

### c. Kruskal

| Cạnh xét | Trọng số | Kết quả |
|---|---:|---|
| C–G | 1 | Chọn |
| B–C | 2 | Chọn |
| F–G | 3 | Chọn |
| E–F | 4 | Chọn |
| B–E | 5 | Bỏ vì B và E đã nối qua C, G, F |
| A–C | 6 | Chọn |
| A–B | 7 | Bỏ vì A và B đã nối qua C |
| F–H | 8 | Chọn |
| A–D | 9 | Chọn rồi dừng vì đã đủ 7 cạnh |

Tổng trọng số của cây là **33**.

### d. Dijkstra từ A đến H

Khi hai đỉnh có cùng khoảng cách tạm thời, lấy đỉnh đứng trước theo bảng chữ cái.

| Đỉnh được chốt | Khoảng cách từ A | Các giá trị `dist` giảm |
|---|---:|---|
| A | 0 | B = 7, C = 6, D = 9 |
| C | 6 | G = 7 |
| B | 7 | E = 12, F = 17 |
| G | 7 | F = 10, H = 23 |
| D | 9 | – |
| F | 10 | H = 18 |
| E | 12 | – |
| H | 18 | Dừng |

Lần ngược các đỉnh trước H thu được `A → C → G → F → H`, có độ dài $6+1+3+8=18$.

## 4.3.1 · Cộng hoặc nhân trọng số với hằng số dương

Mỗi cây bao trùm của đồ thị $V$ đỉnh đều có $V-1$ cạnh. Gọi $w(T)$ là tổng trọng số của cây $T$. Cộng $c>0$ vào từng cạnh cho tổng mới $w(T)+(V-1)c$. Nhân từng trọng số với $c>0$ cho tổng mới $c\,w(T)$.

Cả hai phép biến đổi đều giữ nguyên thứ tự và các trường hợp bằng nhau giữa tổng trọng số của mọi cặp cây bao trùm. Vì vậy tập các MST giữ nguyên.

## 4.3.4 · MST duy nhất khi có trọng số trùng nhau

**Sai.** Xét tam giác với $w(A,B)=w(B,C)=1$ và $w(A,C)=2$. Cây gồm A–B và B–C có tổng trọng số 2, còn hai cây bao trùm chứa A–C đều có tổng trọng số 3. Đồ thị có một MST dù hai cạnh cùng trọng số.

## 4.3.6 · Xóa đỉnh 7 khỏi tinyEWG

Sau khi xóa đỉnh 7 và các cạnh kề với nó, Kruskal chọn các cạnh sau theo thứ tự.

| Cạnh | Trọng số |
|---|---:|
| 2–3 | 0,17 |
| 0–2 | 0,26 |
| 1–3 | 0,29 |
| 1–5 | 0,32 |
| 4–5 | 0,35 |
| 2–6 | 0,40 |

Hai cạnh nhẹ hơn 2–6 bị bỏ là 1–2 và 0–4 vì hai đầu của chúng đã liên thông ở thời điểm xét. Sáu cạnh được chọn nối đủ bảy đỉnh còn lại, với tổng trọng số **1,79**.

## 4.3.9 · `EdgeWeightedGraph` đọc từ input stream

Cài đặt `EdgeWeightedGraph` bằng danh sách kề `Bag<Edge>[]`, bổ sung constructor `EdgeWeightedGraph(In in)` đọc số đỉnh $V$, số cạnh $E$ và $E$ bộ ba `(v, w, weight)`, có kiểm tra hợp lệ chỉ số đỉnh và định dạng đầu vào. [EdgeWeightedGraph.java](4.3.9/EdgeWeightedGraph.java)

## 4.3.10 · `EdgeWeightedGraph` dùng ma trận kề cho đồ thị dày

Cài đặt `AdjMatrixEdgeWeightedGraph` lưu ma trận `Edge[V][V]` đối xứng cho đồ thị vô hướng dày. Hàm `addEdge(Edge e)` từ chối cạnh song song bằng cách trả về `false` nếu `adj[v][w] != null`. Bộ nhớ là $\Theta(V^2)$, kiểm tra tồn tại cạnh trong $O(1)$ và duyệt đỉnh kề của một đỉnh mất $O(V)$. [AdjMatrixEdgeWeightedGraph.java](4.3.10/AdjMatrixEdgeWeightedGraph.java)

## 4.3.14 · Xóa một cạnh khỏi $G$ và cập nhật MST trong $O(E)$

Giả sử $T$ là một MST của $G$, ta xóa cạnh $e=(u,v)$ và đồ thị $G' = G \setminus \{e\}$ vẫn liên thông.

1. **Nếu $e \notin T$**: Mọi cây bao trùm của $G'$ đều là cây bao trùm của $G$, mà $T$ vẫn nằm trong $G'$, nên $T$ tiếp tục là MST của $G'$.
2. **Nếu $e \in T$**: Xóa $e$ khỏi $T$ chia $T$ thành hai thành phần liên thông $A$ (chứa $u$) và $B$ (chứa $v$). Dùng BFS/DFS trên $T \setminus \{e\}$ để đánh dấu mọi đỉnh thuộc $A$ trong $O(V)$. Sau đó duyệt toàn bộ các cạnh còn lại trong $G'$ để tìm cạnh $e^*$ nhẹ nhất có một đầu thuộc $A$ và một đầu thuộc $B$ (mất $O(E)$). Thêm $e^*$ vào $T \setminus \{e\}$ thu được $T'$.

**Chứng minh đúng đắn:** Theo tính chất lát cắt (cut property) áp dụng cho lát cắt $(A, B)$ trong $G'$, cạnh nhẹ nhất $e^*$ vượt qua lát cắt chắc chắn thuộc một MST của $G'$. Do $G'$ liên thông nên $e^*$ luôn tồn tại. Tổng thời gian là $O(V + E) = O(E)$.

## 4.3.15 · Thêm một cạnh mới vào $G$ và cập nhật MST trong $O(V)$

Giả sử $T$ là một MST của $G$ và ta thêm cạnh mới $e=(u,v)$ có trọng số $w(e)$.

1. Nếu $u = v$ (self-loop), MST không đổi.
2. Ngược lại, trong $T$ tồn tại duy nhất một đường đi đơn $P$ nối $u$ và $v$. Chạy DFS/BFS trên $T$ (chỉ có $V-1$ cạnh) để tìm đường đi $P$ trong $O(V)$.
3. Ghép $e$ vào $T$ tạo thành chu trình duy nhất $C = P \cup \{e\}$. Tìm cạnh $e_{\max}$ có trọng số lớn nhất trên $C$ (bao gồm cả $e$).
4. Loại bỏ $e_{\max}$ khỏi $T \cup \{e\}$: nếu $e_{\max} = e$ thì giữ nguyên $T$; nếu không, thay $e_{\max}$ bằng $e$.

**Chứng minh đúng đắn:** Theo tính chất chu trình (cycle property), cạnh nặng nhất $e_{\max}$ trong chu trình $C$ có thể loại khỏi đồ thị mà không làm tăng trọng số MST. Vì $T' = (T \cup \{e\}) \setminus \{e_{\max}\}$ vẫn liên thông, có $V-1$ cạnh và không có cạnh nào nặng hơn có thể cải thiện nó, $T'$ là MST của $G \cup \{e\}$. Tổng thời gian là $O(V)$.
