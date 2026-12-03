import edu.princeton.cs.algs4.Merge;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;

public class QuickBenchmark {
    private static final String[] TYPES = {"file", "random", "ascending", "descending", "equal"};
    private static final int[] SIZES = {1000, 2000, 4000, 8000};
    private static final int ALGORITHMS = 4;

    public static void main(String[] args) {
        for (int run = 0; run < 120; run++) {
            int[] input = BenchmarkData.create(TYPES[1], SIZES[0], 10_000 + run);
            measure(input, run);
        }

        System.out.println("type,size,runs,quick_shuffle_ns,quick_raw_ns,insertion_ns,merge_ns");
        for (String type : TYPES) {
            for (int size : SIZES) {
                int repetitions = type.equals("ascending") || type.equals("equal") ? 100 : 10;
                long[] totals = new long[ALGORITHMS];
                for (int run = -12; run < repetitions; run++) {
                    int[] input = BenchmarkData.create(type, size, run);
                    long[] elapsed = measure(input, run);
                    if (run >= 0) {
                        for (int algorithm = 0; algorithm < ALGORITHMS; algorithm++) {
                            totals[algorithm] += elapsed[algorithm];
                        }
                    }
                }
                System.out.printf(Locale.ROOT, "%s,%d,%d,%.2f,%.2f,%.2f,%.2f%n",
                        type, size, repetitions, (double) totals[0] / repetitions,
                        (double) totals[1] / repetitions, (double) totals[2] / repetitions,
                        (double) totals[3] / repetitions);
            }
        }
    }

    private static long[] measure(int[] input, int run) {
        int[] expected = input.clone();
        Arrays.sort(expected);
        long[] times = new long[ALGORITHMS];

        for (int step = 0; step < ALGORITHMS; step++) {
            int algorithm = Math.floorMod(run + step, ALGORITHMS);
            if (algorithm == 3) {
                Integer[] values = new Integer[input.length];
                for (int i = 0; i < input.length; i++) {
                    values[i] = input[i];
                }
                long start = System.nanoTime();
                Merge.sort(values);
                times[algorithm] = System.nanoTime() - start;
                for (int i = 0; i < expected.length; i++) {
                    if (values[i] != expected[i]) {
                        throw new AssertionError("Unexpected result from Mergesort");
                    }
                }
                continue;
            }

            int[] values = input.clone();
            Random random = new Random(26_270L + run);
            long start = System.nanoTime();
            if (algorithm == 2) {
                InsertionSort.sort(values);
            } else {
                if (algorithm == 0) {
                    shuffle(values, random);
                }
                quicksort(values, 0, values.length - 1);
            }
            times[algorithm] = System.nanoTime() - start;
            if (!Arrays.equals(values, expected)) {
                throw new AssertionError("Unexpected sort result for algorithm " + algorithm);
            }
        }
        return times;
    }

    private static void shuffle(int[] values, Random random) {
        for (int i = values.length - 1; i > 0; i--) {
            swap(values, i, random.nextInt(i + 1));
        }
    }

    static void quicksort(int[] values, int lo, int hi) {
        while (lo < hi) {
            int pivot = partition(values, lo, hi);
            if (pivot - lo < hi - pivot) {
                quicksort(values, lo, pivot - 1);
                lo = pivot + 1;
            } else {
                quicksort(values, pivot + 1, hi);
                hi = pivot - 1;
            }
        }
    }

    private static int partition(int[] values, int lo, int hi) {
        int pivot = values[lo];
        int left = lo;
        int right = hi + 1;
        while (true) {
            do {
                left++;
            } while (values[left] < pivot && left < hi);
            do {
                right--;
            } while (values[right] > pivot);
            if (left >= right) {
                swap(values, lo, right);
                return right;
            }
            swap(values, left, right);
        }
    }

    private static void swap(int[] values, int first, int second) {
        int saved = values[first];
        values[first] = values[second];
        values[second] = saved;
    }
}
