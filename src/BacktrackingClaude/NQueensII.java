package BacktrackingClaude;

public class NQueensII {
    static int count;

    static void bt(int row, int n, boolean[] cols, boolean[] d1, boolean[] d2) {
        if (row == n) { count++; return; }
        for (int c = 0; c < n; c++) {
            int a = row - c + n - 1, b = row + c;
            if (cols[c] || d1[a] || d2[b]) continue;
            cols[c] = d1[a] = d2[b] = true;
            bt(row + 1, n, cols, d1, d2);
            cols[c] = d1[a] = d2[b] = false;
        }
    }

    public static void main(String[] args) {
        for (int n : new int[]{4, 8}) {
            count = 0;
            bt(0, n, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1]);
            System.out.println("n=" + n + " -> " + count);   // 2, then 92
        }
    }
}