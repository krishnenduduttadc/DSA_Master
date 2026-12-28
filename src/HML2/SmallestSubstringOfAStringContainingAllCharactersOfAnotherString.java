package HML2;

import java.util.HashMap;

public class SmallestSubstringOfAStringContainingAllCharactersOfAnotherString {
    public static String solution(String s, String t) {
        if (t.isEmpty()) return "";

        HashMap<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        int missing = t.length();
        int left = 0, start = 0, minLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need.getOrDefault(c, 0) > 0) missing--;    // useful character
            need.put(c, need.getOrDefault(c, 0) - 1);

            while (missing == 0) {                         // valid, so shrink
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                char lc = s.charAt(left++);
                need.put(lc, need.getOrDefault(lc, 0) + 1);
                if (need.getOrDefault(lc, 0) > 0) missing++;  // lost a needed one
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }

    public static void main(String[] args) {
        System.out.println(solution("timetopractice", "toc"));   // toprac
    }
}