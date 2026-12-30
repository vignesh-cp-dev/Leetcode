import java.util.*;
class Solution {
    // recursive memoization
    // public int solve(List<List<Integer>> triangle,int i,int j,Integer[][] dp){
    //     if(i==triangle.size()-1) return triangle.get(i).get(j);
    //     if(dp[i][j]!=null) return dp[i][j];
    //     int down=triangle.get(i).get(j)+solve(triangle,i+1,j,dp);
    //     int diag=triangle.get(i).get(j)+solve(triangle,i+1,j+1,dp);
    //     return dp[i][j]=Math.min(down,diag);
    // }

    public int minimumTotal(List<List<Integer>> triangle) {
        if (triangle == null || triangle.isEmpty()) {
            return 0;
        }
        // tabulation
    int n=triangle.size();
   Integer[][] dp = new Integer[n][n];
    for(int j=0;j<n;j++){
        dp[n-1][j]=triangle.get(n-1).get(j);
    }   
     for(int i=n-2;i>=0;i--){
        for(int j=i;j>=0;j--){
        // int down=triangle.get(i).get(j)+dp[i+1][j];
        // int diag=triangle.get(i).get(j)+dp[i+1][j+1];
        // dp[i][j]=Math.min(down,diag);
        
        dp[i][j]=triangle.get(i).get(j)+Math.min(dp[i+1][j],dp[i+1][j+1]);
        }
    }
    return dp[0][0];

    }
}