public final class MergeCutoff {
    private MergeCutoff() {
    }

    /** Sorts in place using a shared merge buffer and an inclusive cutoff. */
    public static void sort(int[] values, int cutoff) {
        if (cutoff < 1) {
            throw new IllegalArgumentException("Cutoff must be at least 1");
        }
        if (values.length > 1) {
            sort(values, new int[values.length], 0, values.length, cutoff);
        }
    }

    private static void sort(int[] values, int[] buffer, int from, int to, int cutoff) {
        if (to - from <= cutoff) {
            insertionSort(values, from, to);
            return;
        }

        int length = to - from;
        int mid = from + length / 2 + length % 2;
        sort(values, buffer, from, mid, cutoff);
        sort(values, buffer, mid, to, cutoff);
        merge(values, buffer, from, mid, to);
    }

    private static void insertionSort(int[] values, int from, int to) {
        for (int i = from + 1; i < to; i++) {
            int value = values[i];
            int hole = i;
            while (hole > from && values[hole - 1] > value) {
                values[hole] = values[hole - 1];
                hole--;
            }
            values[hole] = value;
        }
    }

    private static void merge(int[] values, int[] buffer, int from, int mid, int to) {
        System.arraycopy(values, from, buffer, from, to - from);
        int left = from;
        int right = mid;
        for (int output = from; output < to; output++) {
            if (left == mid || (right < to && buffer[right] < buffer[left])) {
                values[output] = buffer[right++];
            } else {
                values[output] = buffer[left++];
            }
        }
    }
}
