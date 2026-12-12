package contest;
import java.util.*;


// Q1. Count Consistent Subarrays I (Easy)
// Q2. Maximize Score After Zeroing Subtrees (Medium)
// Q3. Game of Divisible Sums (Medium)

class ContestSix {
    public int countConsistent(int[] nums) {
        int ans = 0;
        
        for(int i = 0; i < nums.length; i++){
            // Initialize "min" & "and" variable for every new starting index because each new subarray must be evaluated independently.
            int min = Integer.MAX_VALUE;
            int and = nums[i];

            for(int j = i; j < nums.length; j++){
                min = Math.min(min, nums[j]);
                and = and & nums[j];

                if(and == min){
                    ans++;
                }
            }
        }

        return ans;
    }

    public int maxScore(int[] parent, int[] op, int[] score) {
        
        int n = parent.length;

        // Step 1: build the tree
        List<List<Integer>> children = new ArrayList<>();

        for(int i = 0; i < n; i++){
            children.add(new ArrayList<>());
        }

        for(int i = 1; i < n; i++){
            children.get(parent[i]).add(i);
        }

        // Step 2: Generate a traversal order
        int[] order = new int[n];
        int[] stack = new int[n];

        int top = 0, size = 0;

        stack[top++] = 0;

        while(top > 0){
            int node = stack[--top];
            order[size++] = node;

            for(int child : children.get(node)){
                stack[top++] = child;
            }
        }

        // Step 3: Calculate DP from children to parents
        int[] dp = new int[n];

        for(int k = n - 1; k >= 0; k--){

            int node = order[k];

            int sum = 0;
            int minChild = Integer.MAX_VALUE;

            for(int child : children.get(node)){
                sum += dp[child];
                minChild = Math.min(minChild, dp[child]);
            }

            // Leaf node: no operation performed
            if(children.get(node).isEmpty()){
                dp[node] = score[node];
                continue;
            }

            if(op[node] == 1){
                // Must zero exactly one child's subtree
                dp[node] = score[node] + sum - minChild;
            } else {
                // can zero one child's subtree or do nothing
                dp[node] = score[node] + sum - Math.min(0, minChild);
            }
        }

        return dp[0];
    }
    
    public static void main(String[] args) {
        int[] nums = {5, 3, 1, 2};
        // Output: 6

        ContestSix sol = new ContestSix();
        int ans = sol.countConsistent(nums);
        System.out.println(ans);

        int[] parent = new int[]{-1, 0, 0, 0, 1, 2, 3, 3};
        int[] op = new int[]{1, 1, 0, 0, 1, 1, 0, 1};
        int[] score = new int[]{5, 6, 1, 2, 3, 2, 3, -3};
        // Output: 16
        int ans2 = sol.maxScore(parent, op, score);
        System.out.println(ans2);
    }
}
