package BacktrackingClaude;

import java.util.*;

public class WordBreakII {
    static void bt(String s, int start, Set<String> dict, List<String> path, List<String> res) {
        if (start == s.length()) { res.add(String.join(" ", path)); return; }
        for (int end = start + 1; end <= s.length(); end++) {
            String w = s.substring(start, end);
            if (!dict.contains(w)) continue;          // prune
            path.add(w);
            bt(s, end, dict, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        Set<String> dict = new HashSet<>(Arrays.asList("cat", "cats", "and", "sand", "dog"));
        List<String> res = new ArrayList<>();
        bt("catsanddog", 0, dict, new ArrayList<>(), res);
        System.out.println(res);   // [cat sand dog, cats and dog]
    }
}
