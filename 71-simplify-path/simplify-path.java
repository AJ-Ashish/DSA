class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        String[] parts = path.split("/");

        for(String part : parts) {
            // move to parent directory
            if(part.equals("..")) {
                if(!st.isEmpty()) st.pop();
                // ignore current directory and empty string
            }else if(part.equals(".") || part.equals("")){
                continue;
            }else { // valid directory name
                st.push(part);
            }
        }
        // ArrayList<String> list = new ArrayList<>();
        // while(!st.isEmpty()) {
        //     list.add(st.pop());
        //     list.add("/");
        // }
        StringBuilder ans = new StringBuilder();
        // for(int i=list.size()-1; i>=0; i--) {
        //     ans.append(list.get(i));
        // }

        for(String s : st) {
            ans.append("/");
            ans.append(s);
        }
        return ans.length() == 0 ? "/" : ans.toString();
    }
}