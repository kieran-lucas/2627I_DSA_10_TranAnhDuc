import edu.princeton.cs.algs4.RedBlackBST;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordFrequency {
    private static final Pattern WORD = Pattern.compile("\\p{L}[\\p{L}\\p{M}]*");

    static RedBlackBST<String, Long> count(BufferedReader input) throws IOException {
        RedBlackBST<String, Long> counts = new RedBlackBST<>();
        readWords(input, word -> add(counts, word));
        return counts;
    }

    private static void add(RedBlackBST<String, Long> counts, String word) {
        Long frequency = counts.get(word);
        counts.put(word, frequency == null ? 1L : frequency + 1L);
    }

    static void readWords(BufferedReader input, Consumer<String> accept) throws IOException {
        // Đọc theo dòng; từ gồm chữ cái và có thể có dấu Unicode đi kèm.
        String line;
        while ((line = input.readLine()) != null) {
            Matcher words = WORD.matcher(line);
            while (words.find()) {
                String lowercase = words.group().toLowerCase(Locale.ROOT);
                accept.accept(Normalizer.normalize(lowercase, Normalizer.Form.NFC));
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        if (args.length == 1 && args[0].equals("--compare")) {
            compare(input);
            return;
        }
        PrintWriter output = new PrintWriter(new BufferedWriter(
                new OutputStreamWriter(System.out, StandardCharsets.UTF_8)));
        if (args.length == 0) {
            RedBlackBST<String, Long> counts = count(input);
            for (String word : counts.keys()) {
                output.println(word + " " + counts.get(word));
            }
        } else if (args.length == 1 && args[0].equals("--treemap")) {
            TreeMap<String, Long> counts = new TreeMap<>();
            readWords(input, word -> counts.merge(word, 1L, Long::sum));
            counts.forEach((word, frequency) -> output.println(word + " " + frequency));
        } else {
            throw new IllegalArgumentException("Usage: WordFrequency [--treemap|--compare]");
        }
        output.flush();
    }

    private static void compare(BufferedReader input) throws IOException {
        List<String> words = new ArrayList<>();
        readWords(input, words::add);
        final int warmup = 3;
        final int trials = 8;
        long redBlackTime = 0;
        long treeMapTime = 0;
        int unique = 0;
        for (int run = -warmup; run < trials; run++) {
            RedBlackBST<String, Long> redBlack = new RedBlackBST<>();
            TreeMap<String, Long> treeMap = new TreeMap<>();
            long redElapsed;
            long treeElapsed;
            if (run % 2 == 0) {
                redElapsed = populateRedBlack(words, redBlack);
                treeElapsed = populateTreeMap(words, treeMap);
            } else {
                treeElapsed = populateTreeMap(words, treeMap);
                redElapsed = populateRedBlack(words, redBlack);
            }
            checkEqual(redBlack, treeMap);
            unique = treeMap.size();
            if (run >= 0) {
                redBlackTime += redElapsed;
                treeMapTime += treeElapsed;
            }
        }
        System.out.println("tokens,distinct,trials,redblack_ns,treemap_ns");
        System.out.printf(Locale.ROOT, "%d,%d,%d,%.2f,%.2f%n", words.size(), unique, trials,
                (double) redBlackTime / trials, (double) treeMapTime / trials);
    }

    private static long populateRedBlack(List<String> words, RedBlackBST<String, Long> counts) {
        long start = System.nanoTime();
        for (String word : words) {
            add(counts, word);
        }
        return System.nanoTime() - start;
    }

    private static long populateTreeMap(List<String> words, TreeMap<String, Long> counts) {
        long start = System.nanoTime();
        for (String word : words) {
            counts.merge(word, 1L, Long::sum);
        }
        return System.nanoTime() - start;
    }

    private static void checkEqual(RedBlackBST<String, Long> redBlack, TreeMap<String, Long> treeMap) {
        if (redBlack.size() != treeMap.size()) {
            throw new AssertionError("Different numbers of words");
        }
        Iterator<String> orderedKeys = redBlack.keys().iterator();
        for (String word : treeMap.keySet()) {
            if (!word.equals(orderedKeys.next()) || !treeMap.get(word).equals(redBlack.get(word))) {
                throw new AssertionError("Different results for " + word);
            }
        }
    }
}
