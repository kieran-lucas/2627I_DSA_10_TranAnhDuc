import java.util.Random;
import java.util.Scanner;

public class FindTheMedian {
    static int median(int[] values) {
        int target = values.length / 2;
        int low = 0;
        int high = values.length - 1;
        Random random = new Random();

        // Phân hoạch ba ngả để các phần tử trùng pivot kết thúc trong một lượt.
        // Pivot ngẫu nhiên có xác suất hằng số thu hẹp đoạn còn tối đa 3/4.
        // Tổng chi phí kỳ vọng O(n), xấu nhất O(n²), bộ nhớ phụ O(1).
        while (low < high) {
            int pivot = values[low + random.nextInt(high - low + 1)];
            int left = low;
            int current = low;
            int right = high;
            while (current <= right) {
                if (values[current] < pivot) {
                    swap(values, left++, current++);
                } else if (values[current] > pivot) {
                    swap(values, current, right--);
                } else {
                    current++;
                }
            }
            if (target < left) {
                high = left - 1;
            } else if (target > right) {
                low = right + 1;
            } else {
                return pivot;
            }
        }
        return values[low];
    }

    private static void swap(int[] values, int first, int second) {
        int saved = values[first];
        values[first] = values[second];
        values[second] = saved;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = new int[input.nextInt()];
        for (int i = 0; i < values.length; i++) {
            values[i] = input.nextInt();
        }
        System.out.println(median(values));
    }
}
