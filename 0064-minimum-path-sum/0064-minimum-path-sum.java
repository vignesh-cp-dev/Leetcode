import java.util.*;
class Solution {
    public int solve(int i,int j,int[][] grid,int[][] dp){
        if(i==0 && j==0) return grid[i][j];
        if(i<0 || j<0) return Integer.MAX_VALUE/2;
        if(dp[i][j]!=-1) return dp[i][j];
        int up=grid[i][j]+solve(i-1,j,grid,dp);
        int left=grid[i][j]+solve(i,j-1,grid,dp);
        return dp[i][j]=Math.min(up,left);
    }
    public int minPathSum(int[][] grid) {
    if(grid==null || grid.length==0 || grid[0].length==0) return 0;
    int m=grid.length;
    int n=grid[0].length;
    
    int[][] dp=new int[m][n];
    for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            dp[i][j]=-1;
        }
    }
    // my appraoch

    // dp[0][0]=grid[0][0];
    // for(int i=1;i<m;i++){
    //     dp[i][0]=dp[i-1][0]+grid[i][0];
    // }   
    // for(int j=1;j<n;j++){
    //     dp[0][j]=dp[0][j-1]+grid[0][j];
    // }
    // for(int i=1;i<m;i++){
    //     for(int j=1;j<n;j++){
    //         dp[i][j]=grid[i][j]+Math.min(dp[i-1][j],dp[i][j-1]);
    //     }
    // }
    // return dp[m-1][n-1];


    // recursive
   return solve(m-1,n-1,grid,dp);
    }
}