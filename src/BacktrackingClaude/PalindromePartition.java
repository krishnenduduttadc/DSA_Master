package BacktrackingClaude;

import java.util.*;

public class PalindromePartition {
    static boolean isPal(String s, int l, int r) {
        while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
        return true;
    }

    static void bt(String s, int start, List<String> path, List<List<String>> res) {
        if (start == s.length()) { res.add(new ArrayList<>(path)); return; }
        for (int end = start; end < s.length(); end++) {
            if (!isPal(s, start, end)) continue;                 // prune
            path.add(s.substring(start, end + 1));
            bt(s, end + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<List<String>> res = new ArrayList<>();
        bt("aab", 0, new ArrayList<>(), res);
        System.out.println(res);
        // [[a, a, b], [aa, b]]
    }
}
