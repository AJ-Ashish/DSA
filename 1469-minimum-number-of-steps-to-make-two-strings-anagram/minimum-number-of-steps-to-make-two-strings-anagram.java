class Solution {
    public int minSteps(String s, String t) {
        int[] freq = new int[26];
        for(char c : s.toCharArray()) {
            freq[c-'a']++;
        }

        int result = 0;
        for(char c : t.toCharArray()) {
            if(freq[c-'a'] == 0) {
                result++;
            } else {
                freq[c-'a']--;
            }
        }
        return result;
    }
}