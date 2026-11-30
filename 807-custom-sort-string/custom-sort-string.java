class Solution {
    // TC = O(n+m) SC =O(1)
    public String customSortString(String order, String s) {
        StringBuilder sb = new StringBuilder();
        int[] freq = new int[26];

        // Count frequencies in s
        for(int c : s.toCharArray()) {   // O(200)
            freq[c-'a']++;
        }
        // Append characters in the custom order
        for(char c : order.toCharArray()) { // O(26)
            while(freq[c-'a'] > 0) {
                sb.append(c);
                freq[c-'a']--;
            }
        }
        // Append remaining characters not present in order
        for(int i=0; i<26; i++) { // O(26)
            while(freq[i] > 0) {
                sb.append((char) (i + 'a'));
                freq[i]--;
            }
        }
        return sb.toString();
    }
}