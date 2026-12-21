import edu.princeton.cs.algs4.In;

public class Graph extends edu.princeton.cs.algs4.Graph {
    public Graph(int vertices) {
        super(vertices);
    }

    public Graph(In input) {
        super(input);
    }

    public boolean hasEdge(int from, int to) {
        if (to < 0 || to >= V()) {
            throw new IllegalArgumentException("Invalid vertex: " + to);
        }
        for (int neighbor : adj(from)) {
            if (neighbor == to) {
                return true;
            }
        }
        return false;
    }
}
