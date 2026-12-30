class Solution {

    // Recursion code 	O(2ⁿ) and O(n) stack
    public int minCost(int n, int[] cost) {
        if(n == 0 || n == 1) {
            return 0;
        }
        int cost1 = minCost(n-1, cost) + cost[n-1];
        int cost2 = minCost(n-2, cost) + cost[n-2];
        return Math.min(cost1, cost2);
    }
    // recursion + memoization  	O(n) and O(n)
    public int minCost(int n, int[] cost, int[] dp) {
        if(n == 0 || n == 1) {
            return 0;
        }
        if(dp[n] != -1) return dp[n];
        int cost1 = minCost(n-1, cost, dp) + cost[n-1];
        int cost2 = minCost(n-2, cost, dp) + cost[n-2];
        dp[n] = Math.min(cost1, cost2);
        return dp[n];
    }
    // Time: O(n) and Space O(n)
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        // int[] dp = new int[n+1];  // cost to reach ith stair

        // dp[0] = 0;
        // dp[1] = 0;

        int prev1 = 0;  // represents dp[i - 1]
        int prev2 = 0; // represents dp[i - 2]

        for(int i=2; i<n+1; i++) {
            int cost1 = prev1 + cost[i-1]; 
            int cost2 = prev2 + cost[i-2];
            prev2 = prev1; 
            prev1 = Math.min(cost1, cost2);
        }
        return prev1;


        // for memoization
        // int[] dp = new int[n+1];
        // Arrays.fill(dp, -1);

        // return minCost(n, cost, dp);
    }
}