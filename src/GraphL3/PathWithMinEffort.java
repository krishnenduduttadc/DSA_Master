package GraphL3;

import java.util.*;

public class PathWithMinEffort {

    static int minimumEffort(int[][] heights) {
        int n = heights.length, m = heights[0].length;
        int[][] effort = new int[n][m];
        for (int[] row : effort) Arrays.fill(row, Integer.MAX_VALUE);
        effort[0][0] = 0;

        // {row, col, effort}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.add(new int[]{0, 0, 0});

        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int r = cur[0], c = cur[1], e = cur[2];

            if (r == n - 1 && c == m - 1) return e;
            if (e > effort[r][c]) continue; // outdated entry

            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;

                // max step so far, not the sum
                int next = Math.max(e, Math.abs(heights[r][c] - heights[nr][nc]));
                if (next < effort[nr][nc]) {
                    effort[nr][nc] = next;
                    pq.add(new int[]{nr, nc, next});
                }
            }
        }
        return 0; // never reached: the target is always reachable
    }

    public static void main(String[] args) {
        int[][] heights = {
                {1, 2, 2},
                {3, 8, 2},
                {5, 3, 5}
        };
        System.out.println(minimumEffort(heights)); // 2
    }
}