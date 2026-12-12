// 153. Find Minimum in Rotated Sorted Array

package SearchingAndSorting;

class FindMin {
    public static int findMin(int[] nums) {
        int left = 0;
        int right = nums.length -1;

        while(left < right){
            int mid = left + (right - left) / 2;

            if(nums[left] < nums[right]){
                return nums[left];
            }
            else if(nums[mid] > nums[right]){
                left = mid + 1;
            }
            else if(nums[mid] < nums[right]){
                right = mid;
            }
        }
        
        return nums[left];
    }
    
    public static void main(String[] args) {
        // int[] nums = new int[]{3, 4, 5, 1, 2};
        // Output: 1

        int[] nums = new int[]{4, 5, 6, 7, 0, 1, 2};
        // Output: 0

        System.out.println(findMin(nums));
    }
}
