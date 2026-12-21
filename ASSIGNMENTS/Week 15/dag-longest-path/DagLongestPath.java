import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.Topological;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class DagLongestPath {
    private final double[] distTo;
    private final DirectedEdge[] edgeTo;

    public DagLongestPath(EdgeWeightedDigraph graph, int source) {
        int V = graph.V();
        if (source < 0 || source >= V) {
            throw new IllegalArgumentException("Source vertex out of range: " + source);
        }

        // Negate all edge weights to reduce longest path to shortest path on a DAG.
        EdgeWeightedDigraph negated = new EdgeWeightedDigraph(V);
        for (DirectedEdge e : graph.edges()) {
            negated.addEdge(new DirectedEdge(e.from(), e.to(), -e.weight()));
        }

        Topological topo = new Topological(negated);
        if (!topo.hasOrder()) {
            throw new IllegalArgumentException("Graph is not acyclic");
        }

        distTo = new double[V];
        edgeTo = new DirectedEdge[V];
        Arrays.fill(distTo, Double.POSITIVE_INFINITY);
        distTo[source] = 0.0;

        for (int v : topo.order()) {
            if (distTo[v] == Double.POSITIVE_INFINITY) {
                continue;
            }
            for (DirectedEdge e : negated.adj(v)) {
                int w = e.to();
                if (distTo[w] > distTo[v] + e.weight()) {
                    distTo[w] = distTo[v] + e.weight();
                    edgeTo[w] = new DirectedEdge(e.from(), e.to(), -e.weight());
                }
            }
        }
    }

    public boolean hasPathTo(int v) {
        return distTo[v] < Double.POSITIVE_INFINITY;
    }

    public double distTo(int v) {
        if (!hasPathTo(v)) {
            return Double.NEGATIVE_INFINITY;
        }
        return distTo[v] == 0.0 ? 0.0 : -distTo[v];
    }

    public Iterable<DirectedEdge> pathTo(int v) {
        if (!hasPathTo(v)) {
            return null;
        }
        Deque<DirectedEdge> path = new ArrayDeque<>();
        for (DirectedEdge e = edgeTo[v]; e != null; e = edgeTo[e.from()]) {
            path.push(e);
        }
        return path;
    }
}
