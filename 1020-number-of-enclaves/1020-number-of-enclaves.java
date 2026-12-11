class Cell{
    int r, c;

    public Cell(int r, int c){
        this.r = r;
        this.c = c;
    }
}
class Solution {
    public void dfs(int grid[][], Cell cell, boolean vis[][]){
        int[] DROW = {-1, 0, 1, 0};
        int[] DCOL = {0, 1, 0, -1};
        int r = cell.r;
        int c = cell.c;

        vis[r][c] = true;
        for (int i =0; i<4; i++){
            int nrow = r+DROW[i];
            int ncol = c+DCOL[i];

            if (nrow >= 0 && nrow < grid.length && ncol >= 0 && ncol < grid[0].length && !vis[nrow][ncol] && grid[nrow][ncol] == 1){
                dfs(grid, new Cell(nrow, ncol), vis);
            }
        }

    }
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean vis[][] = new boolean[m][n];

        for (int i = 0; i<grid[0].length; i++){
            if (grid[0][i] == 1 && !vis[0][i])
                dfs(grid, new Cell (0, i), vis);

            if (grid[m-1][i] == 1 && !vis[m-1][i])
                dfs(grid, new Cell (m-1, i), vis);
        }

        for (int i = 0; i<grid.length; i++){
            if (grid[i][0] == 1 && !vis[i][0])
                dfs(grid, new Cell (i, 0), vis);

            if (grid[i][n-1] == 1 && !vis[i][n-1])
                dfs(grid, new Cell (i, n-1), vis);
        }

        int count = 0;

        for (int i =0; i<m; i++){
            for (int j =0; j<n; j++){
                if (grid[i][j] == 1 && !vis[i][j])
                    count++;
            }
        }

        return count;
    }
}