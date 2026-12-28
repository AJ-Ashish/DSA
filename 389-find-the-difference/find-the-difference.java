class Solution {
    // O(n) and O(1)
    public char findTheDifference(String s, String t) {
        // ASCII Sum Difference
        int diff = 0;
        for(int i=0; i<s.length(); i++) {
            diff +=  t.charAt(i) - s.charAt(i);
        }
        diff += t.charAt(t.length()-1);
        return (char)diff;
        
    }
}