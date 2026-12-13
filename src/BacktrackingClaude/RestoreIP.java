package BacktrackingClaude;

import java.util.*;

public class RestoreIP {
    static void bt(String s, int start, List<String> parts, List<String> res) {
        if (parts.size() == 4) {
            if (start == s.length()) res.add(String.join(".", parts));
            return;
        }
        for (int len = 1; len <= 3 && start + len <= s.length(); len++) {
            String seg = s.substring(start, start + len);
            if (seg.length() > 1 && seg.charAt(0) == '0') break;   // no leading zeros
            if (Integer.parseInt(seg) > 255) break;                // max 255
            parts.add(seg);
            bt(s, start + len, parts, res);
            parts.remove(parts.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<String> res = new ArrayList<>();
        bt("25525511135", 0, new ArrayList<>(), res);
        System.out.println(res);
        // [255.255.11.135, 255.255.111.35]
    }
}
