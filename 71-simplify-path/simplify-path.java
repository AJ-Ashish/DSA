class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        String[] directory = path.split("/");

        for(String d : directory) {
            if(d.equals("..")) {
                if(!st.isEmpty()) st.pop();
            }else if(d.equals(".") || d.equals("")){
                continue;
            }else {
                st.push(d);
            }
        }
        ArrayList<String> list = new ArrayList<>();
        while(!st.isEmpty()) {
            list.add(st.pop());
            list.add("/");
        }
        StringBuilder ans = new StringBuilder();
        for(int i=list.size()-1; i>=0; i--) {
            ans.append(list.get(i));
        }
        return ans.length() == 0 ? "/" : ans.toString();
    }
}