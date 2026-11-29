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
                    bfs(grid,i,j);
                    numsIland++;
                }
            }
        }

        return numsIland;
    }

    private boolean isValid(int r, int c, char[][] grid){
        return r >= 0 && c>= 0 && r < m && c < n && grid[r][c] == '1';
    }

    private void bfs(char[][] grid, int rowIndex, int colIndex){
        Queue<int[]> queue = new ArrayDeque<>();
        grid[rowIndex][colIndex] = '0';
        queue.offer(new int[] {rowIndex,colIndex});
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for(int[] dir:directions){
                int nr = cell[0] + dir[0];
                int nc = cell[1] + dir[1];
                if(isValid(nr, nc, grid)){
                    grid[nr][nc] = '0';
                    queue.offer(new int[]{nr, nc});

                }
            }
        }
        
    }

}