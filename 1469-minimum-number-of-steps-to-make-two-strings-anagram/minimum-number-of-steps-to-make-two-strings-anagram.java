class Solution {
    public int minSteps(String s, String t) {
        int n = s.length();
        int[] freq = new int[26];
        for(int i=0; i<n; i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            freq[c1-'a']++;
            freq[c2-'a']--;
        }
        int result = 0;
        for(int i=0; i<freq.length; i++) {
            result += Math.max(0, freq[i]);
        }
        return result;
    }
}