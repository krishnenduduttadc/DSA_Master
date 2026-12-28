package HML2;

import java.util.HashMap;

public class TwoStringAreKanagrams {
    public static void main(String[] args) {
        System.out.println(anagrams("ababaddccc", "bcbecabacd", 4));   // true
    }

    private static boolean anagrams(String s1, String s2, int k) {
        if (s1.length() != s2.length()) return false;

        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int changes = 0;
        for (char ch : s2.toCharArray()) {
            if (map.getOrDefault(ch, 0) > 0) {
                map.put(ch, map.getOrDefault(ch, 0) - 1);   // matched
            } else {
                changes++;                                  // needs changing
            }
        }
        return changes <= k;
    }
}