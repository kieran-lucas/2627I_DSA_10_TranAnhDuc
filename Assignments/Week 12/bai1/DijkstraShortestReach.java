import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class DijkstraShortestReach {
    private static class Edge {
        final int to;
        final int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    private static class Visit {
        final int vertex;
        final long distance;

        Visit(int vertex, long distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    private static long[] shortestReach(List<List<Edge>> graph, int start) {
        long[] distances = new long[graph.size()];
        Arrays.fill(distances, Long.MAX_VALUE);
        distances[start] = 0;

        PriorityQueue<Visit> pending = new PriorityQueue<>(Comparator.comparingLong(v -> v.distance));
        pending.add(new Visit(start, 0));
        while (!pending.isEmpty()) {
            Visit current = pending.remove();
            if (current.distance != distances[current.vertex]) {
                continue;
            }
            for (Edge edge : graph.get(current.vertex)) {
                long distance = current.distance + edge.weight;
                if (distance < distances[edge.to]) {
                    distances[edge.to] = distance;
                    pending.add(new Visit(edge.to, distance));
                }
            }
        }
        return distances;
    }

    private static int readInt(StreamTokenizer input) throws IOException {
        if (input.nextToken() != StreamTokenizer.TT_NUMBER) {
            throw new IOException("Expected an integer");
        }
        return (int) input.nval;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer input = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter output = new PrintWriter(System.out);
        int queries = readInt(input);
        for (int query = 0; query < queries; query++) {
            int vertices = readInt(input);
            int edges = readInt(input);
            List<List<Edge>> graph = new ArrayList<>(vertices + 1);
            for (int vertex = 0; vertex <= vertices; vertex++) {
                graph.add(new ArrayList<>());
            }
            for (int i = 0; i < edges; i++) {
                int from = readInt(input);
                int to = readInt(input);
                int weight = readInt(input);
                graph.get(from).add(new Edge(to, weight));
                graph.get(to).add(new Edge(from, weight));
            }

            int start = readInt(input);
            long[] distances = shortestReach(graph, start);
            StringBuilder line = new StringBuilder();
            for (int vertex = 1; vertex <= vertices; vertex++) {
                if (vertex != start) {
                    if (line.length() > 0) {
                        line.append(' ');
                    }
                    line.append(distances[vertex] == Long.MAX_VALUE ? -1 : distances[vertex]);
                }
            }
            output.println(line);
        }
        output.flush();
    }
}
