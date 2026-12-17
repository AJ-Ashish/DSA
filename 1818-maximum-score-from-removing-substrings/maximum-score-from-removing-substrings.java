class Solution {
    public int maximumGain(String s, int x, int y) {
        String str;
        if(x > y) {
            str = "ab";
        }else {
            str = "ba";
        }
        int n = s.length();
        Stack<Character> stack = new Stack<>();
        int point = 0;

        for(int i=n-1; i>=0; i--) {
            char c = s.charAt(i);
            if(stack.isEmpty()) {
                stack.push(c);
            }else {
                if(("" + c+stack.peek()).equals(str)) {
                    stack.pop();
                    point += str.equals("ab") ? x : y;
                }else {
                    stack.push(c);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        String str2;
        if(str.equals("ab")) {
            str2 = "ba";
        }else {
            str2 = "ab";
        }
        for(int i=sb.length()-1; i>=0; i--) {
            char c = sb.charAt(i);
            if(stack.isEmpty()) {
                stack.push(c);
            }else {
                if(("" + c+stack.peek()).equals(str2)) {
                    stack.pop();
                    point += str2.equals("ab") ? x : y;
                }else {
                    stack.push(c);
                }
            }
        }
        return point;

    }
}