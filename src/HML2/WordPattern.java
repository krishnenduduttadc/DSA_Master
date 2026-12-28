package HML2;

import java.util.HashMap;
import java.util.HashSet;

public class WordPattern {
    public static void main(String[] args) {
        System.out.println(pattern("abbcaa", "the pep pep coding the the"));   // true
    }

    private static boolean pattern(String pattern, String str) {
        String[] words = str.split(" ");
        if (words.length != pattern.length()) return false;

        HashMap<Character, String> map = new HashMap<>();
        HashSet<String> used = new HashSet<>();

        for (int i = 0; i < words.length; i++) {
            char ch = pattern.charAt(i);
            String mapped = map.getOrDefault(ch, "");

            if (mapped.isEmpty()) {                     // new letter
                if (!used.add(words[i])) return false;  // word already taken
                map.put(ch, words[i]);
            } else if (!mapped.equals(words[i])) {
                return false;
            }
        }
        return true;
    }
}