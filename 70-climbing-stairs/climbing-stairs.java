class Solution {
    // 1. Recursion: O(2^n) time, O(n) stack space
    public int ways(int n) {
        if(n == 0 || n == 1) return 1;
        return ways(n-1) + ways(n-2);
    }
    // 2. Recursion + Memoization: O(n) time, O(n) space
    public int ways(int n, int[] dp) {
        if(n == 0 || n == 1) return 1;
        if(dp[n] != -1) {
            return dp[n];
        }
        dp[n] = ways(n-1, dp) + ways(n-2,dp);
        return dp[n];
    }
     // 3. Tabulation: O(n) time, O(n) space
    public int way(int n) {
        int[] dp = new int[n+1];

        // initialize
        dp[0] = 1;
        for(int i=1; i<=n; i++) {
            dp[i] = dp[i-1];
            if(i != 1) {
                dp[i] += dp[i-2];
            }
        }
        return dp[n];
    }
    public int climbStairs(int n) {
        // recursion
        // return ways(n);

        // recursion + memoization
        // int dp[] = new int[n+1];
        // Arrays.fill(dp, -1);
        // return ways(n, dp);

        // tabulation 
        return way(n);
    }
}