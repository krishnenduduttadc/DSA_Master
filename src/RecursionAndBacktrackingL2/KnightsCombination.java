package RecursionAndBacktrackingL2;

public class KnightsCombination {
    // moves that point to earlier cells in row-major order
    static final int[][] MOVES = {{-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}};

    static boolean isSafe(boolean[][] chess, int row, int col) {
        for (int[] m : MOVES) {
            int r = row + m[0];
            int c = col + m[1];
            if (r >= 0 && c >= 0 && c < chess.length && chess[r][c]) return false;
        }
        return true;
    }

    static void nknights(int placed, int total, boolean[][] chess, int start) {
        if (placed == total) {
            print(chess);
            return;
        }

        int n = chess.length;
        for (int cell = start; cell < n * n; cell++) {
            int row = cell / n;
            int col = cell % n;
            if (!isSafe(chess, row, col)) continue;

            chess[row][col] = true;                            // choose
            nknights(placed + 1, total, chess, cell + 1);      // explore
            chess[row][col] = false;                           // un-choose
        }
    }

    static void print(boolean[][] chess) {
        for (boolean[] row : chess) {
            for (boolean knight : row) {
                System.out.print(knight ? "k\t" : "-\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n = 4;
        nknights(0, n, new boolean[n][n], 0);
    }
}