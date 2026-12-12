package contest;

import java.util.*;

// Q1. Minimum Value of Merged Integers
// Q2. Minimize the Maximum Value of GCD-Connected Array

class ContestThree {
    public static int minMergedInteger(int[] nums) {
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i += 2) {
            int merged = Integer.parseInt(String.valueOf(nums[i]) + nums[i + 1]);

            ans = Math.min(ans, merged);
        }

        return ans;
    }

    public static long minimumMaxValue(int n, int index, int value) {
        long target = value;
        int rightCount = n - index - 1;

        if (value == 1) {
            return (n == 1) ? 1 : -1;
        }

        if(index > 0){
            long maxLeft;
            
            if(target % 2 == 0){
                maxLeft = target / 2-1;
            } else {
                long p = smallestPrimeFactor(target);
                maxLeft = (target - p) / 2;
            }

            if(index > maxLeft){
                return -1;
            }
        }

        // Right side
        if (rightCount == 0) return target;

        long p = smallestPrimeFactor(target);
        long next = target + p;               // always even
        return next + 2L * (rightCount - 1);
    }

    private static long smallestPrimeFactor(long num) {
        if (num % 2 == 0){
            return 2;
        }
        for (long i = 3; i * i <= num; i += 2) {
            if (num % i == 0)
                return i;
        }
        return num;
    }

    public static void main(String[] args) {
        // int[] nums = { 23, 55, 42, 21 };
        // Output: 2355
        // System.out.println(minMergedInteger(nums));

        int n = 4, index = 2, value = 8;
        // Output: 10
        System.out.println(minimumMaxValue(n, index, value));

    }
}
