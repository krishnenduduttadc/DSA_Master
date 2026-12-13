package BacktrackingClaude;

import java.util.*;

public class ExpressionOperators {
    static void bt(String num, int target, int idx, long eval, long last, String expr, List<String> res) {
        if (idx == num.length()) {
            if (eval == target) res.add(expr);
            return;
        }
        for (int i = idx; i < num.length(); i++) {
            if (i > idx && num.charAt(idx) == '0') break;        // no leading zeros
            long cur = Long.parseLong(num.substring(idx, i + 1));
            if (idx == 0) {
                bt(num, target, i + 1, cur, cur, "" + cur, res);
            } else {
                bt(num, target, i + 1, eval + cur, cur, expr + "+" + cur, res);
                bt(num, target, i + 1, eval - cur, -cur, expr + "-" + cur, res);
                bt(num, target, i + 1, eval - last + last * cur, last * cur, expr + "*" + cur, res);
            }
        }
    }

    public static void main(String[] args) {
        List<String> res = new ArrayList<>();
        bt("123", 6, 0, 0, 0, "", res);
        System.out.println(res);   // [1+2+3, 1*2*3]
    }
}
