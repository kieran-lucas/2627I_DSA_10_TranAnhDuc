import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class ConnectedCellsInGrid {
    static int countConnected(int row, int col, int[][] grid, boolean[][] visited) {
        int columns = grid[0].length;
        Queue<Integer> pending = new ArrayDeque<>();
        pending.add(row * columns + col);
        visited[row][col] = true;
        int count = 0;
        while (!pending.isEmpty()) {
            int cell = pending.remove();
            int r = cell / columns;
            int c = cell % columns;
            count++;
            for (int nextRow = Math.max(0, r - 1); nextRow <= Math.min(grid.length - 1, r + 1); nextRow++) {
                for (int nextCol = Math.max(0, c - 1); nextCol <= Math.min(columns - 1, c + 1); nextCol++) {
                    if (!visited[nextRow][nextCol] && grid[nextRow][nextCol] == 1) {
                        visited[nextRow][nextCol] = true;
                        pending.add(nextRow * columns + nextCol);
                    }
                }
            }
        }
        return count;
    }

    static int largestRegion(int[][] grid) {
        if (grid.length == 0) {
            return 0;
        }
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int largest = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == 1 && !visited[row][col]) {
                    largest = Math.max(largest, countConnected(row, col, grid, visited));
                }
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();
        int columns = input.nextInt();
        int[][] grid = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                grid[row][col] = input.nextInt();
            }
        }
        System.out.println(largestRegion(grid));
    }
}
