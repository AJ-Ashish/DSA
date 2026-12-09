class Solution {
    public int calculate(String s) {
        Stack<Integer> st = new Stack();
        int number = 0;
        int result = 0;
        int sign = 1;

        for(char c : s.toCharArray()) {
            if(Character.isDigit(c)) {
                number = number * 10 + (c - '0');
            }else if(c == '+') {
                result += (number * sign);
                number = 0;
                sign = 1;
            }else if(c == '-') {
                result += (number * sign);
                number = 0;
                sign = -1;
            }else if(c =='(') {
                st.push(result);
                st.push(sign);
                result = 0;
                sign = 1;
            }else if(c == ')') {
                result += (number * sign);
                number = 0;
                result *= st.pop();
                result += st.pop();
            }
        }
        result += (number*sign);
        return result;
    }
}