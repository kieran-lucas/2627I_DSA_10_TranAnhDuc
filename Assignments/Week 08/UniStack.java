import java.util.NoSuchElementException;
import java.util.TreeMap;

/**
 * Ngăn xếp chứa các chuỗi phân biệt. Push một chuỗi đã có sẽ đưa nó lên đỉnh.
 * Với push("A"), push("B"), push("A"), TreeMap tìm lại nút A.
 * Danh sách liên kết đôi gỡ A ở dưới B rồi đưa A lên đỉnh.
 * Hai lần pop tiếp theo trả về A rồi B.
 * Với mỗi phép so sánh khóa tính là O(1), TreeMap bảo đảm push và pop
 * tốn O(log n) trong trường hợp xấu nhất. Bộ nhớ phụ là O(n).
 */
public class UniStack {
    private final TreeMap<String, Node> nodes = new TreeMap<>();
    private Node top;

    private static final class Node {
        private final String value;
        private Node previous;
        private Node next;

        private Node(String value) {
            this.value = value;
        }
    }

    public void push(String value) {
        Node node = nodes.get(value);
        if (node == null) {
            node = new Node(value);
            nodes.put(value, node);
        } else {
            unlink(node);
        }

        node.previous = null;
        node.next = top;
        if (top != null) {
            top.previous = node;
        }
        top = node;
    }

    public String pop() {
        if (top == null) {
            throw new NoSuchElementException("Stack is empty");
        }
        Node node = top;
        nodes.remove(node.value);
        unlink(node);
        return node.value;
    }

    public int size() {
        return nodes.size();
    }

    private void unlink(Node node) {
        if (node.previous == null) {
            top = node.next;
        } else {
            node.previous.next = node.next;
        }
        if (node.next != null) {
            node.next.previous = node.previous;
        }
    }
}
