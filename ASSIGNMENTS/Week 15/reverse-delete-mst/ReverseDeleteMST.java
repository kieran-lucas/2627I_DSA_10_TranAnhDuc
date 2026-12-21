import edu.princeton.cs.algs4.Edge;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;

public class ReverseDeleteMST {
    private static class AdjEdge {
        final int to;
        final int id;

        AdjEdge(int to, int id) {
            this.to = to;
            this.id = id;
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Edge> mst(int V, List<Edge> inputEdges) {
        List<Edge> edges = new ArrayList<>(inputEdges);
        edges.sort(Comparator.comparingDouble(Edge::weight).reversed());

        List<AdjEdge>[] adj = (List<AdjEdge>[]) new List[V];
        for (int v = 0; v < V; v++) {
            adj[v] = new ArrayList<>();
        }
        boolean[] active = new boolean[edges.size()];
        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);
            int u = e.either();
            int v = e.other(u);
            adj[u].add(new AdjEdge(v, i));
            adj[v].add(new AdjEdge(u, i));
            active[i] = true;
        }

        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);
            int u = e.either();
            int v = e.other(u);
            active[i] = false;
            if (!isConnected(adj, active, V, u, v)) {
                active[i] = true;
            }
        }

        List<Edge> result = new ArrayList<>();
        for (int i = 0; i < edges.size(); i++) {
            if (active[i]) {
                result.add(edges.get(i));
            }
        }
        return result;
    }

    public static double totalWeight(List<Edge> edges) {
        double sum = 0.0;
        for (Edge e : edges) {
            sum += e.weight();
        }
        return sum;
    }

    private static boolean isConnected(List<AdjEdge>[] adj, boolean[] active, int V, int src, int dst) {
        if (src == dst) {
            return true;
        }
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new ArrayDeque<>();
        visited[src] = true;
        queue.add(src);
        while (!queue.isEmpty()) {
            int u = queue.remove();
            for (AdjEdge edge : adj[u]) {
                if (!active[edge.id] || visited[edge.to]) {
                    continue;
                }
                if (edge.to == dst) {
                    return true;
                }
                visited[edge.to] = true;
                queue.add(edge.to);
            }
        }
        return false;
    }
}
