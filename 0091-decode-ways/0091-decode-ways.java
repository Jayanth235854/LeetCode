class Solution {
    int[] dp;
    public int numDecodings(String s) {
        dp=new int[s.length()];
        return help(0,s);
    }
    public int help(int i,String s){
        int n=s.length();
        if(i==n) return 1;
        char ch=s.charAt(i);
        if(ch=='0') return 0;
        if(dp[i]!=0)return dp[i];
        int res=help(i+1,s);
        if(i<n-1 &&(ch=='1' || ch=='2' && s.charAt(i+1)<'7')){
            res+=help(i+2,s);
        }
        return dp[i]=res;
    }
}