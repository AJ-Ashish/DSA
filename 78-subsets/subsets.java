class Solution {
    // - Time: O(n * 2^n)
    // - Auxiliary space: O(n) recursion stack and temporary list.
    // - Output space: O(n * 2^n) We store 2^n subsets, and each subset can take up to (at most) O(n) space.
    public static void backtrack(int[] nums, int idx, List<Integer> temp, List<List<Integer>> result) {
        if(idx == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }
        backtrack(nums, idx+1, temp, result);
        temp.add(nums[idx]);
        backtrack(nums, idx+1, temp, result);
        temp.remove(temp.size()-1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }
}