package RecursionAndBacktrackingL2;

import java.util.HashMap;

public class PermutationWords1 {
    public static void generateWords(int len, HashMap<Character, Integer> freq,
                                     StringBuilder word) {
        if (word.length() == len) {
            System.out.println(word);
            return;
        }

        for (char ch : freq.keySet()) {
            int f = freq.getOrDefault(ch, 0);
            if (f == 0) continue;

            freq.put(ch, f - 1);                     // choose
            word.append(ch);
            generateWords(len, freq, word);          // explore
            word.deleteCharAt(word.length() - 1);    // un-choose
            freq.put(ch, f);
        }
    }

    public static void main(String[] args) {
        String str = "aabb";

        HashMap<Character, Integer> freq = new HashMap<>();
        for (char ch : str.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        generateWords(str.length(), freq, new StringBuilder());
        // aabb, abab, abba, baab, baba, bbaa
    }
}