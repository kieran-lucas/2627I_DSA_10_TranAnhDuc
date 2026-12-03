import edu.princeton.cs.algs4.Digraph;
import java.util.Arrays;

public class TopologicalOrder {
    public static boolean isTopologicalOrder(Digraph graph, int[] order) {
        if (order.length != graph.V()) {
            return false;
        }
        int[] position = new int[graph.V()];
        Arrays.fill(position, -1);
        for (int i = 0; i < order.length; i++) {
            int vertex = order[i];
            if (vertex < 0 || vertex >= graph.V() || position[vertex] != -1) {
                return false;
            }
            position[vertex] = i;
        }

        for (int from = 0; from < graph.V(); from++) {
            for (int to : graph.adj(from)) {
                if (position[from] >= position[to]) {
                    return false;
                }
            }
        }
        return true;
    }
}
