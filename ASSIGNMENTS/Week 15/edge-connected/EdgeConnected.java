import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EdgeConnected {
    private static class AdjEdge {
        final int to;
        final int id;

        AdjEdge(int to, int id) {
            this.to = to;
            this.id = id;
        }
    }

    private int timer;
    private int visitedCount;
    private int[] disc;
    private int[] low;
    private boolean hasBridge;
    private List<AdjEdge>[] adj;

    @SuppressWarnings("unchecked")
    public boolean isEdgeConnected(int V, int[][] edges) {
        if (V <= 1) {
            return true;
        }
        adj = (List<AdjEdge>[]) new List[V];
        for (int v = 0; v < V; v++) {
            adj[v] = new ArrayList<>();
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj[u].add(new AdjEdge(v, i));
            adj[v].add(new AdjEdge(u, i));
        }

        timer = 0;
        visitedCount = 0;
        hasBridge = false;
        disc = new int[V];
        low = new int[V];
        Arrays.fill(disc, -1);

        dfs(0, -1);
        return visitedCount == V && !hasBridge;
    }

    private void dfs(int u, int parentEdgeId) {
        disc[u] = low[u] = timer++;
        visitedCount++;
        for (AdjEdge edge : adj[u]) {
            if (edge.id == parentEdgeId) {
                continue;
            }
            int v = edge.to;
            if (disc[v] == -1) {
                dfs(v, edge.id);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u]) {
                    hasBridge = true;
                }
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }
}
