import java.util.*;
class Solution {
    class Pair{
        int first;
        int second;
        Pair(int first,int second){
            this.first=first;
            this.second=second;
        }
    }
    public void bfs(int row,int col,int[][] vis,char[][] grid){
        vis[row][col]=1;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(row,col));
        int n=grid.length;
        int m=grid[0].length;

        while(!q.isEmpty()){
            int i=q.peek().first;
            int j=q.peek().second;
            q.remove();

            int[] drow = {-1, 0, 1, 0};
int[] dcol = {0, 1, 0, -1};

for (int k = 0; k < 4; k++) {
    int nrow = i + drow[k];
    int ncol = j + dcol[k];
    if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0 && grid[nrow][ncol] == '1') {
        vis[nrow][ncol] = 1;
        q.add(new Pair(nrow, ncol));
    }
}
        }
    }
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
    int n=grid.length;
    int m=grid[0].length;
    int count=0;
    int[][] vis=new int[n][m];  
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(vis[i][j]==0 && grid[i][j]=='1'){
                count++;
                bfs(i,j,vis,grid);
            }
        }
    }   
    return count;
    }
}