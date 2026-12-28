class Solution {
    // - 1 bulb for 3 dark positions.
    // - 2 bulbs for 6 dark positions.
    // - 3 bulbs for 7 dark positions.
    // bulbs = ceil of len/3
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];

        for(int i=0; i<n; i++) {
            if(lights[i] > 0 ) {
                int l = Math.max(0, i-lights[i]);
                int r = Math.min(n-1, i+lights[i]);
                diff[l]++;
                diff[r+1]--;
            }
        }
        // find consecutive dark segments 
        int sum = 0; //cummSum
        int ans = 0; 
        int len = 0;

        for(int i=0; i<n; i++) {
            sum += diff[i];

            if(sum == 0) {
                // curr position is dark
                len++;
            }else {
                // End of a dark segment
                ans += (len+2)/3;  //ceil of len/3
                len = 0;
            }
        }
        ans += (len+2)/3;
        return ans;
    }
}