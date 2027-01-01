// 739. Daily Temperatures

package Stack.medium;

import java.util.*;

class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<int[]> stack = new ArrayDeque<>();
        int[] ans = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty()) {
                // Get top element
                int[] top = stack.peek();

                if (temperatures[i] <= top[0]) {
                    break;
                }

                int warmDay = i - top[1];
                ans[top[1]] = warmDay;

                stack.pop();
            }

            stack.push(new int[] { temperatures[i], i });
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] temperatures = new int[] { 73, 74, 75, 71, 69, 72, 76, 73 };
        // Output: [1,1,4,2,1,1,0,0]

        int[] temperatures2 = new int[] { 30, 40, 50, 60 };
        // Output: [1,1,1,0]

        int[] temperatures3 = new int[] { 30, 60, 90 };
        // Output: [1,1,0]

        DailyTemperatures dt = new DailyTemperatures();
        int[] ans = dt.dailyTemperatures(temperatures);
        int[] ans2 = dt.dailyTemperatures(temperatures2);
        int[] ans3 = dt.dailyTemperatures(temperatures3);

        System.out.println(Arrays.toString(ans));
        System.out.println(Arrays.toString(ans2));
        System.out.println(Arrays.toString(ans3));

    }
}
