import edu.princeton.cs.algs4.RedBlackBST;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordFrequency {
    private static final Pattern WORD = Pattern.compile("\\p{L}[\\p{L}\\p{M}]*");

    static RedBlackBST<String, Long> count(BufferedReader input) throws IOException {
        RedBlackBST<String, Long> counts = new RedBlackBST<>();
        readWords(input, word -> {
            Long frequency = counts.get(word);
            counts.put(word, frequency == null ? 1L : frequency + 1L);
        });
        return counts;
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
        RedBlackBST<String, Long> counts = count(input);
        PrintWriter output = new PrintWriter(new BufferedWriter(
                new OutputStreamWriter(System.out, StandardCharsets.UTF_8)));
        for (String word : counts.keys()) {
            output.println(word + " " + counts.get(word));
        }
        output.flush();
    }
}
