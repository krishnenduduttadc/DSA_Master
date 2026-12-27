package GraphL3;

import java.util.*;

public class FloodFill {

    static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image[sr][sc] != color) {
            dfs(image, sr, sc, image[sr][sc], color);
        }
        return image;
    }

    static void dfs(int[][] image, int r, int c, int oldColor, int color) {
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length
                || image[r][c] != oldColor) return;

        image[r][c] = color; // this also marks it visited
        dfs(image, r - 1, c, oldColor, color);
        dfs(image, r + 1, c, oldColor, color);
        dfs(image, r, c - 1, oldColor, color);
        dfs(image, r, c + 1, oldColor, color);
    }

    public static void main(String[] args) {
        int[][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };

        for (int[] row : floodFill(image, 1, 1, 2)) {
            System.out.println(Arrays.toString(row));
        }
        // [2, 2, 2]
        // [2, 2, 0]
        // [2, 0, 1]
    }
}