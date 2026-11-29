class Solution {
    int[][] directions = {{1,0},{0,1},{-1,0},{0,-1}};
    int m, n, numsIland;
    public int numIslands(char[][] grid) {
        numsIland = 0;
        if (grid == null) return numsIland;
        m = grid.length;
        n = grid[0].length;
        for(int i = 0; i<m; i++){
            for(int j = 0; j < n ; j++){
                
                if(grid[i][j] == '1'){
                    dfs(grid,i,j);
                    numsIland++;
                }
            }
        }

        return numsIland;
    }

    private boolean isValid(int r, int c, char[][] grid){
        return r >= 0 && c>= 0 && r < m && c < n && grid[r][c] == '1';
    }

    private void dfs(char[][] grid, int rowIndex, int colIndex){
        grid[rowIndex][colIndex] = '0';
        
        for(int[] direction: directions){
            int row = rowIndex + direction[0];
            int col = colIndex + direction[1];
            
            if(isValid(row, col, grid)){

                dfs(grid, row, col);
            }
        }
        
    }

}