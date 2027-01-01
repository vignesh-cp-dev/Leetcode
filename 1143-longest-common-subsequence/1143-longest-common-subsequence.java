import java.util.*;
class Solution {
    public int solve(String s1,String s2,int i,int j,Integer[][] dp){
     if(i<0 || j<0) return 0;
      if(dp[i][j]!=null) return dp[i][j];
      int match=0,notmatch=0;
      if(s1.charAt(i)==s2.charAt(j)){
       match=1+solve(s1,s2,i-1,j-1,dp);
      }
      else{
         notmatch=0+Math.max(solve(s1,s2,i-1,j,dp),solve(s1,s2,i,j-1,dp));
      }
      return dp[i][j]=Math.max(match,notmatch);
      
    }
    public int longestCommonSubsequence(String text1, String text2) {
    int m=text1.length();
    int n=text2.length();
    Integer[][] dp=new Integer[m+1][n+1];
    return solve(text1,text2,m-1,n-1,dp);   
    }
}