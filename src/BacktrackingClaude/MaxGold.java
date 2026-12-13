package BacktrackingClaude;

public class MaxGold {
    static int dfs(int[][] g, int r, int c) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] == 0) return 0;
        int saved = g[r][c];
        g[r][c] = 0;                                  // CHOOSE (mark visited)
        int best = Math.max(Math.max(dfs(g, r + 1, c), dfs(g, r - 1, c)),
                Math.max(dfs(g, r, c + 1), dfs(g, r, c - 1)));
        g[r][c] = saved;                              // UN-CHOOSE
        return saved + best;
    }

    public static void main(String[] args) {
        int[][] grid = {{0, 6, 0}, {5, 8, 7}, {0, 9, 0}};
        int ans = 0;
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                ans = Math.max(ans, dfs(grid, i, j));
        System.out.println(ans);   // 24  (9 -> 8 -> 7)
    }
}
