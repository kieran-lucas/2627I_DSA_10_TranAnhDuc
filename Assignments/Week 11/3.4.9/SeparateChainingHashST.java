import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SeparateChainingHashST<Key, Value> {
    private static class Node<Key, Value> {
        final Key key;
        Value value;
        Node<Key, Value> next;

        Node(Key key, Value value, Node<Key, Value> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final List<Node<Key, Value>> buckets;
    private int size;

    public SeparateChainingHashST() {
        this(4);
    }

    public SeparateChainingHashST(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        buckets = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) {
            buckets.add(null);
        }
    }

    private int bucket(Key key) {
        return Math.floorMod(Objects.requireNonNull(key).hashCode(), buckets.size());
    }

    public int size() {
        return size;
    }

    public Value get(Key key) {
        for (Node<Key, Value> node = buckets.get(bucket(key)); node != null; node = node.next) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
    }

    public void put(Key key, Value value) {
        if (value == null) {
            delete(key);
            return;
        }
        int index = bucket(key);
        Node<Key, Value> first = buckets.get(index);
        for (Node<Key, Value> node = first; node != null; node = node.next) {
            if (node.key.equals(key)) {
                node.value = value;
                return;
            }
        }
        buckets.set(index, new Node<>(key, value, first));
        size++;
    }

    public void delete(Key key) {
        int index = bucket(key);
        Node<Key, Value> previous = null;
        for (Node<Key, Value> node = buckets.get(index); node != null; node = node.next) {
            if (node.key.equals(key)) {
                if (previous == null) {
                    buckets.set(index, node.next);
                } else {
                    previous.next = node.next;
                }
                size--;
                return;
            }
            previous = node;
        }
    }
}
