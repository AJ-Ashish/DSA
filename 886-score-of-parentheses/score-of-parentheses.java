class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> st = new Stack<>();

        for(char c : s.toCharArray()) {
            if(c == '(') { // -1 represent '('
                st.push(-1);
            }else {
                int currScore = 0;
                while(st.peek() != -1) {
                    currScore += st.pop();
                }
                st.pop();
                if(currScore == 0) {
                    st.push(1);
                }else {
                    st.push(currScore * 2);
                }
            }
        }
        int score = 0;
        while(!st.isEmpty()) {
            score += st.pop();
        }
        return score;
    }
}