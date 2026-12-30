import java.util.*;
class Solution {
    public int solve(int i,int buy,int[] prices,int[][] dp){
        if(i==prices.length) return 0;
        if(dp[i][buy]!=-1) return dp[i][buy];
        int profit;
        if(buy==1){
            int take=-prices[i]+solve(i+1,0,prices,dp);
            int nottake=solve(i+1,1,prices,dp);
            profit=Math.max(take,nottake);
        }
        else{
            int sell=prices[i]+solve(i+1,1,prices,dp);
            int notsell=solve(i+1,0,prices,dp);
            profit=Math.max(sell,notsell);
        }
        dp[i][buy]=profit;
        return profit;
    }
    public int maxProfit(int[] prices) {
    if(prices==null || prices.length==0) return 0;
    int n=prices.length;
    int[][] dp=new int[n][2];
    for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
    return solve(0,1,prices,dp);
    }
}