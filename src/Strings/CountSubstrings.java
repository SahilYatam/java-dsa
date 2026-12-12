// 647. Palindromic Substrings

package Strings;

class CountSubstrings {
    public static int countSubstrings(String s) {
        int res = 0;
        
        for(int i = 0; i < s.length(); i++){
            int left = i, right = i;

            while(
                left >= 0 && right < s.length() 
                && s.charAt(left) == s.charAt(right)
            ) {
                res++;
                left--;
                right++;
            }

            left = i;
            right = i + 1;

            while(
                left >= 0 && right < s.length() 
                && s.charAt(left) == s.charAt(right)
            ) {
                res++;
                left--;
                right++;
            }
        }

        return res;
    }
    
    public static void main(String[] args) {

        System.out.println(countSubstrings("abc")); // Output: 3
        // Explanation: Three palindromic strings: "a", "b", "c".

        System.out.println(countSubstrings("aaa")); // Output: 6
        // Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".

    }
}
