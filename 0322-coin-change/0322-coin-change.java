import java.util.*;
class Solution {
    private static final int INF = (int) 1e9;
    public int solve(int[] coins,int ind,int target,Integer[][] dp){
    if(ind==0){
        if(target%coins[0]==0) return target/coins[0];
        return INF;
    }
    if(dp[ind][target]!=null) return dp[ind][target];
    int nottake=solve(coins,ind-1,target,dp);
    int take=INF;
    if(coins[ind]<=target){
        take=1+solve(coins,ind,target-coins[ind],dp);
    }  
    return dp[ind][target]=Math.min(take,nottake);
    }
    public int coinChange(int[] coins, int amount) {
    int n=coins.length;  
    Integer[][] dp=new Integer[n][amount+1];
    int ans=solve(coins,n-1,amount,dp);
    return ans>=INF?-1:ans;
    }
}