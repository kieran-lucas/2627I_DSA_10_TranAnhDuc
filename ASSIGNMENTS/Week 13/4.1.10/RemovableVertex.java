import edu.princeton.cs.algs4.Graph;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class RemovableVertex {
    public static int find(Graph graph) {
        if (graph.V() == 0) {
            throw new IllegalArgumentException("Graph must contain a vertex");
        }
        boolean[] visited = new boolean[graph.V()];
        Deque<Iterator<Integer>> path = new ArrayDeque<>();
        path.push(graph.adj(0).iterator());
        visited[0] = true;
        int seen = 1;
        int last = 0;

        while (!path.isEmpty()) {
            Iterator<Integer> neighbors = path.peek();
            if (!neighbors.hasNext()) {
                path.pop();
                continue;
            }
            int next = neighbors.next();
            if (!visited[next]) {
                visited[next] = true;
                seen++;
                last = next;
                path.push(graph.adj(next).iterator());
            }
        }
        if (seen != graph.V()) {
            throw new IllegalArgumentException("Graph must be connected");
        }
        return last;
    }
}
