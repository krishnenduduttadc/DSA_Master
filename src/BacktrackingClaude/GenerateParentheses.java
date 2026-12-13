package BacktrackingClaude;

import java.util.*;

public class GenerateParentheses {

    public static void main(String[] args) {
        List<String> res = new ArrayList<>();
        bt(0, 0, 3, new StringBuilder(), res);
        System.out.println(res);
        // [((())), (()()), (())(), ()(()), ()()()]
    }

    static void bt(int open, int close, int n, StringBuilder sb, List<String> res) {
        if (sb.length() == 2 * n) { res.add(sb.toString()); return; }
        if(open<n){
            sb.append('(');
            bt(open + 1, close, n, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            bt(open, close + 1, n, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
