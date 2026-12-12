package contest;

// Q1. Count Valid Substrings I (Medium)
// Q2. Remove Elements by Type and Color (Medium)
// Q3. Count Valid Substrings II (Medium)

class ContestFour {
    public static long countValidSubstrings(String s) {
        int n = s.length();
        int lastInvalid = -1;
        long count = 0;

        for (int i = 0; i < n; i++) {

            if (i > 1) {
                char one = s.charAt(i - 2);
                char two = s.charAt(i - 1);
                char three = s.charAt(i);

                if (one == 'a' && two == 'b' && three == 'c') {
                    lastInvalid = i - 2;
                }
            }
            count += i - lastInvalid;
        }

        return count;
    }


    // public static long countValidSubstringsTwo(String s) {
        
    // }

    public static void main(String[] args) {
        // System.out.println(countValidSubstrings("aabca")); // Output: 11
        // System.out.println(countValidSubstrings("abac")); // Output: 10
        // System.out.println(countValidSubstrings("abc")); // Output: 5
        // System.out.println(countValidSubstrings("ac")); // Output: 3

        // System.out.println(countValidSubstringsTwo("abac")); // Output: 9
        // System.out.println(countValidSubstringsTwo("abc")); // Output: 5
        // System.out.println(countValidSubstringsTwo("ac")); // Output: 3
    }

}