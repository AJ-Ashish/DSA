class Solution {
    public int numSub(String s) {
        int MOD = 1000000007;

        int ans = 0;
        int count = 0;
        for(char c : s.toCharArray()) {
            if(c == '1') {
                ans = (ans + (1 + count))%MOD;
                count++;
            }else {
                count = 0;
            }
        }
        return ans;


        
    }
}