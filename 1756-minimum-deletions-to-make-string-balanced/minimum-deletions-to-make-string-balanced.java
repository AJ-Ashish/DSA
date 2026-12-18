 // Approach 1 Stack 
// class Solution {
//     public int minimumDeletions(String s) {
//         int n = s.length();
//         int count = 0;
//         Stack<Character> st = new Stack<>();
//         for(char c : s.toCharArray()) {
//             if(!st.isEmpty() && c == 'a' && st.peek() == 'b') { //ba
//                 st.pop();
//                 count++;
//             }else {
//                 st.push(c);
//             }
//         }
//         return count;
//     }
// }

// class Solution {
//     // Approach 2 TC=O(n) & SC = O(n+n)
//     public int minimumDeletions(String s) {
//         int n = s.length();
//         int leftB[] = new int[n];
//         int rightA[] = new int[n];

//         int countB = 0;
//         for(int i=0; i<n; i++) {
//             char c = s.charAt(i);
//             leftB[i] = countB;
//             if(c == 'b') countB++;
//         }
//         int countA = 0;
//         for(int i=n-1; i>=0; i--) {
//             char c = s.charAt(i);
//             rightA[i] = countA;
//             if(c == 'a') countA++;
//         }
//         int minDeletion = Integer.MAX_VALUE;
//         for(int i=0; i<n; i++) {
//             minDeletion = Math.min(minDeletion, leftB[i] + rightA[i]);
//         }
//         return minDeletion==Integer.MAX_VALUE ? 0 : minDeletion;
//     }
// }


// Approach 3  SC=O(n) TC=O(n)
// class Solution {
//     public int minimumDeletions(String s) {
//         int n = s.length();
//         int rightA[] = new int[n];

//         int countA = 0;
//         for(int i=n-1; i>=0; i--) {
//             char c = s.charAt(i);
//             rightA[i] = countA;
//             if(c == 'a') countA++;
//         }
//         int minDeletion = Integer.MAX_VALUE;
//         int leftB = 0;
//         for(int i=0; i<n; i++) {
//             minDeletion = Math.min(minDeletion, leftB + rightA[i]);
//             if(s.charAt(i) == 'b') leftB++;
//         }
//         return minDeletion==Integer.MAX_VALUE ? 0 : minDeletion;
//     }
// }

// Approach 4 SC=O(1)
class Solution {
    public int minimumDeletions(String s) {
        int n = s.length();

        int rightA = 0;
        for (char c : s.toCharArray()) {
            if (c == 'a') rightA++;
        }

        int minDeletions = rightA; // Baseline: delete all 'a's
        int leftB = 0;
        for(int i=0; i<n; i++) {
            char c = s.charAt(i);
            if(c == 'a') {
                rightA--;
            }
            minDeletions = Math.min(minDeletions, leftB + rightA);
            if(s.charAt(i) == 'b') leftB++;
        }
        return minDeletions;
    }
}