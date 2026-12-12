// 5. Longest Palindromic Substring

package Strings;

class LongestPalindrome {
    public static String longestPalindrome(String s) {
        int start = 0, maxLen = 1;

        for (int i = 0; i < s.length(); i++) {
            int left = i, right = i;

            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;

                int len = right - left - 1;
                if (len > maxLen) {
                    start = left + 1;
                    maxLen = len;
                }
            }

            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {
                start = left;
                left--;
                right++;

                int len = right - left - 1;
                if (len > maxLen) {
                    start = left + 1;
                    maxLen = len;
                }
            }

        }

        return s.substring(start, start + maxLen);
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad")); // Output: bab and aba
        System.out.println(longestPalindrome("cbbd")); // Output: bb
    }
}
