import java.util.*;
class Solution {
    public static int evalRPN(String[] tokens) {
        int n=tokens.length;
        int st[]=new int[n];
        int t=-1;
        for(int i=0;i<n;i++){
            String s=tokens[i];
            if(s.equals("+")|| s.equals("-")||s.equals("*")|| s.equals("/")){
                int b=st[t--];
                int c=st[t--];
                if(s.equals("+"))
                st[++t]=c+b;
               else if(s.equals("-"))
                st[++t]=c-b;
                else if(s.equals("*"))
                st[++t]=c*b;
                else
                st[++t]=c/b;
            }
            else{
                st[++t]=Integer.parseInt(s);
            }
        }
        return st[t];
    }
    public static void main(String [] args){
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       String [] tokens=new String[n];
       for(int i=0;i<n;i++){
        tokens[i]=sc.next();
       } 
       System.out.print(evalRPN(tokens));
    }
}