class Solution {
    public String removeKdigits(String num, int k) {

        if(num.length() == k ) return "0";
      
        Stack<Character> st = new Stack<>();
        // all char are fisited at most 2 times TC O(2*n) and SC=O(n)

        for(int i=0; i<num.length(); i++) {
            char digit = num.charAt(i);
            
            while(!st.isEmpty() && st.peek() > digit && k > 0) {
                st.pop();
                k--;
            }
            st.push(digit);
        }
        while(k > 0) {
            st.pop();
            k--;
        }
        // construct ans 
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()) {
            ans.append(st.pop());
        }
        ans.reverse();
        // Remove leading zeros
        int i=0;
        while(i < ans.length() && ans.charAt(i) == '0'){
            i++;
        }
        String result = ans.substring(i);

        return result.isEmpty() ? "0" : result;
    }
}