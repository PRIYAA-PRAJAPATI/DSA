class Solution {
    int m,n;
    private void dfs(int[][]grid,int i,int j){
        if(i<0||i>=m||j<0||j>=n||grid[i][j]==0){
            return;
        }
        grid[i][j]=0;
        dfs(grid,i,j+1); //right
        dfs(grid,i,j-1);  //left
                dfs(grid,i+1,j);   //down

        dfs(grid,i-1,j);  //up
    }
    public int numEnclaves(int[][] grid) {
          m = grid.length;
          n = grid[0].length;
         for(int r = 0;r<m;r++){
            if(grid[r][0]==1){
             
                    dfs(grid,r,0);
                }

            
            if(grid[r][n-1]==1){
                dfs(grid,r,n-1);
            }
         }
         for(int c =0;c<n;c++){
            if(grid[0][c]==1){
                dfs(grid,0,c);

            }
            if(grid[m-1][c]==1){
                dfs(grid,m-1,c);
            }
         }
         int count =0;
         for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                count++;
            }
         }
        }
         return count;
         
    }
}