import edu.princeton.cs.algs4.DijkstraSP;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;

public class DirectedGraphDiameter {
    /** Lấy khoảng cách ngắn nhất lớn nhất trong các cặp đỉnh nối được với nhau. */
    public static double diameter(EdgeWeightedDigraph graph) {
        double diameter = 0.0;
        for (int source = 0; source < graph.V(); source++) {
            DijkstraSP shortest = new DijkstraSP(graph, source);
            for (int target = 0; target < graph.V(); target++) {
                double distance = shortest.distTo(target);
                if (Double.isFinite(distance)) {
                    diameter = Math.max(diameter, distance);
                }
            }
        }
        return diameter;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: DirectedGraphDiameter <graph-file>");
            return;
        }
        EdgeWeightedDigraph graph = new EdgeWeightedDigraph(new In(args[0]));
        System.out.println("Diameter " + diameter(graph));
    }
}
