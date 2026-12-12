package SearchingAndSorting;

class FindMedianSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // if nums1 length is greater then switch them so that nums1 is smaller than nums2
        if(nums1.length > nums2.length){
            return findMedianSortedArrays(nums2, nums1);
        }
        
        int x = nums1.length;
        int y = nums2.length;

        int left = 0;
        int right = x;

        while(left <= right){
            int partitionX = left + (right - left) / 2;
            int partitionY = (x + y + 1) / 2 - partitionX;

            // If partitionX is 0 it means nothing is there on left side, Use -Infinity for maxLeftX
            // If partionX is length of input then there is nothing on right side, Use +Infinity for minRightX
            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
            int minRightX = (partitionX == x) ? Integer.MAX_VALUE : nums1[partitionX];

            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
            int minRightY = (partitionY == y) ? Integer.MAX_VALUE : nums2[partitionY];

            if(maxLeftX <= minRightY && maxLeftY <= minRightX){
                // We have partitioned array at correct place
                // Now get max of left element and min of right element to get the median in case of even length combined array length
                // Or get max of left for odd length combined array size
                if((x + y) % 2 == 0){
                    return ((double) Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2;
                } else {
                    return (double)Math.max(maxLeftX, maxLeftY);
                }
            } else if(maxLeftX > minRightY){
                // We are too far on right side for partitionX, Go on left side
                right = partitionX - 1;
            } else {
                // We are too far on left side for partitionX, Go on right side
                left = partitionX + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays must be sorted.");
    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{1, 3};
        int[] nums2 = new int[]{2};

        int[] nums3 = new int[]{1, 2};
        int[] nums4 = new int[]{3, 4};

        FindMedianSortedArrays mm = new FindMedianSortedArrays();

        double ans = mm.findMedianSortedArrays(nums1, nums2);
        double ans2 = mm.findMedianSortedArrays(nums3, nums4);
        System.out.println(ans); // Output: 2.00000
        System.out.println(ans2); // Output: 2.50000

    }
}
