class Solution {
    public long countSubstrings(String s, char c) {
        long substring = 0;
        int count = 0;
        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i) == c) {
                substring = substring + 1 + count;
                count++;
            }
        }
        return substring;
    }
}