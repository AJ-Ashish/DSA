class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(String token : tokens) {
            if(!"+-*/".contains(token)) {
                st.push(Integer.parseInt(token));
            }else {
                int num2 = st.pop();
                int num1 = st.pop();
                if(token.equals("+")) {
                    st.push(num1+num2);
                }else if(token.equals("-")) {
                    st.push(num1-num2);
                }else if(token.equals("*")) {
                    st.push(num1*num2);
                }else {
                    st.push(num1/num2);
                }
            }
        }
        return st.pop();
    }
}