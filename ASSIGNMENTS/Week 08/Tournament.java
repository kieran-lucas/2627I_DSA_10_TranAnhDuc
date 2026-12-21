import java.util.NoSuchElementException;
import java.util.TreeMap;

public class Tournament {
    private final TreeMap<String, Integer> scores = new TreeMap<>();
    private String leader;
    private int bestScore;

    public void insert(String name, int score) {
        if (scores.putIfAbsent(name, score) != null) {
            throw new IllegalArgumentException("Duplicate player: " + name);
        }
        if (leader == null || score > bestScore) {
            leader = name;
            bestScore = score;
        }
    }

    public int getScore(String name) {
        Integer score = scores.get(name);
        if (score == null) {
            throw new NoSuchElementException("Unknown player: " + name);
        }
        return score;
    }

    public String getLead() {
        return leader;
    }
}
