package RecursionAndBacktrackingL2;

import java.util.HashMap;
import java.util.Map;

public class PatternMatching {
    static void match(String str, String pattern, int i, int j,
                      Map<Character, String> map) {

        if (j == pattern.length()) {
            if (i == str.length()) System.out.println(map);
            return;
        }

        char ch = pattern.charAt(j);
        String mapped = map.getOrDefault(ch, "");

        if (!mapped.isEmpty()) {                       // already mapped
            if (str.startsWith(mapped, i)) {
                match(str, pattern, i + mapped.length(), j + 1, map);
            }
            return;
        }

        for (int end = i + 1; end <= str.length(); end++) {
            map.put(ch, str.substring(i, end));        // choose
            match(str, pattern, end, j + 1, map);      // explore
            map.remove(ch);                            // un-choose
        }
    }

    public static void main(String[] args) {
        match("graphtreesgraph", "pep", 0, 0, new HashMap<>());
        // {p=graph, e=trees}
    }
}