import java.util.*;
class Solution {
    public static void dfs(int node,List<List<Integer>> adj,int vis[]){
    vis[node]=1;
    for(Integer it:adj.get(node )){
        if(vis[it]==0){
            dfs(it,adj,vis);
        }
    }
    }
    public int findCircleNum(int[][] isConnected) {
    List<List<Integer>> adjlist=new ArrayList<>();
    int n=isConnected.length;
    for(int i=0;i<isConnected.length;i++){
        adjlist.add(new ArrayList<>());
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(isConnected[i][j]==1 && i!=j){
                adjlist.get(i).add(j);
                adjlist.get(j).add(i);
            }

        }
    }
    int[] vis=new int[n];
    int count=0;
    for(int i=0;i<n;i++){
        if(vis[i]==0){
            count++;
            dfs(i,adjlist,vis);
        }
    }
    return count;
    }
}