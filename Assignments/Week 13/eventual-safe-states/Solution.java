import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> incoming = new ArrayList<>(n);
        for (int v = 0; v < n; v++) {
            incoming.add(new ArrayList<>());
        }

        int[] remaining = new int[n];
        ArrayDeque<Integer> terminal = new ArrayDeque<>();
        for (int v = 0; v < n; v++) {
            remaining[v] = graph[v].length;
            if (remaining[v] == 0) {
                terminal.add(v);
            }
            for (int next : graph[v]) {
                incoming.get(next).add(v);
            }
        }

        while (!terminal.isEmpty()) {
            int v = terminal.remove();
            for (int previous : incoming.get(v)) {
                if (--remaining[previous] == 0) {
                    terminal.add(previous);
                }
            }
        }

        List<Integer> safe = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            if (remaining[v] == 0) {
                safe.add(v);
            }
        }
        return safe;
    }
}
