package HML2;

import java.util.HashMap;

public class LongestPalindrome {
    public static void main(String[] args) {
        System.out.println(longestPalindrome("abccccdd"));   // 7
        System.out.println(longestPalindrome("banana"));     // 5
    }

    public static int longestPalindrome(String s) {
        HashMap<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        StringBuilder half = new StringBuilder();
        String middle = "";

        for (char c : freq.keySet()) {
            int count = freq.getOrDefault(c, 0);
            for (int i = 0; i < count / 2; i++) half.append(c);
            if (count % 2 == 1) middle = String.valueOf(c);
        }

        String palindrome = half + middle + new StringBuilder(half).reverse();
        System.out.println("One of the longest palindromes: " + palindrome);
        return palindrome.length();
    }
}