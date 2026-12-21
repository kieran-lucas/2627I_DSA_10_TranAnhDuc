import java.util.ArrayList;
import java.util.List;

public class Solution {
    public boolean isCyclic(int vertices, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>(vertices);
        for (int v = 0; v < vertices; v++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
        }
        return isCyclic(graph);
    }

    public boolean isCyclic(List<? extends List<Integer>> graph) {
        int vertices = graph.size();
        final byte active = 1;
        final byte finished = 2;
        byte[] state = new byte[vertices];
        int[] nextEdge = new int[vertices];
        int[] stack = new int[vertices];
        for (int root = 0; root < vertices; root++) {
            if (state[root] != 0) {
                continue;
            }
            int size = 1;
            stack[0] = root;
            state[root] = active;
            while (size > 0) {
                int u = stack[size - 1];
                List<Integer> neighbors = graph.get(u);
                if (nextEdge[u] == neighbors.size()) {
                    state[u] = finished;
                    size--;
                    continue;
                }

                int v = neighbors.get(nextEdge[u]++);
                if (state[v] == active) {
                    return true;
                }
                if (state[v] == 0) {
                    state[v] = active;
                    stack[size++] = v;
                }
            }
        }
        return false;
    }
}
