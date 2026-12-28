package HML2;

import java.util.HashMap;

public class Equal012 {
    public static void main(String[] args) {
        String[] testCases = {
                "102100211",
                "102011",
                "10212",
                "102012",
                "102012201210021"
        };

        for (String s : testCases) {
            System.out.println(s + " => " + countSubstrings(s));
        }
    }

    static long countSubstrings(String str) {
        HashMap<String, Long> seen = new HashMap<>();
        seen.put("0@0", 1L);   // empty prefix
        int zeros = 0, ones = 0, twos = 0;
        long ans = 0;

        for (char ch : str.toCharArray()) {
            if (ch == '0') zeros++;
            else if (ch == '1') ones++;
            else twos++;

            String key = (zeros - ones) + "@" + (zeros - twos);
            ans += seen.getOrDefault(key, 0L);
            seen.put(key, seen.getOrDefault(key, 0L) + 1);
        }
        return ans;
    }
}