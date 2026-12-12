package Greedy.Medium;

import java.util.*;

class LargestNumber {
    public String largestNumber(int[] nums) {

        // Step 1: Convert every integer into a String
        List<String> arrNums = new ArrayList<>();

        for (int num : nums) {
            arrNums.add(String.valueOf(num));
        }

        // Step 2: Sort using a custom greedy comparator
        arrNums.sort((a, b) -> {
            return (b + a).compareTo(a + b);
        });

        // Step 3: Handle the case where all numbers are zero
        if (arrNums.get(0).equals("0")) {
            return "0";
        }

        // Step 4: Combine all sorted strings
        return String.join("", arrNums);
    }

    public static void main(String[] args) {
        int[] nums = { 10, 2 };
        int[] nums2 = { 3, 30, 34, 5, 9 };
        LargestNumber lN = new LargestNumber();

        System.out.println(lN.largestNumber(nums)); // Output: "210"
        System.out.println(lN.largestNumber(nums2)); // Output: "9534330"

    }
}
