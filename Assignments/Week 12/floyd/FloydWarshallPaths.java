import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FloydWarshallPaths {
    private final double[][] distances;
    private final int[][] next;

    public FloydWarshallPaths(int vertices, Iterable<DirectedEdge> edges) {
        if (vertices < 0) {
            throw new IllegalArgumentException("Vertex count must be nonnegative");
        }
        distances = new double[vertices][vertices];
        next = new int[vertices][vertices];
        for (int vertex = 0; vertex < vertices; vertex++) {
            Arrays.fill(distances[vertex], Double.POSITIVE_INFINITY);
            Arrays.fill(next[vertex], -1);
            distances[vertex][vertex] = 0.0;
            next[vertex][vertex] = vertex;
        }

        for (DirectedEdge edge : edges) {
            int from = edge.from();
            int to = edge.to();
            validateVertex(from);
            validateVertex(to);
            if (!Double.isFinite(edge.weight())) {
                throw new IllegalArgumentException("Edge weights must be finite");
            }
            if (edge.weight() < distances[from][to]) {
                distances[from][to] = edge.weight();
                next[from][to] = to;
            }
        }
        computeDistances();
        markNegativeCycles();
    }

    private void computeDistances() {
        for (int via = 0; via < distances.length; via++) {
            for (int from = 0; from < distances.length; from++) {
                if (next[from][via] < 0) {
                    continue;
                }
                for (int to = 0; to < distances.length; to++) {
                    double throughVia = distances[from][via] + distances[via][to];
                    if (throughVia < distances[from][to]) {
                        distances[from][to] = throughVia;
                        next[from][to] = next[from][via];
                    }
                }
            }
        }
    }

    private void markNegativeCycles() {
        for (int via = 0; via < distances.length; via++) {
            if (distances[via][via] >= 0.0) {
                continue;
            }
            for (int from = 0; from < distances.length; from++) {
                if (next[from][via] < 0) {
                    continue;
                }
                for (int to = 0; to < distances.length; to++) {
                    if (next[via][to] >= 0) {
                        distances[from][to] = Double.NEGATIVE_INFINITY;
                    }
                }
            }
        }
    }

    /** Trả về +∞ nếu không đến được đích, hoặc −∞ nếu đường đi qua được chu trình âm. */
    public double dist(int source, int target) {
        validateVertex(source);
        validateVertex(target);
        return distances[source][target];
    }

    /**
     * Trả về các đỉnh theo thứ tự đi qua, hoặc danh sách rỗng nếu không có đường.
     * @throws IllegalStateException nếu có thể đi qua chu trình âm rồi đến đích
     */
    public List<Integer> path(int source, int target) {
        double distance = dist(source, target);
        if (distance == Double.NEGATIVE_INFINITY) {
            throw new IllegalStateException("Negative cycle on a route to the target");
        }
        if (next[source][target] < 0) {
            return List.of();
        }

        List<Integer> route = new ArrayList<>();
        int vertex = source;
        route.add(vertex);
        while (vertex != target) {
            vertex = next[vertex][target];
            route.add(vertex);
        }
        return route;
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= distances.length) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: FloydWarshallPaths <graph-file> <source> <target>");
            return;
        }
        EdgeWeightedDigraph graph = new EdgeWeightedDigraph(new In(args[0]));
        int source = Integer.parseInt(args[1]);
        int target = Integer.parseInt(args[2]);
        FloydWarshallPaths paths = new FloydWarshallPaths(graph.V(), graph.edges());

        double distance = paths.dist(source, target);
        System.out.println("Distance " + distance);
        if (distance == Double.NEGATIVE_INFINITY) {
            System.out.println("A negative cycle is reachable on a route to the target.");
        } else {
            System.out.println("Path " + paths.path(source, target));
        }
    }
}
