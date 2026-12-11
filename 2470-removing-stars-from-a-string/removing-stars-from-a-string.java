// class Solution {
//     public String removeStars(String s) {
//         Stack<Character> st = new Stack<>();

//         for(char c : s.toCharArray()) {
//             if(c == '*') {
//                 st.pop();
//             }else {
//                 st.push(c);
//             }
//         }
//         StringBuilder result = new StringBuilder();
//         while(!st.isEmpty()) {
//             result.append(st.pop()); 
//         }
//         return result.reverse().toString();
//     }
// }

class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();

        for(char c : s.toCharArray()) {
            if(c == '*') {
                sb.deleteCharAt(sb.length()-1);
            }else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}