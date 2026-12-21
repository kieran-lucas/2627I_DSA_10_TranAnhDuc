import edu.princeton.cs.algs4.Digraph;
import java.util.ArrayDeque;
import java.util.Queue;

public class DagHamiltonianPath {
    public static boolean hasHamiltonianPath(Digraph graph) {
        int V = graph.V();
        if (V == 0) {
            return true;
        }
        int[] order = topologicalSort(graph);
        if (order == null) {
            return false; // graph contains a cycle, not a DAG
        }
        for (int i = 0; i < V - 1; i++) {
            if (!hasEdge(graph, order[i], order[i + 1])) {
                return false;
            }
        }
        return true;
    }

    public static boolean hasUniqueTopologicalOrder(Digraph graph) {
        return hasHamiltonianPath(graph);
    }

    private static int[] topologicalSort(Digraph graph) {
        int V = graph.V();
        int[] indegree = new int[V];
        Queue<Integer> queue = new ArrayDeque<>();
        for (int v = 0; v < V; v++) {
            indegree[v] = graph.indegree(v);
            if (indegree[v] == 0) {
                queue.add(v);
            }
        }
        int[] order = new int[V];
        int count = 0;
        while (!queue.isEmpty()) {
            int v = queue.remove();
            order[count++] = v;
            for (int w : graph.adj(v)) {
                if (--indegree[w] == 0) {
                    queue.add(w);
                }
            }
        }
        return count == V ? order : null;
    }

    private static boolean hasEdge(Digraph graph, int u, int v) {
        for (int w : graph.adj(u)) {
            if (w == v) {
                return true;
            }
        }
        return false;
    }
}
