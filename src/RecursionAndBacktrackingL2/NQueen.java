package RecursionAndBacktrackingL2;

public class NQueen {
    public static void main(String[] args) {
        int n = 4;
        solve(0, n, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1], "");
    }

    static void solve(int row, int n, boolean[] cols, boolean[] diag,
                      boolean[] antiDiag, String asf) {
        if (row == n) {
            System.out.println(asf + ".");
            return;
        }

        for (int col = 0; col < n; col++) {
            int d = row - col + n - 1;    // same along top-left to bottom-right
            int a = row + col;            // same along top-right to bottom-left
            if (cols[col] || diag[d] || antiDiag[a]) continue;

            cols[col] = diag[d] = antiDiag[a] = true;       // choose
            solve(row + 1, n, cols, diag, antiDiag, asf + row + "-" + col + ", ");
            cols[col] = diag[d] = antiDiag[a] = false;      // un-choose
        }
    }
}