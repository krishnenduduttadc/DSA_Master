package HML2;

public class CheckAnagram {
    public static boolean solution(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        int[] freq = new int[26];   // assumes lowercase a-z
        for (char ch : s1.toCharArray()) freq[ch - 'a']++;

        for (char ch : s2.toCharArray()) {
            if (--freq[ch - 'a'] < 0) return false;   // s2 has an extra ch
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(solution("pepcoding", "codingpep"));   // true
    }
}