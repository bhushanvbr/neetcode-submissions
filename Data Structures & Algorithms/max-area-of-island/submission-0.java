class Solution {

    int m,n, maxArea;
    int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
    public int maxAreaOfIsland(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++){
                int currentArea = 0;
                //loop over all the grid elements
                
                if(grid[i][j] == 1)
                maxArea = Math.max(area(grid, i, j, currentArea), maxArea);
            }
        }
        return maxArea;
    }

    private boolean isValid(int r, int c){
        return r >= 0 && r < m && c >= 0 && c < n;
    
    }

    private int area(int[][] grid, int r, int c, int currentArea){
        grid[r][c] = 0;
        currentArea += 1;
        for(int[] dir: directions){
            int nr = r + dir[0];
            int nc = c + dir[1];
            if(isValid(nr, nc) && grid[nr][nc] == 1){
                currentArea = area(grid, nr, nc, currentArea);
            }
        }
        return currentArea;
    }
}