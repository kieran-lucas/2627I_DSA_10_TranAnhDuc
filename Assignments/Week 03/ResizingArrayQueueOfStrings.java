import java.util.NoSuchElementException;

class FixedCapacityArrayQueueOfStrings {
    private String[] values;
    private int first;
    private int next;
    private int size;

    FixedCapacityArrayQueueOfStrings(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        values = new String[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void enqueue(String item) {
        if (size == values.length) {
            throw new IllegalStateException("Queue is full");
        }
        values[next] = item;
        next = advance(next);
        size++;
    }

    public String dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        String item = values[first];
        values[first] = null;
        first = advance(first);
        size--;
        return item;
    }

    protected int capacity() {
        return values.length;
    }

    protected void resize(int capacity) {
        String[] copy = new String[capacity];
        int source = first;
        for (int i = 0; i < size; i++) {
            copy[i] = values[source];
            source = advance(source);
        }
        values = copy;
        first = 0;
        next = size;
    }

    private int advance(int index) {
        return index + 1 == values.length ? 0 : index + 1;
    }
}

public class ResizingArrayQueueOfStrings extends FixedCapacityArrayQueueOfStrings {
    public ResizingArrayQueueOfStrings() {
        super(2);
    }

    @Override
    public void enqueue(String item) {
        if (size() == capacity()) {
            resize(Math.multiplyExact(2, capacity()));
        }
        super.enqueue(item);
    }

    @Override
    public String dequeue() {
        String item = super.dequeue();
        if (capacity() > 2 && size() == capacity() / 4) {
            resize(capacity() / 2);
        }
        return item;
    }
}
