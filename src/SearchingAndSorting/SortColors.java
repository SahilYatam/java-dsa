// 75. Sort Colors

package SearchingAndSorting;

import java.util.*;

public class SortColors {

    // public static int[] sortColors(int[] nums) {
        
    //     for(int i = 0; i < nums.length - 1; i++){
    //         boolean swapped = false;
    //         for(int j = 0; j < nums.length - i - 1; j++){
    //             if(nums[j] > nums[j + 1]){
    //                 int temp = nums[j];
    //                 nums[j] = nums[j + 1];
    //                 nums[j + 1] = temp;

    //                 swapped = true;
    //             }
    //         }

    //         if(!swapped){
    //             break;
    //         }
    //     }

    //     return nums;
    // }

    // Dutch National Flag algorithm
    // Algorithm should achieve O(n) time and O(1) auxiliary space.
    public static int[] sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if(nums[mid] == 0){
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;

                low++;
                mid++;
            }

            else if(nums[mid] == 1){
                mid++;
            }

            else {
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;

                high--;
            }
        }

        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {2,0,2,1,1,0};
        // Output: [0,0,1,1,2,2]

        int[] ans = sortColors(nums);

        System.out.println(Arrays.toString(ans));
    }
   
}