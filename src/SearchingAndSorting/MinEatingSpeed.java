// 875. Koko Eating Bananas

package SearchingAndSorting;

import java.util.*;

class MinEatingSpeed {
    public int minEatingSpeed(int[] piles, int h) {
        // Step 1: Initial speed always be 1
        int speed = 1;
        // Step 2: Get maximum piles[i]
        int maxPile = Arrays.stream(piles).max().getAsInt();

        int left = 1, right = maxPile;
        while(left <= right){
            int mid = left  + (right - left) / 2;
            long hours = 0;

            // Step 3: hours will be mid value
            for(int i = 0; i < piles.length; i++){
                hours += ((long) piles[i] + mid - 1) / mid;
            }
            
            // Step 4: If hours greater than h then move left pointer forward
            if(hours > h){
                left = mid + 1;
            }
            // Step 5: If hours is less than or equal to h then save the mid value in speed move right pointer inward to fin minimum value than current speed
            else if(hours <= h){
                speed = mid;
                right = mid - 1;
            }
        }

        return speed;
    }

    public static void main(String[] args) {
        int[] piles = new int[]{3, 6, 7, 11};
        int h = 8;

        int[] piles2 = new int[]{30, 11, 23, 4, 20};
        int h2 = 5;

        int[] piles3 = {805306368,805306368,805306368};
        int h3 = 1000000000;

        MinEatingSpeed sol = new MinEatingSpeed();
        System.out.println(sol.minEatingSpeed(piles, h)); // Output: 4
        System.out.println(sol.minEatingSpeed(piles2, h2)); // Output: 30
        System.out.println(sol.minEatingSpeed(piles3, h3)); // Output: 3
    }
}
