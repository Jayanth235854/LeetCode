class Solution {
    String s1,s2;
    int[][]dp;
    public int minDistance(String word1, String word2) {
        int m=word1.length(),n=word2.length();
        dp=new int[m+1][n+1];
        for(int[] arr:dp)Arrays.fill(arr,-1);
        s1=word1; s2=word2;
        return help(m,n);
    }
    public int help(int i, int j){
        if(i>=0 && j>=0 && dp[i][j]!=-1) return dp[i][j];
        if(i==0)return j;
        if(j==0)return i;
        if(s1.charAt(i-1)==s2.charAt(j-1))return dp[i][j]=help(i-1,j-1);
        int iop=1+help(i,j-1);
        int dop=1+help(i-1,j);
        int rop=1+help(i-1,j-1);
        return dp[i][j]=Math.min(iop,Math.min(dop,rop));
    }
}