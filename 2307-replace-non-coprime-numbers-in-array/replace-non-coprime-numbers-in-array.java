// Time Complexity: O(N log(max(A))  same as O(Nlog(min(a,b))), where (N) is the length of nums. A is the maximum value in nums Even with the nested while loop, each element is pushed onto result once and popped at most once, making the stack operations (O(N)) amortized, multiplied by O(log(max(A)) for the Euclidean GCD algorithm.

// O(N log(max(A))

// • Space Complexity: (O(N)) auxiliary space for the result list (or (O(1)) extra space if excluding the output list).
// TC = O(log(min(a,b)))


class Solution {
    public int GCD(int a, int b) {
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
        List<Integer> result = new ArrayList<>(); // use list as a stack
        for(int i=0; i<n; i++) {
            int num = nums[i];
            while(!result.isEmpty()) {
                int prev = result.get(result.size()-1);
                int gcd = GCD(prev, num);
                if(gcd > 1) {
                    result.remove(result.size()-1);
                    num = LCM(prev, num, gcd);
                }else {
                    break;
                }
            }
            result.add(num);
        }
        
        return result;
    }
}