class Solution {
    public int[] sortJumbled(int[] mapping, int[] nums) {
        int[][] arr = new int[nums.length][2];

        for(int i=0; i<nums.length; i++) {  // O(n)
            int num = nums[i];
            int newNum = 0;
            String s = String.valueOf(num);
            for(char c : s.toCharArray()) {
                int idx = c-'0';
                newNum = newNum * 10 + mapping[idx];
            }
            arr[i][0] = i;
            arr[i][1] = newNum;
        }
        Arrays.sort(arr, (a,b) -> {
            if(a[1] == b[1]) {
                return Integer.compare(a[0], b[0]);
            }else {
                return Integer.compare(a[1], b[1]);
            }
        });

        int[] result = new int[nums.length];

        for(int i=0; i<arr.length; i++) {
            result[i] = nums[arr[i][0]];
        }
        return result;
     }
}