class Solution {
    public int robMemo(int[] nums, int[] dp, int n) {
        if(n > nums.length) {
            return 0;
        }
        if(dp[n] != -1) return dp[n];
        int steal = nums[n-1] + robMemo(nums, dp, n+2);
        int skip = robMemo(nums, dp, n+1);
        return dp[n] = Math.max(steal, skip);
    }
    public int robTab(int[] nums) {
        int n = nums.length; 
        if(n == 1) return nums[0];
        int[] dp = new int[n+1];
        // initialization
        dp[0] = 0; 
        dp[1] = nums[0]; 
        dp[2] = Math.max(nums[0], nums[1]);
        // meaning -> max amount of money collected after robbing ith houses 
        for(int i=3; i<=n; i++) {
            dp[i] = Math.max(dp[i-1], dp[i-2] + nums[i-1]); //skip, steel
        }
        return dp[n];
    }

    public int robTabOptimized(int[] nums) {
        int n = nums.length;
        int prev1 = nums[0]; // corresponds  to dp[i-1]
        int prev2 = 0; // corresponds  to dp[i-2]
        int result = prev1;

        for(int i=2; i<=n; i++) {
            result = Math.max(prev1, prev2+nums[i-1]);
            prev2 = prev1;
            prev1 = result; 
        }
        return result;
    }
    public int rob(int[] nums) {
        // int n = nums.length;
        // *********memoization***********
        // int[] dp = new int[n+1];
        // Arrays.fill(dp, -1);
        // return robMemo(nums, dp, 1);
        // *********tabulation***********
        // return robTab(nums);
        return robTabOptimized(nums);
    }
}