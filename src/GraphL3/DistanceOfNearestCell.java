package GraphL3;

import java.util.*;

public class DistanceOfNearestCell {

    static int[][] nearest(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        int[][] dist = new int[n][m];
        Queue<int[]> q = new ArrayDeque<>(); // {row, col}

        // all 1s are starting points at distance 0
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) q.add(new int[]{i, j});
                else dist[i][j] = -1; // not visited
            }
        }

        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int[] d : dirs) {
                int r = cur[0] + d[0], c = cur[1] + d[1];
                if (r >= 0 && r < n && c >= 0 && c < m && dist[r][c] == -1) {
                    dist[r][c] = dist[cur[0]][cur[1]] + 1;
                    q.add(new int[]{r, c});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] grid = {
                {0, 1, 1, 0},
                {1, 1, 0, 0},
                {0, 0, 1, 1}
        };

        for (int[] row : nearest(grid)) {
            System.out.println(Arrays.toString(row));
        }
        // [1, 0, 0, 1]
        // [0, 0, 1, 1]
        // [1, 1, 0, 0]
    }
}