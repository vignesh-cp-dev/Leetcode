import java.util.*;
class Solution {
    class Node{
        int row;
        int col;
        int steps;
        Node(int row,int col,int steps){
         this.row=row;
         this.col=col;
         this.steps=steps;   
        }
    }
    public int[][] updateMatrix(int[][] mat) {
    if (mat == null || mat.length == 0 || mat[0].length == 0) return new int[0][0];
    int m=mat.length;
    int n=mat[0].length;
    int[][] vis=new int[m][n];
    int[][] dis=new int[m][n];
    Queue<Node> q=new LinkedList<>();
    for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            if(mat[i][j]==0){
                q.add(new Node(i,j,0));
                vis[i][j]=1;
            }
        }
    }
    int[] drow={0,-1,0,1};
    int[] dcol={-1,0,1,0};
    while(!q.isEmpty()){
        Node curr=q.poll();
        dis[curr.row][curr.col]=curr.steps;
        for(int k=0;k<4;k++){
            int nrow=curr.row+drow[k];
            int ncol=curr.col+dcol[k];

            if(nrow>=0 && nrow<m && ncol>=0 && ncol<n && vis[nrow][ncol]==0){
                vis[nrow][ncol]=1;
                q.add(new Node(nrow,ncol,curr.steps+1));

            }
        }
    }
    return dis;
  
    }
}