class Solution {
    // TC & SC = O(n)
    public String robotWithString(String s) {
        int n = s.length();
        char[] minCharToRight = new char[n];
        minCharToRight[n-1] = s.charAt(n-1);
        // suffix minimum array
        for(int i=n-2; i>=0; i--) {
            minCharToRight[i] =(char)Math.min(s.charAt(i), minCharToRight[i+1]);
        }

        StringBuilder t = new StringBuilder(); //monotonic stack
        StringBuilder paper = new StringBuilder();
        for(int i=0; i<n; i++) {
            char c = s.charAt(i);
            t.append(c);
            char minChar = i+1<n ? minCharToRight[i+1] : minCharToRight[i];
            while(t.length() > 0 && t.charAt(t.length()-1) <= minChar) {
                paper.append(t.charAt(t.length()-1));
                t.deleteCharAt(t.length()-1);
            }
        }
        while(t.length() > 0) {
            paper.append(t.charAt(t.length()-1));
            t.deleteCharAt(t.length()-1);
        }
        return paper.toString();
    }
}