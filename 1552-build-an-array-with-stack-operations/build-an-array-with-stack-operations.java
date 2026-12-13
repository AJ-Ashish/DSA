class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> list = new ArrayList<>();
        
        Stack<Integer> st = new Stack<>();

        int i=0;
        int stream = 1;
        while(stream <= n && i < target.length) {
            st.push(stream);
            list.add("Push");
            if(st.peek() != target[i]) {
                st.pop();
                list.add("Pop");
            }else {
                i++;
            }
            stream++;
        }
        return list;


    }
}