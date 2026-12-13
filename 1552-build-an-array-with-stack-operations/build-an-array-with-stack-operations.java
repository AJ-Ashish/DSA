class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> list = new ArrayList<>();
        
        // Stack<Integer> st = new Stack<>();
        int idx = 0;
        for(int i=1; i<=n && idx < target.length; i++) {
            list.add("Push");
            if(i != target[idx]) {
                list.add("Pop");
            } else {
                idx++;
            }
        }
        return list;

    }
}