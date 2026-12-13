package BacktrackingClaude;

import java.util.*;

public class PhoneLetters {
    static String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    static void bt(String digits, int idx, StringBuilder sb, List<String> res) {
        if (idx == digits.length()) { res.add(sb.toString()); return; }
        for (char ch : map[digits.charAt(idx) - '0'].toCharArray()) {
            sb.append(ch);
            bt(digits, idx + 1, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        List<String> res = new ArrayList<>();
        bt("23", 0, new StringBuilder(), res);
        System.out.println(res);
        // [ad, ae, af, bd, be, bf, cd, ce, cf]
    }
}
