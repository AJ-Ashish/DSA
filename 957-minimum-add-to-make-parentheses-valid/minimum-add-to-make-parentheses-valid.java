class Solution {
    public int minAddToMakeValid(String s) {
        int moves = 0;
        int open = 0;
        for(char c : s.toCharArray()) {
            if(c =='(') open++;
            else{
                if(open>0) open--;
                else {
                    moves++;
                }
            }
        }
        return moves+open;
    }
}