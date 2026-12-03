import edu.princeton.cs.algs4.Graph;
import java.util.ArrayDeque;
import java.util.Arrays;

public class BreadthFirstPaths {
    private final int[] distance;
    private final int[] previous;
    private final int source;

    public BreadthFirstPaths(Graph graph, int source) {
        distance = new int[graph.V()];
        previous = new int[graph.V()];
        checkVertex(source);
        this.source = source;
        Arrays.fill(distance, Integer.MAX_VALUE);

        ArrayDeque<Integer> pending = new ArrayDeque<>();
        pending.add(source);
        distance[source] = 0;
        while (!pending.isEmpty()) {
            int vertex = pending.remove();
            for (int next : graph.adj(vertex)) {
                if (distance[next] == Integer.MAX_VALUE) {
                    previous[next] = vertex;
                    distance[next] = distance[vertex] + 1;
                    pending.add(next);
                }
            }
        }
    }

    public boolean hasPathTo(int vertex) {
        return distTo(vertex) != Integer.MAX_VALUE;
    }

    public int distTo(int vertex) {
        checkVertex(vertex);
        return distance[vertex];
    }

    public Iterable<Integer> pathTo(int vertex) {
        if (!hasPathTo(vertex)) {
            return null;
        }
        ArrayDeque<Integer> path = new ArrayDeque<>();
        for (int step = vertex; step != source; step = previous[step]) {
            path.push(step);
        }
        path.push(source);
        return path;
    }

    private void checkVertex(int vertex) {
        if (vertex < 0 || vertex >= distance.length) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }
}
