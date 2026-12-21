import edu.princeton.cs.algs4.Merge;
import java.util.Arrays;
import java.util.Locale;

public class MergeBenchmark {
    public static void main(String[] args) {
        String[] types = {"file", "random", "ascending", "descending", "equal"};
        int[] sizes = {1000, 2000, 4000, 8000};
        for (int run = 0; run < 100; run++) {
            int[] values = BenchmarkData.create("random", 1000, run);
            InsertionSort.sort(values.clone());
            Merge.sort(box(values));
        }

        System.out.println("type,size,runs,insertion_ns,merge_ns,merge/insertion");
        for (String type : types) {
            for (int size : sizes) {
                int repeats = type.equals("ascending") || type.equals("equal") ? 100 : 10;
                int[] fromFile = type.equals("file") ? BenchmarkData.create(type, size, 0) : null;
                long insertionTotal = 0;
                long mergeTotal = 0;
                for (int run = -20; run < repeats; run++) {
                    int[] original = fromFile == null
                            ? BenchmarkData.create(type, size, run) : fromFile;
                    int[] insertion = original.clone();
                    Integer[] merge = box(original);
                    long insertionTime;
                    long mergeTime;
                    if (run % 2 == 0) {
                        insertionTime = timeInsertion(insertion);
                        mergeTime = timeMerge(merge);
                    } else {
                        mergeTime = timeMerge(merge);
                        insertionTime = timeInsertion(insertion);
                    }
                    int[] expected = original.clone();
                    Arrays.sort(expected);
                    if (!Arrays.equals(insertion, expected)) {
                        throw new AssertionError("Insertion sort differs from Arrays.sort");
                    }
                    for (int i = 0; i < merge.length; i++) {
                        if (merge[i] != expected[i]) {
                            throw new AssertionError("Merge sort differs from Arrays.sort");
                        }
                    }
                    if (run >= 0) {
                        insertionTotal += insertionTime;
                        mergeTotal += mergeTime;
                    }
                }
                System.out.printf(Locale.US, "%s,%d,%d,%.2f,%.2f,%.4f%n",
                        type, size, repeats, (double) insertionTotal / repeats,
                        (double) mergeTotal / repeats, (double) mergeTotal / insertionTotal);
            }
        }
    }

    private static Integer[] box(int[] values) {
        Integer[] boxed = new Integer[values.length];
        for (int i = 0; i < values.length; i++) {
            boxed[i] = values[i];
        }
        return boxed;
    }

    private static long timeInsertion(int[] values) {
        long start = System.nanoTime();
        InsertionSort.sort(values);
        return System.nanoTime() - start;
    }

    private static long timeMerge(Integer[] values) {
        long start = System.nanoTime();
        Merge.sort(values);
        return System.nanoTime() - start;
    }
}
