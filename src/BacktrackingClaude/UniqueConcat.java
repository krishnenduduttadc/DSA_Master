package BacktrackingClaude;

import java.util.*;

public class UniqueConcat {
    static int best = 0;

    static void bt(int[] masks, int[] lens, int idx, int used, int len) {
        best = Math.max(best, len);
        for (int i = idx; i < masks.length; i++) {
            if (masks[i] == -1 || (masks[i] & used) != 0) continue;   // dup inside word, or overlap
            bt(masks, lens, i + 1, used | masks[i], len + lens[i]);
        }
    }

    public static void main(String[] args) {
        List<String> arr = Arrays.asList("un", "iq", "ue");
        int[] masks = new int[arr.size()], lens = new int[arr.size()];
        for (int i = 0; i < arr.size(); i++) {
            int m = 0;
            for (char ch : arr.get(i).toCharArray()) {
                int bit = 1 << (ch - 'a');
                if ((m & bit) != 0) { m = -1; break; }                // word has its own duplicate
                m |= bit;
            }
            masks[i] = m;
            lens[i] = arr.get(i).length();
        }
        bt(masks, lens, 0, 0, 0);
        System.out.println(best);   // 4  ("uniq")
    }
}
