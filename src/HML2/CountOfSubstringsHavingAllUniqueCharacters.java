package HML2;

public class CountOfSubstringsHavingAllUniqueCharacters {
    public static void main(String[] args) {
        System.out.println(solution("aabcbcdbca"));   // 24
    }

    public static int solution(String s) {
        int[] next = new int[128];   // assumes ASCII: index after last occurrence
        int left = 0, ans = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            left = Math.max(left, next[ch]);   // never move left backwards
            next[ch] = right + 1;
            ans += right - left + 1;           // substrings ending at right
        }
        return ans;
    }
}