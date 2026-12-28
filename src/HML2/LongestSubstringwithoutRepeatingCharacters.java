package HML2;

import java.util.HashSet;

public class LongestSubstringwithoutRepeatingCharacters {
    public static void main(String[] args) {
        System.out.println(sol("abbacbcdbadbdbbdcb"));   // 4
        System.out.println(sol("abcabcbb"));             // 3
    }

    static int sol(String s) {
        HashSet<Character> window = new HashSet<>();
        int left = 0, best = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            while (window.contains(ch)) {          // remove until ch is free
                window.remove(s.charAt(left++));
            }
            window.add(ch);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}