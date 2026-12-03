import java.io.BufferedInputStream;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class RunningMedian {
    public static void main(String[] args) {
        Scanner input = new Scanner(new BufferedInputStream(System.in));
        PrintWriter output = new PrintWriter(System.out);
        int n = input.nextInt();
        PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> upper = new PriorityQueue<>();

        // Mỗi phần tử cần một lần chèn và tối đa một lần chuyển giữa hai heap.
        // Tổng thời gian O(n log n) và bộ nhớ O(n).
        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            if (lower.isEmpty() || value <= lower.peek()) {
                lower.add(value);
            } else {
                upper.add(value);
            }

            if (lower.size() > upper.size() + 1) {
                upper.add(lower.remove());
            } else if (upper.size() > lower.size()) {
                lower.add(upper.remove());
            }

            long twiceMedian = lower.size() == upper.size()
                    ? (long) lower.peek() + upper.peek()
                    : 2L * lower.peek();
            if (twiceMedian < 0) {
                output.print('-');
                twiceMedian = -twiceMedian;
            }
            output.print(twiceMedian / 2);
            output.println(twiceMedian % 2 == 0 ? ".0" : ".5");
        }
        output.flush();
    }
}
