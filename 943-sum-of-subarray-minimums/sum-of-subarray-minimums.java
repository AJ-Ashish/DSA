class Solution {
    // - Time: O(n)
    // - Space: O(n)   
    public static int[] getNSL(int[] arr, int n) {
        int[] NSL = new int[n];

        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++) {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            NSL[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return NSL;
    }
    public static int[] getNSR(int[] arr, int n) {
        int[] NSR = new int[n];

        Stack<Integer> st = new Stack<>();
        for(int i=n-1; i>=0; i--) {
            while(!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            NSR[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return NSR;
    }
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int MOD = 1000000007;
        // Nearest smaller to Left
        // Nearest smaller to Right

        int NSL[] = getNSL(arr,n);
        int NSR[] = getNSR(arr,n);

        long sum = 0;
        for(int i=0; i<n; i++) {
            long l = i - NSL[i];
            long r = NSR[i]-i;
            long totalWays = l * r;
            long totSum = (long) arr[i] * totalWays;
            sum = (sum  + totSum) % MOD;
        }
        return (int)sum;
    }
}