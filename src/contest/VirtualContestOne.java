package contest;

import java.util.*;

class VirtualContestOne {
    public int[] maxProductPair(int[] nums, int target) {
        long maxVal = Long.MIN_VALUE;

        int bestI = -1;
        int bestJ = -1;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {

                if ((long) nums[i] + nums[j] == target) {

                    if (nums[i] > nums[j]) {
                        long product = (long) nums[i] * nums[j];

                        if (product > maxVal) {
                            maxVal = product;
                            bestI = i;
                            bestJ = j;
                        }

                    } else if (nums[j] > nums[i]) {
                        long product = (long) nums[i] * nums[j];

                        if (product > maxVal) {
                            maxVal = product;
                            bestI = j;
                            bestJ = i;
                        }
                    }
                }
            }
        }

        return new int[] { bestI, bestJ };
    }


    public int resilientSubarray(int[] nums, int k) {
        int maxLen = 1;
        int i = 0;

        while(i < nums.length){
            int remainder = Math.floorMod(nums[i], k);

            int j = i;

            // Find the longest consecutive segment
            // having the smae remainder.
            while(j < nums.length 
                && Math.floorMod(nums[j], k) == remainder
            ){
                j++;
            }

            int len = j - i;

            // Calculate the required subarray length
            int gcd = gcd(k, remainder);
            int period = k / gcd;

            int validLen = len - ((len - 1) % period);

            maxLen = Math.max(maxLen, validLen);

            i = j;
        }

        return maxLen;
    }

    private int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        
        return a;
    }

    public static void main(String[] args) {

        VirtualContestOne sol = new VirtualContestOne();

        int[] nums = new int[] { 1, 2, 3, 4 };
        int target = 5;
        // Output: [2,1]

        int[] ans = sol.maxProductPair(nums, target);
        System.out.println(Arrays.toString(ans));


        int[] nums2 = new int[]{2, 4, 6, 3};
        int k = 2;
        // Output: 3

        System.out.println(sol.resilientSubarray(nums2, k));
    }

}