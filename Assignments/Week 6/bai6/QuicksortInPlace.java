import java.io.PrintWriter;
import java.util.Scanner;

public class QuicksortInPlace {
    private static void sort(int[] values, int low, int high, PrintWriter output) {
        if (low >= high) {
            return;
        }

        int pivot = partition(values, low, high);
        print(values, output);
        sort(values, low, pivot - 1, output);
        sort(values, pivot + 1, high, output);
    }

    private static int partition(int[] values, int low, int high) {
        int pivot = values[high];
        int next = low;
        for (int i = low; i < high; i++) {
            if (values[i] <= pivot) {
                swap(values, next++, i);
            }
        }
        swap(values, next, high);
        return next;
    }

    private static void swap(int[] values, int first, int second) {
        int saved = values[first];
        values[first] = values[second];
        values[second] = saved;
    }

    private static void print(int[] values, PrintWriter output) {
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                output.print(' ');
            }
            output.print(values[i]);
        }
        output.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = new int[input.nextInt()];
        for (int i = 0; i < values.length; i++) {
            values[i] = input.nextInt();
        }
        PrintWriter output = new PrintWriter(System.out);
        sort(values, 0, values.length - 1, output);
        output.flush();
    }
}
