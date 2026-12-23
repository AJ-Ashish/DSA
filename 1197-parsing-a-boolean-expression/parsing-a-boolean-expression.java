class Solution {
    public boolean parseBoolExpr(String expression) {
        boolean isFalse = false;
        boolean isTrue = false;
        Stack<Character> st = new Stack<>();
        
        for(char c : expression.toCharArray()) {
            if(c == ')') {
                while(st.peek() != '(') {
                    if(st.peek() == 'f') {
                        isFalse = true;
                    }else if(st.peek() == 't') {
                        isTrue = true;
                    }
                    st.pop();
                }
                st.pop();
                if(st.peek() == '&') {
                    st.pop();
                    if(isFalse) {
                        st.push('f');
                    }else {
                        st.push('t');
                    }
                }else if(st.peek() == '|') {
                    st.pop();
                    if(isTrue) {
                        st.push('t');
                    }else {
                        st.push('f');
                    }
                }else if(st.peek() == '!') {
                    st.pop();
                    if(isTrue) st.push('f');
                    else st.push('t');
                }
                isFalse = false;
                isTrue = false;
            }else {
                st.push(c);
            }
        }
        return st.peek() =='f' ? false : true;
    }
}