// 88. Merge Sorted Array

package SearchingAndSorting;

import java.util.*;

class Merge {
    public static int[] merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1;
        int k = m + n - 1;
        
        while(j >= 0){
            if(i < 0){
                nums1[k] = nums2[j];
                k--;
                j--;
                continue;
            }

            if(nums1[i] <= nums2[j]){
                nums1[k] = nums2[j];
                k--;
                j--;
            } else {
                nums1[k] = nums1[i];
                k--;
                i--;
            }
        }

        return nums1;
    }

    public static void main(String[] args) {
        // int[] nums1 = {1,2,3,0,0,0};
        // int[] nums2 = {2,5,6};
        // int m = 3,  n = 3;
        // Output: [1,2,2,3,5,6]

        int[] nums1 = {0};
        int[] nums2 = {1};
        int m = 0;
        int n = 1;
        // Output: [1]

        int[] ans = merge(nums1, m, nums2, n);
        System.out.println(Arrays.toString(ans));

    }
}