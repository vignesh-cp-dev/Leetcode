import java.util.*;
class Solution {
    public int maxProfit(int[] prices) {
    if(prices==null || prices.length==0) return 0;
    int n=prices.length;
    int[] dp=new int[n];
    dp[0]=0;
    int mincost=prices[0];
    for(int i=1;i<n;i++){
      dp[i]=Math.max(prices[i]-mincost,dp[i-1]);
     mincost=Math.min(mincost,prices[i]);
    }   
    return dp[n-1];
    }
}