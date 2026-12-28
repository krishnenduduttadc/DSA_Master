package HML2;

import java.util.HashMap;

public class LongestSubstringWithNonRepetingCharacters {
    public static int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> next = new HashMap<>();   // index after last occurrence
        int left = 0, best = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            left = Math.max(left, next.getOrDefault(ch, 0));  // never move backwards
            next.put(ch, right + 1);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("aabcbcdbca"));   // 4: "dbca"
    }
}