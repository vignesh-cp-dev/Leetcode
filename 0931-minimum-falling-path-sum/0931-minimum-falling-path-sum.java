import java.util.*;
class Solution {
    public int minFallingPathSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
    int n=matrix.length;
    int[][] dp=new int[n][n];
    
    for(int i=0;i<n;i++){
        dp[0][i]=matrix[0][i];
    }
    for(int i=1;i<n;i++){
        for(int j=0;j<n;j++){
        int bestprev=dp[i-1][j];
        if(j>0){
            bestprev=Math.min(bestprev,dp[i-1][j-1]);
        }
        if(j+1<n){
            bestprev=Math.min(bestprev,dp[i-1][j+1]);
        }
        dp[i][j]=bestprev+matrix[i][j];
        }
    }
    int min=dp[n-1][0];
    for(int i=1;i<n;i++){
        min=Math.min(min,dp[n-1][i]);
    }
    return min;
    

    }
}