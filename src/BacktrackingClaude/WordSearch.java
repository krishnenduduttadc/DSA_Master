package BacktrackingClaude;

public class WordSearch {
    static boolean dfs(char[][] g, String w, int r, int c, int idx) {
        if (idx == w.length()) return true;
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != w.charAt(idx))
            return false;

        char saved = g[r][c];
        g[r][c] = '#';                                           // CHOOSE (mark visited)
        boolean found = dfs(g, w, r + 1, c, idx + 1) || dfs(g, w, r - 1, c, idx + 1)
                || dfs(g, w, r, c + 1, idx + 1) || dfs(g, w, r, c - 1, idx + 1);
        g[r][c] = saved;                                         // UN-CHOOSE
        return found;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        String word = "ABCCED";
        boolean ok = false;
        for (int i = 0; i < board.length && !ok; i++)
            for (int j = 0; j < board[0].length && !ok; j++)
                ok = dfs(board, word, i, j, 0);
        System.out.println(ok);   // true
    }
}
