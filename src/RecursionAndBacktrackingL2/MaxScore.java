package RecursionAndBacktrackingL2;

public class MaxScore {
    // best score using words[idx...end]
    static int maxScore(String[] words, int[] freq, int[] score, int idx) {
        if (idx == words.length) return 0;

        // option 1: skip the word
        int best = maxScore(words, freq, score, idx + 1);

        // option 2: take the word
        int wordScore = 0;
        boolean canTake = true;
        for (char ch : words[idx].toCharArray()) {
            if (--freq[ch - 'a'] < 0) canTake = false;
            wordScore += score[ch - 'a'];
        }

        if (canTake) {
            best = Math.max(best, wordScore + maxScore(words, freq, score, idx + 1));
        }

        // backtrack
        for (char ch : words[idx].toCharArray()) freq[ch - 'a']++;

        return best;
    }

    public static void main(String[] args) {
        String[] words = {"dog", "cat", "dad", "good"};
        char[] letters = {'a', 'b', 'c', 'd', 'd', 'd', 'g', 'o', 'o'};
        int[] score = {1, 0, 9, 5, 0, 0, 3, 0, 0, 0, 0, 0, 0,
                0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

        int[] freq = new int[26];
        for (char ch : letters) freq[ch - 'a']++;

        System.out.println(maxScore(words, freq, score, 0));   // 23: "dad" + "good"
    }
}