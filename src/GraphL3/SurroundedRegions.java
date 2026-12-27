package GraphL3;

public class SurroundedRegions {

    static void fill(char[][] board) {
        int n = board.length, m = board[0].length;

        // 1. mark every 'O' connected to the border as safe
        for (int r = 0; r < n; r++) {
            dfs(board, r, 0);
            dfs(board, r, m - 1);
        }
        for (int c = 0; c < m; c++) {
            dfs(board, 0, c);
            dfs(board, n - 1, c);
        }

        // 2. restore safe cells, capture the rest
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                board[r][c] = board[r][c] == '#' ? 'O' : 'X';
            }
        }
    }

    static void dfs(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                || board[r][c] != 'O') return;

        board[r][c] = '#';
        dfs(board, r - 1, c);
        dfs(board, r + 1, c);
        dfs(board, r, c - 1);
        dfs(board, r, c + 1);
    }

    public static void main(String[] args) {
        char[][] board = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'O', 'X', 'X'},
                {'X', 'X', 'O', 'O'}
        };

        fill(board);
        for (char[] row : board) System.out.println(row);
        // XXXX
        // XXXX
        // XXXX
        // XXXX
        // XXOO
    }
}