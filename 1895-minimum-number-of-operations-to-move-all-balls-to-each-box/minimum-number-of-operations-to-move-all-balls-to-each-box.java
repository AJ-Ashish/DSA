class Solution {
    public int[] minOperations(String boxes) {
        int n = boxes.length();
        int[] ans = new int[n];

        List<Integer> list = new ArrayList<>(); //index of 1 [2, 4, 5]
        for(int i=0; i<n; i++) {
            if(boxes.charAt(i) == '1') {
                list.add(i);
            }
        }

        for(int i=0; i<n; i++) {
            int operation = 0;
            for(int j=0; j<list.size(); j++) {
                if(list.get(j) == i) continue;
                operation += (Math.abs(list.get(j)-i));
            }
            ans[i] = operation;
        }
        return ans;
    }
}