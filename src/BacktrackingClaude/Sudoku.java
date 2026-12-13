package BacktrackingClaude;

public class Sudoku {
    static boolean solve(char[][] b) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (b[r][c] != '.') continue;           // find the next empty cell

                for (char d = '1'; d <= '9'; d++) {
                    if (isValid(b, r, c, d)) {
                        b[r][c] = d;                    // CHOOSE
                        if (solve(b)) return true;      // EXPLORE: solution found, bubble up
                        b[r][c] = '.';                  // UN-CHOOSE
                    }
                }
                return false;    // no digit fits here: dead end, tell the caller to backtrack
            }
        }
        return true;             // no empty cells left: solved
    }

    static boolean isValid(char[][] b, int r, int c, char d) {
        for (int i = 0; i < 9; i++) {
            if (b[r][i] == d) return false;             // row
            if (b[i][c] == d) return false;             // column
            int br = 3 * (r / 3) + i / 3;               // 3x3 box
            int bc = 3 * (c / 3) + i % 3;
            if (b[br][bc] == d) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String[] puzzle = {
                "53..7....", "6..195...", ".98....6.",
                "8...6...3", "4..8.3..1", "7...2...6",
                ".6....28.", "...419..5", "....8..79"
        };
        char[][] board = new char[9][];
        for (int i = 0; i < 9; i++) board[i] = puzzle[i].toCharArray();

        if (solve(board)) {
            for (char[] row : board) System.out.println(new String(row));
        }
    }
}
