package BacktrackingClaude;

import java.util.*;

public class NQueens {
    static int n;
    static int[] queenCol;                // queenCol[r] = column of queen in row r
    static boolean[] cols, diag1, diag2;
    static List<List<String>> result = new ArrayList<>();

    static void backtrack(int row) {
        if (row == n) {                   // all rows filled
            result.add(buildBoard());
            return;
        }
        for (int c = 0; c < n; c++) {
            int d1 = row - c + n - 1;
            int d2 = row + c;
            if (cols[c] || diag1[d1] || diag2[d2]) continue;   // PRUNE: attacked

            cols[c] = diag1[d1] = diag2[d2] = true;            // CHOOSE
            queenCol[row] = c;
            backtrack(row + 1);                                // EXPLORE
            cols[c] = diag1[d1] = diag2[d2] = false;           // UN-CHOOSE
        }
    }

    static List<String> buildBoard() {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] line = new char[n];
            Arrays.fill(line, '.');
            line[queenCol[r]] = 'Q';
            board.add(new String(line));
        }
        return board;
    }

    public static void main(String[] args) {
        n = 4;
        queenCol = new int[n];
        cols = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];
        backtrack(0);
        for (List<String> sol : result) {
            sol.forEach(System.out::println);
            System.out.println();
        }
    }
}
