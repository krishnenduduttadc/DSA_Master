package HML2;

import java.util.HashMap;

public class LongestSubstringwithatmostKUniqueCharacters {
    public static void main(String[] args) {
        System.out.println(longestSubstringAtMostK("ddacbbaccdedacebb", 3));   // 7
    }

    static int longestSubstringAtMostK(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0, best = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() > k) {                 // too many distinct
                char old = s.charAt(left++);
                map.put(old, map.getOrDefault(old, 0) - 1);
                if (map.get(old) == 0) map.remove(old);
            }

            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}