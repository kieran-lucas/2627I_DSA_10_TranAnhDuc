import edu.princeton.cs.algs4.Heap;
import edu.princeton.cs.algs4.MaxPQ;
import edu.princeton.cs.algs4.MinPQ;
import java.util.ArrayList;
import java.util.List;

public class PriorityQueueTrials {
    public static void main(String[] args) {
        // Dãy ở bài 2.4.1. Dấu * lấy khóa ưu tiên ra khỏi mỗi hàng đợi.
        String[] operations = "P R I O * R * * I * T * Y * * * Q U E * * * U * E".split(" ");
        MaxPQ<String> max = new MaxPQ<>();
        MinPQ<String> min = new MinPQ<>();
        List<String> removedMax = new ArrayList<>();
        List<String> removedMin = new ArrayList<>();

        for (String operation : operations) {
            if (operation.equals("*")) {
                removedMax.add(max.delMax());
                removedMin.add(min.delMin());
            } else {
                max.insert(operation);
                min.insert(operation);
            }
        }

        System.out.println("MaxPQ removed " + String.join(" ", removedMax));
        System.out.println("MinPQ removed " + String.join(" ", removedMin));
        System.out.println("Remaining keys - MaxPQ " + max.max() + ", MinPQ " + min.min());

        String[] keys = "S O R T E X A M P L E".split(" ");
        System.out.println("Heapsort input  " + String.join(" ", keys));
        Heap.sort(keys);
        System.out.println("Heapsort output " + String.join(" ", keys));
    }
}
