package contest;

import java.lang.reflect.Array;
import java.util.*;

// Q1. Find Mismatched Segments Between Two Strings (Medium)
// Q2. Count Valid Suffix Sorts I (Medium)

public class ContestFive {
    public static List<List<String>> findMismatchedSegments(String s1, String s2) {
        int start = -1, end = -1;
        int i = 0;

        List<List<String>> ans = new ArrayList<>();

        while (i < s1.length()) {
            List<String> strArr = new ArrayList<>();

            char ch1 = s1.charAt(i);
            char ch2 = s2.charAt(i);

            if (ch1 == ch2) {
                if (start != -1) {
                    strArr.add(s1.substring(start, end + 1));
                    strArr.add(s2.substring(start, end + 1));

                    ans.add(strArr);

                    start = -1;
                    end = -1;
                }
            } else {
                if (start == -1) {
                    start = i;
                }
                end = i;
            }

            i++;
        }

        if (start != -1) {
            List<String> strArr = new ArrayList<>();
            strArr.add(s1.substring(start, end + 1));
            strArr.add(s2.substring(start, end + 1));

            ans.add(strArr);
        }

        return ans;
    }

    // public static int countSuffix(int[] nums, int[] target) {
    //     int count = 0;

    //     for (int i = 0; i < nums.length; i++) {
    //         // Create nums copy on every iteration and because of that it will sort the nums array from i to i -1 on every loop
    //         int[] numsCopy = Arrays.copyOf(nums, nums.length);
    //         Arrays.sort(numsCopy, i, numsCopy.length);

    //         // after sorting array in ascending order sor the array in descending order
    //         int left = i, right = numsCopy.length - 1;
    //         while (left < right) {
    //             int temp = numsCopy[left];
    //             numsCopy[left] = numsCopy[right];
    //             numsCopy[right] = temp;

    //             left++;
    //             right--;
    //         }

    //         // Check if numsCopy is equal to target if it's equal then it will increament the count
    //         if (Arrays.equals(numsCopy, target)) {
    //             count++;
    //         }
    //     }

    //     return count;
    // }


    // Optimize solution
    public static int countSuffix(int[] nums, int[] target) {
        int n = nums.length;
        int count = 0;

        // Check weather both arrays have the same frequencies
        Map<Integer, Integer> freq = new HashMap<>();

        for(int num : nums){
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for(int num : target){
            freq.put(num, freq.getOrDefault(num, 0) - 1);
        }

        for(int value : freq.values()){
            if(value != 0){
                return 0;
            }
        }

        // Find the frist mistmacthing index
        int firstMismatch = n;

        for(int i = 0; i < n; i++){
            if(nums[i] != target[i]){
                firstMismatch = i;
                break;
            }
        }

        // Count valid suffix starting indices
        boolean suffixSorted = true;

        for(int i = n - 1; i >= 0; i--){
            if(i < n - 1 && target[i] < target[i + 1]){
                suffixSorted = false;
            }

            if(suffixSorted && i <= firstMismatch){
                count++;
            }
        }

        return count;
    }


    public static void main(String[] args) {
        // System.out.println(findMismatchedSegments("earth", "empty")); // Output:
        // [["ar","mp"],["h","y"]]
        // System.out.println(findMismatchedSegments("action", "nation")); // Output:
        // [["ac","na"]]
        // System.out.println(findMismatchedSegments("hot", "hot")); // Output: []

        int[] nums = { 1, 2, 3 }, target = { 3, 2, 1 };
        // Output: 1
        int[] nums2 = { 1, 5, 6, 4, 6 }, target2 = { 1, 5, 6, 6, 4 };
        // Output: 2
        int[] nums3 = { 7, 6, 8 }, target3 = { 8, 6, 7 };
        // Output: 0
        System.out.println(countSuffix(nums, target));
        System.out.println(countSuffix(nums2, target2));
        System.out.println(countSuffix(nums3, target3));

    }
}