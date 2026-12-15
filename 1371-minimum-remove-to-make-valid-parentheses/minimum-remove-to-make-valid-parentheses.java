class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();

        int i = 0;
        while(i < n && arr[i] != '(') {
            if(arr[i] == ')') {
                arr[i] = '$';
            }
            i++;
        }
        int j = n-1;
        while(j >= 0 && arr[j] != ')') {
            if(arr[j] == '(') {
                arr[j] = '$';
            }
            j--;
        }
        int open = 0;
        int close = 0;
        // Left to right
        for(int k=i; k<=j; k++) {
            if(arr[k] == '(') {
                open++;
            }else if(arr[k] == ')'){
                close++;
                if(close > open) {
                    arr[k] = '$';
                    close--;
                }
            }
        }
        open = close = 0;
        // right to left 
        for(int k=j; k>=i; k--) {
            if(arr[k] == '(') {
                open++;
                if(open > close) {
                    arr[k] = '$';
                    open--;
                }
            }else if(arr[k] == ')'){
                close++;
            }
        }
        StringBuilder result = new StringBuilder();
        for(int k=0; k<n; k++) {
            if(arr[k] == '$') continue;

            result.append(arr[k]);
        }
        return result.toString();
    }
}