import java.util.NoSuchElementException;

public class PriorityQueue {
    private final int[] values;
    private int size;

    public PriorityQueue(int capacity) {
        values = new int[capacity];
    }

    public void insert(int value) {
        if (size == values.length) {
            throw new IllegalStateException("Queue is full");
        }
        values[size++] = value;
    }

    public int deleteMin() {
        if (size == 0) {
            throw new NoSuchElementException("Queue is empty");
        }
        int minimum = 0;
        for (int i = 1; i < size; i++) {
            if (values[i] < values[minimum]) {
                minimum = i;
            }
        }
        int result = values[minimum];
        values[minimum] = values[--size];
        return result;
    }
}
