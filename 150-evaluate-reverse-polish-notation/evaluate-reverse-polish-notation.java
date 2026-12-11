class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(String s : tokens) {
            if(!s.equals("+") && !s.equals("-") && !s.equals("*") && !s.equals("/")) {
                st.push(Integer.parseInt(s));
            }else {
                int num1 = st.pop();
                int num2 = st.pop();
                if(s.equals("+")) {
                    st.push(num1+num2);
                }else if(s.equals("-")) {
                    st.push(num2-num1);
                }else if(s.equals("*")) {
                    st.push(num1*num2);
                }else {
                    st.push(num2/num1);
                }
            }
        }
        return st.pop();
    }
}