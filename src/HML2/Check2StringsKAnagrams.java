package HML2;

public class Check2StringsKAnagrams {
    public static void main(String[] args) {
        System.out.println(kana("aabbbc", "badaba", 3));   // true
    }

    private static boolean kana(String str1, String str2, int k) {
        if (str1.length() != str2.length()) return false;

        int[] freq = new int[26];
        for (char ch : str1.toCharArray()) {
            freq[ch - 'a']++;
        }

        int changes = 0;
        for (char ch : str2.toCharArray()) {
            if (--freq[ch - 'a'] < 0) {
                changes++;   // no partner in str1
            }
        }
        return changes <= k;
    }
}