package HML2;

import java.util.Arrays;
import java.util.HashSet;

public class LongestWord {
    public static void main(String[] args) {
        String[] words1 = {"w", "wo", "wor", "worl", "world"};
        String[] words2 = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
        System.out.println(longestWord(words1));   // world
        System.out.println(longestWord(words2));   // apple
    }

    public static String longestWord(String[] words) {
        HashSet<String> set = new HashSet<>(Arrays.asList(words));
        String best = "";

        for (String word : words) {
            boolean better = word.length() > best.length()
                    || (word.length() == best.length() && word.compareTo(best) < 0);

            if (better && hasAllPrefixes(word, set)) best = word;
        }
        return best;
    }

    private static boolean hasAllPrefixes(String word, HashSet<String> set) {
        for (int i = 1; i < word.length(); i++) {
            if (!set.contains(word.substring(0, i))) return false;
        }
        return true;
    }
}