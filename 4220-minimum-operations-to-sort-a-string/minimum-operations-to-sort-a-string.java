class Solution {
    public int minOperations(String s) {
        int n = s.length();
        boolean sorted = true;
        char min = 'z';
        char max = 'a';

        // Find minimum, maximum and check sorted
        for(int i=0; i<n; i++) {
            char ch = s.charAt(i);

            min = (char)Math.min(min, ch);
            max = (char)Math.max(max, ch);

            if(i > 0 && s.charAt(i) < s.charAt(i-1) ) {
                sorted = false;
            }
        }
        // Already sorted 
        if(sorted) return 0;
        if(n == 2) return -1;
        if(s.charAt(0) == min || s.charAt(n-1) == max) {
            return 1;
        }
        // Check whether minimum or maximum exists in middle
        for(int i=1; i<n-1; i++) {
            if(s.charAt(i) == min || s.charAt(i) == max) {
                return 2;
            }
        }
        return 3;
    }
}