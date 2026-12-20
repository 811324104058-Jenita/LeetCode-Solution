class Solution {
    public String simplifyPath(String path) {
        String[] parts = path.split("/");
        Stack<String> st = new Stack<>();
        for (String p : parts) {
            if (p.equals("") || p.equals(".")) continue;
            if (p.equals("..")) {
                if (!st.isEmpty()) st.pop();
            } else {
                st.push(p);
            }
        }
        String res = "";
        for (String s : st) res += "/" + s;
        return res.length() == 0 ? "/" : res;
    }
}