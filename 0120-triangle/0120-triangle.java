import java.util.*;
class Solution {
    public int solve(List<List<Integer>> triangle,int i,int j,Integer[][] dp){
        if(i==triangle.size()-1) return triangle.get(i).get(j);
        if(dp[i][j]!=null) return dp[i][j];
        int down=triangle.get(i).get(j)+solve(triangle,i+1,j,dp);
        int diag=triangle.get(i).get(j)+solve(triangle,i+1,j+1,dp);
        return dp[i][j]=Math.min(down,diag);
    }

    public int minimumTotal(List<List<Integer>> triangle) {
        if (triangle == null || triangle.isEmpty()) {
            return 0;
        }
    int n=triangle.size();
   Integer[][] dp = new Integer[n][n];
    return solve(triangle,0,0,dp);

    }
}