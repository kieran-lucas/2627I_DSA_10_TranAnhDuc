import edu.princeton.cs.algs4.DijkstraSP;
import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;

public class SecondShortestPath extends DijkstraSP {
    private final EdgeWeightedDigraph graph;
    private final int source;

    public SecondShortestPath(EdgeWeightedDigraph graph, int source) {
        super(graph, source);
        this.graph = new EdgeWeightedDigraph(graph);
        this.source = source;
    }

    /**
     * Tìm đường đi đơn tốt nhất trong các đường khác đường do pathTo trả về.
     * Hai đường phân biệt có thể cùng độ dài. Trả về null nếu không có đường thứ hai.
     */
    public Iterable<DirectedEdge> secondPathTo(int target) {
        Iterable<DirectedEdge> shortest = pathTo(target);
        if (shortest == null) {
            return null;
        }

        // Đường đi đơn khác luôn bỏ qua ít nhất một cạnh của đường đầu tiên.
        Iterable<DirectedEdge> edges = graph.edges();
        Iterable<DirectedEdge> second = null;
        double bestDistance = Double.POSITIVE_INFINITY;
        for (DirectedEdge omitted : shortest) {
            EdgeWeightedDigraph restricted = new EdgeWeightedDigraph(graph.V());
            for (DirectedEdge edge : edges) {
                if (edge != omitted) {
                    restricted.addEdge(edge);
                }
            }
            DijkstraSP candidate = new DijkstraSP(restricted, source);
            double distance = candidate.distTo(target);
            if (distance < bestDistance) {
                bestDistance = distance;
                second = candidate.pathTo(target);
            }
        }
        return second;
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: SecondShortestPath <graph-file> <source> <target>");
            return;
        }
        EdgeWeightedDigraph graph = new EdgeWeightedDigraph(new In(args[0]));
        int source = Integer.parseInt(args[1]);
        int target = Integer.parseInt(args[2]);
        SecondShortestPath paths = new SecondShortestPath(graph, source);
        Iterable<DirectedEdge> second = paths.secondPathTo(target);
        if (second == null) {
            System.out.println("No second path");
            return;
        }

        double distance = 0.0;
        for (DirectedEdge edge : second) {
            System.out.println(edge);
            distance += edge.weight();
        }
        System.out.println("Distance " + distance);
    }
}
