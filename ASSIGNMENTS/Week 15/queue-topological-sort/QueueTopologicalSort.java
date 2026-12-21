import edu.princeton.cs.algs4.Digraph;
import java.util.ArrayDeque;
import java.util.Queue;

public class QueueTopologicalSort {
    public static int[] sort(Digraph graph) {
        int[] indegree = new int[graph.V()];
        Queue<Integer> pending = new ArrayDeque<>();
        for (int v = 0; v < graph.V(); v++) {
            indegree[v] = graph.indegree(v);
            if (indegree[v] == 0) {
                pending.add(v);
            }
        }

        int[] order = new int[graph.V()];
        int count = 0;
        while (!pending.isEmpty()) {
            int v = pending.remove();
            order[count++] = v;
            for (int u : graph.adj(v)) {
                if (--indegree[u] == 0) {
                    pending.add(u);
                }
            }
        }
        if (count != graph.V()) {
            return null;
        }
        return order;
    }
}
