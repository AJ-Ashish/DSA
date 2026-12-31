class Solution {
    // O(n) and O(n)
    public int robMemo(int[] nums, int i, int j, int[] dp) {
        if(i > j) return 0;
        if(dp[i] != -1) return dp[i];
        int steal = nums[i-1] + robMemo(nums, i+2, j, dp);
        int skip = robMemo(nums, i+1, j, dp);
        return dp[i] = Math.max(steal, skip);
    }
    // O(n) and O(n)
    public int robTab(int[] nums, int i, int j) {
        if(i==j) return nums[i-1];
        int n = nums.length;
        int[] dp = new int[n+1];

        // initialization
        dp[i] = nums[i-1];
        dp[i+1] = Math.max(nums[i], nums[i-1]);
        for(int k=i+2; k<=j; k++) {
            dp[k] = Math.max(dp[k-1], dp[k-2] + nums[k-1]);
        }
        return dp[j];
    }
    // O(n) and O(1)
    public int robTabOptimized(int[] nums, int i, int j) {
        if(i==j) return nums[i-1];
        int n = nums.length;
        // int[] dp = new int[n+1];

        // initialization
        int prev2 = nums[i-1];
        int prev1 = Math.max(nums[i], nums[i-1]);
        int result = prev1;
        for(int k=i+2; k<=j; k++) {
            result = Math.max(prev1, prev2 + nums[k-1]);
            prev2 = prev1;
            prev1 = result;
        }
        return result;
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        // int dp[] = new int[n+1];
        // Arrays.fill(dp, -1);

        // int ans1 = robMemo(nums, 1, n-1, dp);
        // Arrays.fill(dp, -1);
        // int ans2 = robMemo(nums, 2, n, dp);
        // return Math.max(ans1, ans2);


        // Tabulation
        int ans1 = robTabOptimized(nums, 1, n-1);
        int ans2 = robTabOptimized(nums, 2, n);
        return Math.max(ans1, ans2);
    }
}