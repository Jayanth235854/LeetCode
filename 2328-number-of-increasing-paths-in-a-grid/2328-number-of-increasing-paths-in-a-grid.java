class Solution {
    int[][]dp;
    int mod=1000000007;
    public int countPaths(int[][] grid) {
        int m=grid.length,n=grid[0].length;
        dp=new int[m][n];
        int sum=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                sum= (sum+help(i,j,-1,grid))%mod;
            }
        }
        return sum;
    }
    public int help(int i, int j, int prev, int[][] grid){
        int m=grid.length, n=grid[0].length;
        if(i<0 || i>=m || j<0 || j>=n || grid[i][j]<=prev) return 0;
        if(dp[i][j]!=0) return dp[i][j];
        int left=help(i,j-1,grid[i][j],grid);
        int right=help(i,j+1,grid[i][j],grid);
        int up=help(i-1,j,grid[i][j],grid);
        int down=help(i+1,j,grid[i][j],grid);
        return dp[i][j]=(1+left+right+up+down)%mod;
    }
}