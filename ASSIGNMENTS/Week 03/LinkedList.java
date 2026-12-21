import java.util.Objects;

public class LinkedList {
    public static class Node {
        final String data;
        Node next;

        Node(String data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node first;

    public void addFirst(String data) {
        first = new Node(data, first);
    }

    public void append(String data) {
        first = append(first, data);
    }

    private Node append(Node node, String data) {
        if (node == null) {
            return new Node(data, null);
        }
        node.next = append(node.next, data);
        return node;
    }

    public Node findFirst(String data) {
        for (Node node = first; node != null; node = node.next) {
            if (Objects.equals(node.data, data)) {
                return node;
            }
        }
        return null;
    }

    public void deleteFirst(String data) {
        first = deleteFirst(first, data);
    }

    private Node deleteFirst(Node node, String data) {
        if (node == null) {
            return null;
        }
        if (Objects.equals(node.data, data)) {
            return node.next;
        }
        node.next = deleteFirst(node.next, data);
        return node;
    }

    public void deleteAll(String data) {
        first = deleteAll(first, data);
    }

    private Node deleteAll(Node node, String data) {
        if (node == null) {
            return null;
        }
        node.next = deleteAll(node.next, data);
        if (Objects.equals(node.data, data)) {
            return node.next;
        }
        return node;
    }
}
