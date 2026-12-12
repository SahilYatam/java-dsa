// 34. Find First and Last Position of Element in Sorted Array

package SearchingAndSorting;

import java.util.*;

class SearchRange {
    public static int[] searchRange(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        int first = -1;
        int last = -1;

        // Find first occurrence
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < target) {
                left = mid + 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                right = mid - 1;
                first = mid;
            }
        }
        
        // Find last occurrence
        left = 0;
        right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > target) {
                right = mid - 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                left = mid + 1;
                last = mid;
            }
        }

        return new int[] { first, last };
    }

    public static void main(String[] args) {
        // int[] nums = {5,7,7,8,8,10};
        // int target = 8;
        // Output: [3,4]

        // int[] nums = { 5, 7, 7, 8, 8, 10 };
        // int target = 6;
        // Output: [-1,-1]

        int[] nums = { 1 };
        int target = 1;
        // [0, 0]

        System.out.println(Arrays.toString(searchRange(nums, target)));
    }
}
