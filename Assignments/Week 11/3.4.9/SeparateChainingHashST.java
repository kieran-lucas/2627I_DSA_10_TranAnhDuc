import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SeparateChainingHashST<Key, Value> {
    private static final int DEFAULT_CAPACITY = 4;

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

    private List<Node<Key, Value>> buckets;
    private int size;

    public SeparateChainingHashST() {
        this(DEFAULT_CAPACITY);
    }

    public SeparateChainingHashST(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        buckets = emptyBuckets(capacity);
    }

    private List<Node<Key, Value>> emptyBuckets(int capacity) {
        List<Node<Key, Value>> result = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) {
            result.add(null);
        }
        return result;
    }

    private int bucket(Key key) {
        return Math.floorMod(Objects.requireNonNull(key).hashCode(), buckets.size());
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(Key key) {
        return get(key) != null;
    }

    public Iterable<Key> keys() {
        List<Key> result = new ArrayList<>(size);
        for (Node<Key, Value> first : buckets) {
            for (Node<Key, Value> node = first; node != null; node = node.next) {
                result.add(node.key);
            }
        }
        return result;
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
        if (size >= 10L * buckets.size()) {
            resize(Math.multiplyExact(2, buckets.size()));
            index = bucket(key);
        }
        buckets.set(index, new Node<>(key, value, buckets.get(index)));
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
                if (buckets.size() > DEFAULT_CAPACITY && size <= 2L * buckets.size()) {
                    resize(Math.max(DEFAULT_CAPACITY, buckets.size() / 2));
                }
                return;
            }
            previous = node;
        }
    }

    private void resize(int capacity) {
        List<Node<Key, Value>> oldBuckets = buckets;
        buckets = emptyBuckets(capacity);
        for (Node<Key, Value> first : oldBuckets) {
            Node<Key, Value> node = first;
            while (node != null) {
                Node<Key, Value> next = node.next;
                int index = bucket(node.key);
                node.next = buckets.get(index);
                buckets.set(index, node);
                node = next;
            }
        }
    }
}
