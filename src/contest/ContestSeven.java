package contest;

import java.util.*;

// Q1. Assign Umbrella on Rainy Days (Easy)
// Q2. Minimum Range After Sum Operations (Medium)

public class ContestSeven {

    public String[] assignUmbrella(int[] rain) {
        int aliceCount = 0;
        int bobCount = 0;

        int n = rain.length;
        String[] ans = new String[n];

        for (int i = 0; i < n - 1; i++) {
            if (rain[i] == rain[i + 1] && rain[i + 1] == 1 && rain[i] == 1) {
                if (aliceCount < bobCount) {
                    ans[i] = "Alice";
                    aliceCount++;
                } else if (aliceCount > bobCount) {
                    ans[i] = "Bob";
                    bobCount++;
                } else {
                    ans[i] = "Alice";
                    aliceCount++;
                }
            } else if (rain[i] == 1) {
                ans[i] = "Bob";
                bobCount++;
            } else {
                ans[i] = "None";
            }
        }

        if (rain[n - 1] == 1) {
            ans[n - 1] = "Bob";
            bobCount++;
        } else {
            ans[n - 1] = "None";
        }

        return ans;
    }


    public int minRange(int a, int b, int c) {
        if(a > b){
            int temp = a;
            a = b;
            b = temp;
        }  
        if(b > c){
            int temp = b;
            b = c;
            c = temp;
        }
        if(a > b){
            int temp = a;
            a = b;
            b = temp;
        } 

        return Math.min(c - a, b);
    }

    public static void main(String[] args) {
        int[] rain = new int[] { 1, 1, 0, 1, 1 };
        // Output: ["Alice","Bob","None","Alice","Bob"]

        ContestSeven sol = new ContestSeven();
        String[] ans = sol.assignUmbrella(rain);
        System.out.println(Arrays.toString(ans));

        int a = 9;
        int b = 2;
        int c = 5;

        System.out.println(sol.minRange(a, b, c));

    }
}
