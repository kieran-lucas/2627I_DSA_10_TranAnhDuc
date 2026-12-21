import java.util.Scanner;

public class QuicksortPartition {
    static int[] partition(int[] values) {
        if (values.length == 0) {
            return values;
        }
        int pivot = values[0];
        int[] result = new int[values.length];
        int next = 0;
        for (int value : values) {
            if (value < pivot) {
                result[next++] = value;
            }
        }
        for (int value : values) {
            if (value == pivot) {
                result[next++] = value;
            }
        }
        for (int value : values) {
            if (value > pivot) {
                result[next++] = value;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = new int[input.nextInt()];
        for (int i = 0; i < values.length; i++) {
            values[i] = input.nextInt();
        }
        StringBuilder output = new StringBuilder();
        for (int value : partition(values)) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(value);
        }
        System.out.println(output);
    }
}
