package leetcode;

public class LongestPalindromeSubstring {

    public static void main(String[] args) {
        String s = "babad";
        System.out.println(longestPalindrome(s));
    }

    static String longestPalindrome(String str) {
        if (str.length() <= 1)
            return str;
        String LPS = "";
        for (int i = 1; i < str.length(); i++) {
            // Consider odd length
            String palindrome = getPalindrome(str, i, i);
            if (palindrome.length() > LPS.length()) {
                LPS = palindrome;
            }
            // Consider even length
            palindrome = getPalindrome(str, i-1, i);
            if (palindrome.length() > LPS.length()) {
                LPS = palindrome;
            }
        }
        return LPS;
    }

    static String getPalindrome(String str, int low, int high) {
        while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
            low--;
            high++;
        }
        return str.substring(low+1, high);
    }
}