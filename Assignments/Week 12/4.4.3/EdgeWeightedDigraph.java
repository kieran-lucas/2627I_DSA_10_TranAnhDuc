import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.In;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EdgeWeightedDigraph {
    private final double[][] weights;
    private int edgeCount;

    public EdgeWeightedDigraph(int vertices) {
        if (vertices < 0) {
            throw new IllegalArgumentException("Vertex count must be nonnegative");
        }
        weights = new double[vertices][vertices];
        for (double[] row : weights) {
            Arrays.fill(row, Double.NaN);
        }
    }

    public EdgeWeightedDigraph(In input) {
        this(input.readInt());
        int edges = input.readInt();
        if (edges < 0) {
            throw new IllegalArgumentException("Edge count must be nonnegative");
        }
        for (int i = 0; i < edges; i++) {
            addEdge(new DirectedEdge(input.readInt(), input.readInt(), input.readDouble()));
        }
    }

    public int V() {
        return weights.length;
    }

    public int E() {
        return edgeCount;
    }

    public void addEdge(DirectedEdge edge) {
        int from = edge.from();
        int to = edge.to();
        validateVertex(from);
        validateVertex(to);
        if (Double.isNaN(weights[from][to])) {
            weights[from][to] = edge.weight();
            edgeCount++;
        }
    }

    public List<DirectedEdge> adj(int from) {
        validateVertex(from);
        List<DirectedEdge> result = new ArrayList<>();
        for (int to = 0; to < V(); to++) {
            if (!Double.isNaN(weights[from][to])) {
                result.add(new DirectedEdge(from, to, weights[from][to]));
            }
        }
        return result;
    }

    public Iterable<DirectedEdge> edges() {
        List<DirectedEdge> result = new ArrayList<>();
        for (int from = 0; from < V(); from++) {
            result.addAll(adj(from));
        }
        return result;
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= V()) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }
}
