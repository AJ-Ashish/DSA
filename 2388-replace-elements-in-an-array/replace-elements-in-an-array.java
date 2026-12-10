class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] ans = new int[n];

        for(int i=0; i<n; i++) {
            map.put(nums[i], i);
        }
        for(int[] operation : operations) {
            if(map.containsKey(operation[0]) ) {
                int idx = map.get(operation[0]);
                map.remove(operation[0]);
                map.put(operation[1], idx);
            }
        }
        for(int key : map.keySet()) {
            int idx = map.get(key);
            nums[idx] = key;
        }
        return nums;


    }
}