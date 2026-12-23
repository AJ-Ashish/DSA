class Solution {
    int[] getNSL(int[] height) {
        Stack<Integer> st = new Stack<>(); //stores index
        int n = height.length;
        int[] NSL = new int[n];

        for(int i=0; i<n; i++) {
            if(st.isEmpty()) {
                NSL[i] = -1;
            }else {
                while(!st.isEmpty() && height[st.peek()] >= height[i]) {
                    st.pop();
                }
                if(st.isEmpty()) {
                    NSL[i] = -1; //index
                }else {
                    NSL[i] = st.peek(); //index
                } 
            }
            st.push(i);
        }
        return NSL;
    }
    int[] getNSR(int[] height) {
        Stack<Integer> st = new Stack<>(); //index store krega 
        int n = height.length;
        int[] NSR = new int[n];

        for(int i=n-1; i>=0; i--) {
            if(st.isEmpty()) {
                NSR[i] = n; //index
            }else {
                while(!st.isEmpty()  && height[st.peek()] >= height[i]) {
                    st.pop();
                }
                if(st.isEmpty()) {
                    NSR[i] = n; //index
                }else {
                    NSR[i] = st.peek(); //index
                }
            }
            st.push(i);
        }
        return NSR;
    }
    public int findMaxArea(int[] height) {
        // width  - find NSL and NSR (next smaller to left and right)
        // height -Given

        int[] NSL = getNSL(height);
        int[] NSR = getNSR(height);

        int maxArea = Integer.MIN_VALUE;
        for(int i=0; i<NSL.length; i++) {
            int width = NSR[i]-NSL[i] - 1;
            int area = width * height[i];
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
    public int maximalRectangle(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] height = new int[cols];

        for(int i=0; i<cols; i++) {
            height[i] = matrix[0][i] == '1' ? 1 : 0;
        }
        int maxArea = findMaxArea(height);  

        for(int row=1; row<rows; row++) {
            for(int col=0; col<cols; col++) {
                if(matrix[row][col] == '1') {
                    height[col] += 1;
                }else {
                    height[col] = 0; 
                }
            }
            maxArea = Math.max(maxArea, findMaxArea(height));
        }
        return maxArea;
    }
}