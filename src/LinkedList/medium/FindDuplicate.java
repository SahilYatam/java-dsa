// 287. Find the Duplicate Number

package LinkedList.medium;

class FindDuplicate {
    public int findDuplicate(int[] nums) {
        
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 4, 2, 2};
        // Output: 2

        int[] nums2 = new int[]{3, 1, 3, 4, 2};
        // Output: 3

        FindDuplicate fd = new FindDuplicate();
        System.out.println(fd.findDuplicate(nums));
        System.out.println(fd.findDuplicate(nums2));
    }
    
}
