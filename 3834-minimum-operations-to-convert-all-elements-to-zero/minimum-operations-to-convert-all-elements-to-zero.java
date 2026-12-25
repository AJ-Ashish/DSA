class Solution {
    // TC = O(2*n) two time visiting every element
    // SC = O(n) for stack
    public int minOperations(int[] nums) {
        Stack<Integer> st = new Stack<>(); // Monotonic increasing stack
        int operations=0;

        for(int num : nums) {
            while(!st.isEmpty() && st.peek() > num) {
                st.pop();
            }
            if(num == 0) continue; // as ques said non-negative (0, 1, 2, 3....)
            if(st.isEmpty() || st.peek() < num) { //maintain increasing order 
                operations++;
                st.push(num);
            }
        }
        return operations;
        
    }
}