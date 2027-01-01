class Solution {
    public int gcd(int a, int b) {
        while(b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
    // TC = O(log(min a,b) + root gcd)
    public int commonFactors(int a, int b) {
        int gcd = gcd(a,b);  //gcd of 12 and 6 is 6 now count of factor of 6 is ans 
        int count = 0;
        for(int i=1; i*i <= gcd; i++) {  // 1, 2
            if(gcd%i == 0) { //1
                count++;
                if(i != gcd/i) { //For i = 1, factors are 1 and 6.
                    count++; //For i = 2, factors are 2 and 3.
                }
            }
        }
        return count;
    }
}