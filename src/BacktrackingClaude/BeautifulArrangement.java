package BacktrackingClaude;

public class BeautifulArrangement {
    static int bt(int pos, int n, boolean[] used) {
        if (pos > n) return 1;
        int count = 0;
        for (int num = 1; num <= n; num++) {
            if (used[num] || (num % pos != 0 && pos % num != 0)) continue;   // prune
            used[num] = true;
            count += bt(pos + 1, n, used);
            used[num] = false;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(bt(1, 3, new boolean[4]));    // 3
        System.out.println(bt(1, 6, new boolean[7]));    // 36
    }
}
