class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {
        int[] freq = new int[26];
        for(char c : s.toCharArray()) {
            freq[c-'a']++;
        }
        StringBuilder ans = new StringBuilder();
        
        // Start from largest character
        int i = 25;
        while(i >= 0) {
            if(freq[i] == 0) {
                i--;
                continue;
            }
            char c = (char)('a'+i);
            int use = Math.min(freq[i], repeatLimit);
            for(int j=0; j<use; j++) {
                ans.append(c);
            }
            freq[i] -= use;

            // If characters are still remaining,
            // find the next smaller character
            if(freq[i] > 0) {
                int j = i-1;
                while(j >= 0  && freq[j] == 0) {
                    j--;
                }
                if(j < 0) {
                    break;
                }
                // Append one smaller character as separator
                ans.append((char)('a'+j));
                freq[j]--;
            }
        } 
        return ans.toString();
    }
}