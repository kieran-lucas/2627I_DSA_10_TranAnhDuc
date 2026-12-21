import edu.princeton.cs.algs4.Edge;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class AdjMatrixEdgeWeightedGraph {
    private final int V;
    private int E;
    private final Edge[][] adj;

    public AdjMatrixEdgeWeightedGraph(int V) {
        if (V < 0) {
            throw new IllegalArgumentException("Number of vertices must be non-negative");
        }
        this.V = V;
        this.E = 0;
        this.adj = new Edge[V][V];
    }

    public AdjMatrixEdgeWeightedGraph(In in) {
        if (in == null) {
            throw new IllegalArgumentException("Input stream is null");
        }
        try {
            this.V = in.readInt();
            if (V < 0) {
                throw new IllegalArgumentException("Number of vertices must be non-negative");
            }
            this.adj = new Edge[V][V];
            int edgeCount = in.readInt();
            if (edgeCount < 0) {
                throw new IllegalArgumentException("Number of edges must be non-negative");
            }
            for (int i = 0; i < edgeCount; i++) {
                int v = in.readInt();
                int w = in.readInt();
                validateVertex(v);
                validateVertex(w);
                double weight = in.readDouble();
                addEdge(new Edge(v, w, weight));
            }
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("Invalid input format in AdjMatrixEdgeWeightedGraph constructor", e);
        }
    }

    public int V() {
        return V;
    }

    public int E() {
        return E;
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= V) {
            throw new IllegalArgumentException("vertex " + v + " is not between 0 and " + (V - 1));
        }
    }

    public boolean addEdge(Edge e) {
        int v = e.either();
        int w = e.other(v);
        validateVertex(v);
        validateVertex(w);
        if (adj[v][w] != null) {
            return false; // parallel edges are disallowed
        }
        adj[v][w] = e;
        adj[w][v] = e;
        E++;
        return true;
    }

    public Iterable<Edge> adj(int v) {
        validateVertex(v);
        List<Edge> list = new ArrayList<>();
        for (int w = 0; w < V; w++) {
            if (adj[v][w] != null) {
                list.add(adj[v][w]);
            }
        }
        return list;
    }

    public Iterable<Edge> edges() {
        List<Edge> list = new ArrayList<>();
        for (int v = 0; v < V; v++) {
            for (int w = v; w < V; w++) {
                if (adj[v][w] != null) {
                    list.add(adj[v][w]);
                }
            }
        }
        return list;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(V).append(" ").append(E).append("\n");
        for (int v = 0; v < V; v++) {
            sb.append(v).append(": ");
            for (Edge e : adj(v)) {
                sb.append(e).append("  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        In in = new In();
        AdjMatrixEdgeWeightedGraph g = new AdjMatrixEdgeWeightedGraph(in);
        StdOut.print(g);
    }
}
