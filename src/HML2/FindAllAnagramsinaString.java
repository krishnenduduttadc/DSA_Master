package HML2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllAnagramsinaString {
    public static void main(String[] args) {
        List<Integer> result = anagram("abcabaccba", "abbc");
        System.out.println(result.size());   // 1
        System.out.println(result);          // [1]
    }

    static List<Integer> anagram(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;

        int[] need = new int[26];     // assumes lowercase a-z
        int[] window = new int[26];
        for (char ch : p.toCharArray()) need[ch - 'a']++;

        for (int i = 0; i < s.length(); i++) {
            window[s.charAt(i) - 'a']++;                             // add
            if (i >= p.length()) {
                window[s.charAt(i - p.length()) - 'a']--;
            }// remove

            if (Arrays.equals(need, window)) result.add(i - p.length() + 1);
        }
        return result;
    }
}