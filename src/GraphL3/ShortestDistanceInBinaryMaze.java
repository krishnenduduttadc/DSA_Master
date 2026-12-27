package GraphL3;

import java.util.*;

public class ShortestDistanceInBinaryMaze {

    // 1 = open, 0 = blocked
    static int shortestDistance(int[][] grid, int[] src, int[] dest) {
        if (grid[src[0]][src[1]] == 0) return -1; // blocked start

        int n = grid.length, m = grid[0].length;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        Queue<int[]> q = new ArrayDeque<>();
        q.add(src);
        grid[src[0]][src[1]] = 0; // mark visited

        for (int steps = 0; !q.isEmpty(); steps++) {
            // process one whole level
            for (int size = q.size(); size > 0; size--) {
                int[] cur = q.poll();
                if (cur[0] == dest[0] && cur[1] == dest[1]) return steps;

                for (int[] d : dirs) {
                    int r = cur[0] + d[0], c = cur[1] + d[1];
                    if (r >= 0 && r < n && c >= 0 && c < m && grid[r][c] == 1) {
                        grid[r][c] = 0;
                        q.add(new int[]{r, c});
                    }
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] grid = {
                {1, 0, 1, 0, 1},
                {1, 1, 1, 1, 1},
                {0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1},
                {1, 0, 1, 0, 1}
        };
        System.out.println(shortestDistance(grid, new int[]{0, 0}, new int[]{4, 4})); // 8
    }
}