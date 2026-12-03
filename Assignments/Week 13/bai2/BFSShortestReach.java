import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class BFSShortestReach {
    static int[] findShortestReach(List<List<Integer>> graph, int start) {
        int[] distances = new int[graph.size()];
        Arrays.fill(distances, -1);
        distances[start] = 0;
        Queue<Integer> pending = new ArrayDeque<>();
        pending.add(start);
        while (!pending.isEmpty()) {
            int vertex = pending.remove();
            for (int next : graph.get(vertex)) {
                if (distances[next] == -1) {
                    distances[next] = distances[vertex] + 6;
                    pending.add(next);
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
            List<List<Integer>> graph = new ArrayList<>(vertices + 1);
            for (int vertex = 0; vertex <= vertices; vertex++) {
                graph.add(new ArrayList<>());
            }
            for (int i = 0; i < edges; i++) {
                int from = readInt(input);
                int to = readInt(input);
                graph.get(from).add(to);
                graph.get(to).add(from);
            }

            int start = readInt(input);
            int[] distances = findShortestReach(graph, start);
            StringBuilder line = new StringBuilder();
            for (int vertex = 1; vertex <= vertices; vertex++) {
                if (vertex != start) {
                    if (line.length() > 0) {
                        line.append(' ');
                    }
                    line.append(distances[vertex]);
                }
            }
            output.println(line);
        }
        output.flush();
    }
}
