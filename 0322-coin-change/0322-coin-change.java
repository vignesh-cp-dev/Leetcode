import java.util.*;
class Solution {
    private static final int INF = (int) 1e9;
    // public int solve(int[] coins,int ind,int target,Integer[][] dp){
    // if(ind==0){
    //     if(target%coins[0]==0) return target/coins[0];
    //     return INF;
    // }
    // if(dp[ind][target]!=null) return dp[ind][target];
    // int nottake=solve(coins,ind-1,target,dp);
    // int take=INF;
    // if(coins[ind]<=target){
    //     take=1+solve(coins,ind,target-coins[ind],dp);
    // }  
    // return dp[ind][target]=Math.min(take,nottake);
    // }
    public int coinChange(int[] coins, int amount) {
    int n=coins.length;  
    // Integer[][] dp=new Integer[n][amount+1];

    int[][] dp=new int[n][amount+1];

for (int t = 0; t <= amount; t++) {
            if (t % coins[0] == 0) dp[0][t] = t / coins[0];
            else dp[0][t] = INF;
        }
    for(int i=1;i<n;i++){
        for(int t=0;t<=amount;t++){
            int nottake=dp[i-1][t];
            int take=INF;
            if(coins[i]<=t){
                take=1+dp[i][t-coins[i]];
            }
            dp[i][t]=Math.min(take,nottake);
        }
    }
    int ans=dp[n-1][amount];
    return ans>=INF?-1:ans;
    }
}