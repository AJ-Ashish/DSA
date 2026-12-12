class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int i= 0; i<asteroids.length; i++) {
            int asteroid = asteroids[i];
            if(st.isEmpty() || st.peek() < 0) {
                st.push(asteroid);
                continue;
            }
            if(asteroid < 0) {
                if(st.peek() == Math.abs(asteroid)) {
                    st.pop();
                }else if(st.peek() > Math.abs(asteroid)){
                    continue;
                }else {
                    while(!st.isEmpty() && st.peek() > 0 && st.peek() < Math.abs(asteroid)) {
                        st.pop();
                    }
                    if(st.isEmpty()) {
                        st.push(asteroid);
                    }else if(st.peek() < 0) {
                        st.push(asteroid);
                        continue;
                    }else if(st.peek() == Math.abs(asteroid)) {
                        st.pop();
                    }
                }
            }else {
                st.push(asteroid);
            }
        }
        int[] ans = new int[st.size()];
        int i = 0;
        for(int s : st) {
            ans[i++] = s;
        }
        return ans;
    }
}