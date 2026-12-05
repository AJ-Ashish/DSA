class Solution {
    public int longestValidParentheses(String s) {
        int n = s.length();

        int open = 0;
        int close = 0;

        int result = 0;
        // Left to right
        for(int i=0; i<n; i++) {
            char c = s.charAt(i);
            if(c == '(') {
                open++;
            }else {
                close++;
            }

            if(open == close) {
                result = Math.max(result, open+close);
            }else if(close > open){
                open = 0;
                close = 0;
            }
        }
        open = 0;
        close = 0;
        // Right to Left
        for(int i=n-1; i>0; i--) {
            char c = s.charAt(i);
            if(c == '(') {
                open++;
            }else {
                close++;
            }

            if(open == close) {
                result = Math.max(result, open+close);
            }else if(open > close){
                open = 0;
                close = 0;
            }
        }
        return result;
        
    }
}