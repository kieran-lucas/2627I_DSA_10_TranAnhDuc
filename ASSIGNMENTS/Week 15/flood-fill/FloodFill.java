import java.util.ArrayDeque;
import java.util.Queue;

public class FloodFill {
    public static int[][] floodFill(int[][] image, int row, int col, int color) {
        if (image.length == 0 || image[0].length == 0) {
            return image;
        }
        int oldColor = image[row][col];
        if (oldColor == color) {
            return image;
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        Queue<int[]> pending = new ArrayDeque<>();
        image[row][col] = color;
        pending.add(new int[]{row, col});
        while (!pending.isEmpty()) {
            int[] pixel = pending.remove();
            for (int i = 0; i < dr.length; i++) {
                int r = pixel[0] + dr[i];
                int c = pixel[1] + dc[i];
                if (r >= 0 && r < image.length && c >= 0 && c < image[0].length
                        && image[r][c] == oldColor) {
                    image[r][c] = color;
                    pending.add(new int[]{r, c});
                }
            }
        }
        return image;
    }
}
