import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.TreeMap;

public class TestBST {
    public static void main(String[] args) {
        BST<Integer, Integer> tree = new BST<>();
        for (int key : new int[] {6, 2, 9, 1, 4, 8, 11, 3, 5, 7, 10}) {
            tree.put(key, key);
        }

        check(tree.min() == 1 && tree.max() == 11, "min/max");
        check(tree.floor(6) == 6 && tree.ceiling(6) == 6, "closed floor/ceiling");
        check(tree.select(0) == 1 && tree.select(10) == 11, "select endpoints");
        check(tree.rank(0) == 0 && tree.rank(6) == 5 && tree.rank(12) == 11, "rank");
        check(keys(tree.keys(3, 7)).equals(Arrays.asList(3, 4, 5, 6, 7)), "range keys");
        check(keys(tree.keys(7, 3)).isEmpty(), "reversed interval");
        check(tree.height() == 3 && tree.heightCached() == 3, "height");
        check(tree.avgCompares() == 3.0 && tree.avgComparesCached() == 3.0, "avgCompares");

        tree.delete(6);
        check(!tree.contains(6) && tree.floor(6) == 5 && tree.ceiling(6) == 7, "delete with two children");
        tree.deleteMin();
        tree.deleteMax();
        check(keys(tree.keys()).equals(Arrays.asList(2, 3, 4, 5, 7, 8, 9, 10)), "deleteMin/deleteMax");

        randomized();
        System.out.println("TestBST passed (fixed cases and 2,000 randomized operations)");
    }

    private static void randomized() {
        BST<Integer, Integer> tree = new BST<>();
        TreeMap<Integer, Integer> reference = new TreeMap<>();
        Random random = new Random(2627);
        for (int step = 0; step < 2000; step++) {
            int key = random.nextInt(101) - 50;
            switch (random.nextInt(5)) {
                case 0:
                case 1:
                    tree.put(key, step);
                    reference.put(key, step);
                    break;
                case 2:
                    tree.delete(key);
                    reference.remove(key);
                    break;
                case 3:
                    if (!reference.isEmpty()) {
                        tree.deleteMin();
                        reference.pollFirstEntry();
                    }
                    break;
                default:
                    if (!reference.isEmpty()) {
                        tree.deleteMax();
                        reference.pollLastEntry();
                    }
            }

            List<Integer> expected = new ArrayList<>(reference.keySet());
            check(keys(tree.keys()).equals(expected), "keys after step " + step);
            check(tree.size() == reference.size(), "size");
            check(tree.height() == tree.heightCached(), "cached height");
            check(tree.avgCompares() == tree.avgComparesCached(), "cached average");
            if (expected.isEmpty()) {
                expectMissing(tree::min);
                expectMissing(tree::max);
                expectMissing(tree::deleteMin);
                expectMissing(tree::deleteMax);
                continue;
            }

            check(tree.min().equals(reference.firstKey()) && tree.max().equals(reference.lastKey()), "extrema");
            Integer floor = reference.floorKey(key);
            Integer ceiling = reference.ceilingKey(key);
            if (floor == null) expectMissing(() -> tree.floor(key));
            else check(tree.floor(key).equals(floor), "floor");
            if (ceiling == null) expectMissing(() -> tree.ceiling(key));
            else check(tree.ceiling(key).equals(ceiling), "ceiling");

            int index = Collections.binarySearch(expected, key);
            check(tree.rank(key) == (index < 0 ? -index - 1 : index), "rank");
            for (int i = 0; i < expected.size(); i++) {
                check(tree.select(i).equals(expected.get(i)), "select");
            }
        }
    }

    private static List<Integer> keys(Iterable<Integer> keys) {
        List<Integer> result = new ArrayList<>();
        for (int key : keys) {
            result.add(key);
        }
        return result;
    }

    private static void expectMissing(Runnable action) {
        try {
            action.run();
        } catch (NoSuchElementException expected) {
            return;
        }
        throw new AssertionError("Expected NoSuchElementException");
    }

    private static void check(boolean valid, String message) {
        if (!valid) {
            throw new AssertionError(message);
        }
    }
}
