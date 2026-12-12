package SearchingAndSorting;

class Search {
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check whether the target is found
            if (nums[mid] == target) {
                return mid;
            }

            // Check whether the left half is sorted
            if (nums[left] <= nums[mid]) {
                // Check whether the target belongs to the left half
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    // Otherwise, search the right half
                    left = mid + 1;
                }
            }
            // Otherwise, identify whether the right half is sorted
            else if (nums[mid] <= nums[right]) {
                // Check whether the target belongs to the right half
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    // Otherwise, search the left half
                    right = mid - 1;
                }
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 4, 5, 6, 7, 0, 1, 2 };
        int target = 0;
        // Output: 4

        // int[] nums = new int[]{4, 5, 6, 7, 0, 1, 2};
        // int target = 3;
        // Output: -1

        System.out.println(search(nums, target));
    }
}
