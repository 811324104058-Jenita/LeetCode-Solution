class Solution {
    static String backspaceCompare(String s) {
        int n=s.length();
        char[]x=new char[n];
        int t=-1;
        for(int i=0;i<n;i++){
            char ch1=s.charAt(i);
            if(ch1>='a'&& ch1<='z'){
                t++;
                x[t]=ch1;
            }
            else{
                if(t>=0)
                t--;
            }
        }
        String r="";
        for(int i=0;i<=t;i++){
            r=r+x[i];
        }
        return r;
    }
     public boolean backspaceCompare(String s, String t) {
        return backspaceCompare(s).equals(backspaceCompare(t));
     }
}