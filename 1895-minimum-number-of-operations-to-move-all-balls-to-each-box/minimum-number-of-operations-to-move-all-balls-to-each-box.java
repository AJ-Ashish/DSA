class Solution {
    public int[] minOperations(String boxes) {
        int n = boxes.length();
        int[] ans = new int[n];
        // Left to Right

        int cummVal = 0;
        int cummValSum = 0;
        for(int i=0; i<n; i++) {
            ans[i] += cummValSum;
            if(boxes.charAt(i) == '1') {
                cummVal++;
            }
            cummValSum += cummVal;
        }

        cummVal = 0;
        cummValSum = 0;
        // RIght to left 
        for(int i=n-1; i>=0; i--) {
            ans[i] += cummValSum;
            if(boxes.charAt(i) == '1') {
                cummVal++;
            }
            cummValSum += cummVal;
        }
        return ans;
    }
}