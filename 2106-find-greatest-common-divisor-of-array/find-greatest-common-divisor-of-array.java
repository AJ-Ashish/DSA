class Solution {
    // gcd(a, b) -> gcd(a-b, b)
    // when a > b
    // gcd(a, b) -> gcd(b, a% b) when b becomes 0 return 


    // O(log(min(a,b))) for gcd
    public int gcd(int a, int b) {  // min = a , max = b
        while(b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    // TC = O(n * log(min(a,b))) overall 
    public int findGCD(int[] nums) {
        int min = Integer.MAX_VALUE; 
        int max = Integer.MIN_VALUE;

        for(int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        } 

        return gcd(max, min);

    }
}