package RecursionAndBacktrackingL2;

import java.util.HashMap;

public class PermutationString {
    public static void main(String[] args) {
        String str = "abc";

        HashMap<Character, Integer> freq = new HashMap<>();
        for (char ch : str.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        generate(str.length(), freq, "");
    }

    private static void generate(int len, HashMap<Character, Integer> freq, String asf) {
        if (asf.length() == len) {
            System.out.println(asf);
            return;
        }

        for (char ch : freq.keySet()) {
            int f = freq.getOrDefault(ch, 0);
            if (f == 0) continue;

            freq.put(ch, f - 1);              // choose
            generate(len, freq, asf + ch);    // explore
            freq.put(ch, f);                  // un-choose
        }
    }
}