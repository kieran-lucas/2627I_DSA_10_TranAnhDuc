import edu.princeton.cs.algs4.IndexMinPQ;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.List;

public class PrimMST {
    private static class Graph {
        final int[] head;
        final int[] to;
        final int[] weight;
        final int[] next;
        int count;

        Graph(int n, int m) {
            head = new int[n + 1];
            Arrays.fill(head, -1);
            to = new int[2 * m];
            weight = new int[2 * m];
            next = new int[2 * m];
        }

        void addEdge(int v, int u, int cost) {
            add(v, u, cost);
            add(u, v, cost);
        }

        private void add(int v, int u, int cost) {
            to[count] = u;
            weight[count] = cost;
            next[count] = head[v];
            head[v] = count++;
        }
    }

    public static int prims(int n, List<List<Integer>> edges, int start) {
        Graph graph = new Graph(n, edges.size());
        for (List<Integer> edge : edges) {
            graph.addEdge(edge.get(0), edge.get(1), edge.get(2));
        }
        return prims(graph, start);
    }

    private static int prims(Graph graph, int start) {
        boolean[] visited = new boolean[graph.head.length];
        IndexMinPQ<Integer> pending = new IndexMinPQ<>(graph.head.length);
        pending.insert(start, 0);
        int total = 0;
        while (!pending.isEmpty()) {
            total += pending.minKey();
            int v = pending.delMin();
            visited[v] = true;
            for (int edge = graph.head[v]; edge != -1; edge = graph.next[edge]) {
                int u = graph.to[edge];
                if (visited[u]) {
                    continue;
                }
                int weight = graph.weight[edge];
                if (!pending.contains(u)) {
                    pending.insert(u, weight);
                } else if (weight < pending.keyOf(u)) {
                    pending.decreaseKey(u, weight);
                }
            }
        }
        return total;
    }

    private static int readInt(StreamTokenizer input) throws IOException {
        if (input.nextToken() != StreamTokenizer.TT_NUMBER) {
            throw new IOException("Expected an integer");
        }
        return (int) input.nval;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer input = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        int n = readInt(input);
        int m = readInt(input);
        Graph graph = new Graph(n, m);
        for (int i = 0; i < m; i++) {
            int v = readInt(input);
            int u = readInt(input);
            int weight = readInt(input);
            graph.addEdge(v, u, weight);
        }
        int start = readInt(input);
        System.out.println(prims(graph, start));
    }
}
