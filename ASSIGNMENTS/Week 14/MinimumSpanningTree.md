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
