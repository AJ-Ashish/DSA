class Solution {
    // O(n) and O(n) 
    public long solve(int[][] questions, int i, int n, long[] dp) {
        if(i >= n) return 0;
        if(dp[i] != -1) return dp[i];
        long choose = questions[i][0] + solve(questions, i+questions[i][1]+1, n, dp);
        long skip = solve(questions, i+1, n, dp);
        return dp[i] = Math.max(choose, skip);
    }
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n];  
        Arrays.fill(dp, -1);
        // dp[i] == i se n tk ka max profit
        return solve(questions, 0, n, dp);
    }
}