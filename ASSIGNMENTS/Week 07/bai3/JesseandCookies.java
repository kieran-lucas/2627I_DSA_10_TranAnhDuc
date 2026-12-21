import java.io.BufferedInputStream;
import java.util.PriorityQueue;
import java.util.Scanner;

public class JesseandCookies {
    public static int cookies(PriorityQueue<Long> queue, long target) {
        int operations = 0;
        while (queue.size() >= 2 && queue.element() < target) {
            long first = queue.remove();
            long second = queue.remove();
            queue.add(first + 2 * second);
            operations++;
        }
        return queue.isEmpty() || queue.element() >= target ? operations : -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(new BufferedInputStream(System.in));
        int count = input.nextInt();
        int target = input.nextInt();
        PriorityQueue<Long> queue = new PriorityQueue<>();
        for (int i = 0; i < count; i++) {
            queue.add((long) input.nextInt());
        }
        System.out.println(cookies(queue, target));
    }
}
