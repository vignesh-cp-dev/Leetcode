import java.util.*;
class Solution {
    public int helper(int[] nums,int low,int high){
    int len=high-low+1;
    if(len==1) return nums[low];
    int[] dp=new int[len];
    dp[0]=nums[low];
    dp[1]=Math.max(nums[low],nums[low+1]);
    for(int i=2;i<len;i++){
        dp[i]=Math.max(dp[i-1],dp[i-2]+nums[low+i]);
    }
    return dp[len-1];
    }
    public int rob(int[] nums) {
    int n=nums.length;
    if(n==1) return nums[0];
    if(n==2) return Math.max(nums[0],nums[1]);

   int skiplast=helper(nums,0,n-2);
   int skipfirst=helper(nums,1,n-1);
   return Math.max(skiplast,skipfirst);
    }
}