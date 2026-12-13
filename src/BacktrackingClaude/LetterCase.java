package BacktrackingClaude;

import java.util.*;

public class LetterCase {
    static void bt(char[] s, int i, List<String> res) {
        if (i == s.length) { res.add(new String(s)); return; }
        if (Character.isLetter(s[i])) {
            s[i] = Character.toLowerCase(s[i]);
            bt(s, i + 1, res);
            s[i] = Character.toUpperCase(s[i]);
            bt(s, i + 1, res);
        } else {
            bt(s, i + 1, res);
        }
    }

    public static void main(String[] args) {
        List<String> res = new ArrayList<>();
        bt("a1b2".toCharArray(), 0, res);
        System.out.println(res);   // [a1b2, a1B2, A1b2, A1B2]
    }
}
