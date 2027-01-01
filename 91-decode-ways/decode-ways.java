class Solution {
    public int solve(String s, int i, int[] dp) {
        
        if(i == s.length()) return 1; // Reached the end: one valid decoding
        if(s.charAt(i) == '0' ) return 0; // A decoding cannot start with 0

        if(dp[i] != -1) return dp[i];
        // Choice 1: Take one digit
        int ways = solve(s, i+1, dp);

        if( i+1 < s.length()) {
            if(s.charAt(i) == '1' || (s.charAt(i) =='2' && s.charAt(i+1) <= '6')) {
                ways += solve(s, i+2, dp);
            }
        }
        return dp[i] = ways;


    }
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n];

        Arrays.fill(dp, -1);
        return solve(s, 0, dp);
    }
}