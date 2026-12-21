import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class KruskalMST {
    private static class Edge {
        final int from;
        final int to;
        final int weight;

        Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public static int kruskals(int gNodes, List<Integer> gFrom, List<Integer> gTo, List<Integer> gWeight) {
        Edge[] edges = new Edge[gWeight.size()];
        Iterator<Integer> from = gFrom.iterator();
        Iterator<Integer> to = gTo.iterator();
        int i = 0;
        for (int weight : gWeight) {
            edges[i++] = new Edge(from.next(), to.next(), weight);
        }
        return kruskals(gNodes, edges);
    }

    private static int kruskals(int n, Edge[] edges) {
        Arrays.sort(edges, Comparator.comparingInt((Edge edge) -> edge.weight)
                .thenComparingLong(edge -> (long) edge.from + edge.to + edge.weight));
        int[] parent = new int[n + 1];
        int[] size = new int[n + 1];
        for (int v = 1; v <= n; v++) {
            parent[v] = v;
            size[v] = 1;
        }

        int total = 0;
        int count = 0;
        for (Edge edge : edges) {
            int v = find(parent, edge.from);
            int u = find(parent, edge.to);
            if (v == u) {
                continue;
            }
            if (size[v] < size[u]) {
                int swap = v;
                v = u;
                u = swap;
            }
            parent[u] = v;
            size[v] += size[u];
            total += edge.weight;
            if (++count == n - 1) {
                break;
            }
        }
        return total;
    }

    private static int find(int[] parent, int v) {
        while (parent[v] != v) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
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
        Edge[] edges = new Edge[m];
        for (int i = 0; i < m; i++) {
            int from = readInt(input);
            int to = readInt(input);
            int weight = readInt(input);
            edges[i] = new Edge(from, to, weight);
        }
        System.out.println(kruskals(n, edges));
    }
}
