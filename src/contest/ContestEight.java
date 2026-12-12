package contest;

// Q1. Count Dominant Elements (E)

// Q2. Minimum Cost to Make All Array Elements Equal (M)

class ContestEight {

    public int countDominantElements(int[] nums) {
        if (nums.length == 1) {
            return 1;
        }
        int count = 0;
        int n = nums.length;

        if (nums[0] >= nums[1]) {
            count++;
        }

        for (int i = 1; i < n - 1; i++) {
            int sum = nums[i - 1] + nums[i + 1];
            double avg = sum / 2.0;

            if (nums[i] >= avg) {
                count++;
            }
        }

        if (nums[n - 1] >= nums[n - 2]) {
            count++;
        }
        return count;
    }

    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;

        int i = 0;

        while (i < n) {
            int j = i;

            while (j + 1 < n && nums[j] == nums[j + 1]) {
                j++;
            }

            if (i <= n - 2 && j >= 1) {
                int length = j - i + 1;
                long cost = (long) nums[i] * (n - length);
                ans = Math.min(ans, cost);
            }

            i = j + 1;
        }

        return ans;
    }

    public static void main(String[] args) {
        ContestEight sol = new ContestEight();

        // int[] nums = new int[]{1, 10, 2}; // Output: 1
        // int[] nums2 = new int[]{6, 4, 2}; // Output: 2
        // int[] nums3 = new int[]{10, 6, 2}; // Output: 2

        // System.out.println(sol.countDominantElements(nums));
        // System.out.println(sol.countDominantElements(nums2));
        // System.out.println(sol.countDominantElements(nums3));

        // Test case q 2:
        int[] nums = new int[] { 1, 2, 3 }; // Output: 4
        int[] nums2 = new int[] { 3, 3, 3, 6, 3, 3 }; // Output: 9
        int[] nums3 = new int[] { 3, 4, 4, 5, 4, 4, 3 }; // Output: 20

        System.out.println(sol.minCost(nums));
        System.out.println(sol.minCost(nums2));
        System.out.println(sol.minCost(nums3));

    }

}
