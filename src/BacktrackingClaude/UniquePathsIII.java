package BacktrackingClaude;

public class UniquePathsIII {
    static int dfs(int[][] g, int r, int c, int left) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] == -1) return 0;
        if (g[r][c] == 2) return left == 0 ? 1 : 0;  // reached end: valid only if all cells used
        int saved = g[r][c];
        g[r][c] = -1;                                 // CHOOSE (mark visited)
        int paths = dfs(g, r + 1, c, left - 1) + dfs(g, r - 1, c, left - 1)
                + dfs(g, r, c + 1, left - 1) + dfs(g, r, c - 1, left - 1);
        g[r][c] = saved;                              // UN-CHOOSE
        return paths;
    }

    public static void main(String[] args) {
        int[][] grid = {{1, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 2, -1}};
        int open = 0, sr = 0, sc = 0;
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] != -1) open++;         // counts start, end, and empties
                if (grid[i][j] == 1) { sr = i; sc = j; }
            }
        System.out.println(dfs(grid, sr, sc, open - 1));   // 2
    }
}
