class Solution {
    public int minAddToMakeValid(String s) {
        int count = 0;
        int open = 0;
        int close = 0;
        for(char c : s.toCharArray()) {
            if(c =='(') open++;
            else close++;
            if(close > open) {
                count++;
                close--;
            }
        }
        return (open-close)+count;
    }
}