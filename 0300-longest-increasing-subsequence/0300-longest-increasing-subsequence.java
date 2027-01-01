import java.util.*;
class Solution {

    // recursive memoization
    // public int solve(int[] nums,int i,int prev,Integer[][] dp){
    //     if(i==nums.length){
    //      return 0;   
    //     }
    //     if(dp[i][prev+1]!=null) return dp[i][prev+1];
    // int nottake=0+solve(nums,i+1,prev,dp);
    // int take=0;
    // if(prev==-1 || nums[i]>nums[prev]){
    //     take=1+solve(nums,i+1,i,dp);
    // }
    // return dp[i][prev+1]=Math.max(take,nottake);
    // }
    public int lengthOfLIS(int[] nums) {
    int n=nums.length;
    // Integer[][] dp=new Integer[n][n+1];
    int[][] dp=new int[n+1][n+1];
    for(int i=n-1;i>=0;i--){
        for(int previdx=i-1;previdx>=-1;previdx--){
            int nottake=dp[i+1][previdx+1];
            int take=0;
            if(previdx==-1 || nums[i]>nums[previdx]){
                take=1+dp[i+1][i+1];
            }
            dp[i][previdx+1]=Math.max(take,nottake);
        }
    }
    return dp[0][0];
    }
}