import java.util.NoSuchElementException;

public class FixedCapacityStackOfStrings {
    private final String[] values;
    private int size;

    public FixedCapacityStackOfStrings(int capacity) {
        values = new String[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == values.length;
    }

    public int size() {
        return size;
    }

    public void push(String value) {
        if (isFull()) {
            throw new IllegalStateException("Stack is full");
        }
        values[size++] = value;
    }

    public String pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        String value = values[--size];
        values[size] = null;
        return value;
    }
}
