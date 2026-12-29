package RecursionAndBacktrackingL2;

public class NqueensCombinations2dAs1dQueenChooses {
    // left, up-left, up, up-right: directions that reach earlier cells
    static final int[][] DIRS = {{0, -1}, {-1, -1}, {-1, 0}, {-1, 1}};

    static boolean isSafe(boolean[][] chess, int row, int col) {
        for (int[] d : DIRS) {
            int r = row + d[0];
            int c = col + d[1];

            while (r >= 0 && c >= 0 && c < chess.length) {
                if (chess[r][c]) return false;
                r += d[0];
                c += d[1];
            }
        }
        return true;
    }

    static void nqueens(int placed, int total, boolean[][] chess, int start) {
        if (placed == total) {
            for (boolean[] row : chess) {
                for (boolean queen : row) System.out.print(queen ? "q\t" : "-\t");
                System.out.println();
            }
            System.out.println();
            return;
        }

        int n = chess.length;
        for (int cell = start; cell < n * n; cell++) {
            int row = cell / n, col = cell % n;
            if (!isSafe(chess, row, col)) continue;

            chess[row][col] = true;                           // choose
            nqueens(placed + 1, total, chess, cell + 1);      // explore
            chess[row][col] = false;                          // un-choose
        }
    }

    public static void main(String[] args) {
        int n = 4;
        nqueens(0, n, new boolean[n][n], 0);
    }
}