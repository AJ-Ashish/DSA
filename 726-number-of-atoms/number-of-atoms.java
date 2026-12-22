class Solution {
    public String countOfAtoms(String formula) {
        Stack<Map<String,Integer>> stack = new Stack<>();
        stack.push(new TreeMap<>());

        int i = 0; 
        int n = formula.length();
        while(i < n) {
            char ch = formula.charAt(i);

            if(ch == '(') {
                stack.push(new TreeMap<>());
                i++;
            }else if(ch ==')') {
                Map<String, Integer> curr = stack.pop();
                i++;

                int num = 0;
                while(i < n && Character.isDigit(formula.charAt(i))) {
                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }
                if( num == 0) num = 1;
                for(String atom : curr.keySet()) {
                    stack.peek().put(atom, stack.peek().getOrDefault(atom, 0)+curr.get(atom)*num);
                }
            }else {
                int start = i;
                i++;
                while(i < n && Character.isLowerCase(formula.charAt(i)) ) {
                    i++;
                }
                String atom = formula.substring(start, i);

                int num = 0;
                while(i <  n && Character.isDigit(formula.charAt(i)) ) {
                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }
                if(num == 0) num = 1;
                stack.peek().put(atom, stack.peek().getOrDefault(atom, 0)+num);
            }
        }
        StringBuilder ans = new StringBuilder();
        for(String atom : stack.peek().keySet()) {

            int count = stack.peek().get(atom);
            ans.append(atom);
            if(count > 1) {
                ans.append(count);
            }
        }
        return ans.toString();
    }
}