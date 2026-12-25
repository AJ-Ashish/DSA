class Solution {
    public int GCD(int a, int b) {
        a = Math.abs(a); // handles negative value 
        b = Math.abs(b); // handles negative value
        while(b != 0) {
            int temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
    public int LCM(int a, int b, int gcd) {
        return (a/gcd) * b;
    }
    public List<Integer> replaceNonCoprimes(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        for(int i=n-1; i>=0; i--) {
            int num = nums[i];
            while(!st.isEmpty()) {
                int gcd = GCD(st.peek(), num);
                if(gcd > 1) {
                    int lcm = LCM(st.peek(), num, gcd);
                    st.pop();
                    num = lcm;
                }else {
                    break;
                }
            }
            st.push(num);
        }
        List<Integer> result = new ArrayList<>();
        while(!st.isEmpty()) {
            result.add(st.pop());
        }
        return result;
    }
}