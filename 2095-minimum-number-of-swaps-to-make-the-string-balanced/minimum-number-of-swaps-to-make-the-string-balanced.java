class Solution {
    public int minSwaps(String s) {
        char[] arr = s.toCharArray();
        int j=arr.length-1;

        int open = 0;
        int close = 0;
        int operation = 0;
        for(int i=0; i<arr.length; i++) {
            if(arr[i] == '[') {
                open++;
            }else {
                close++;
            }
            if(close > open) {
                while(arr[j] != '[') {
                    j--;
                }
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                operation++;
                close--;
                open++;
            }
        }
        return operation;
    }
}