// 169 – Majority Element

package SearchingAndSorting;

class MajorityElement {

    public static int majorityElement(int[] nums) {
        int count = 0;
        int candidate = -1;

        // Finding majority candidate
        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else {
                if (nums[i] == candidate) {
                    count++;
                } else {
                    count--;
                }
            }
        }

        // Checking if majority candidate occurs more than
        count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate)
                count++;
        }

        if(count > (nums.length / 2)){
            return candidate;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = { 3, 2, 3 };
        // Output: 3
        int[] nums2 = { 2, 2, 1, 1, 1, 2, 2 };
        // Output: 2
        System.out.println(majorityElement(nums));
        System.out.println(majorityElement(nums2));
    }
}