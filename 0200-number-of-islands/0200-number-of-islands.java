class Pair{
    int r;
    int c;

    public Pair(int r, int c){
        this.r = r;
        this.c = c;
    }
}
class Solution {
    public int[] DROW = {-1, 0, 1, 0};
    public int[] DCOL = {0, 1, 0, -1};
    public void bfs(char grid[][], int r, int c, boolean vis[][]){
        vis[r][c] = true;
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(r, c));
        int n = grid.length;
        int m = grid[0].length;

        while (!q.isEmpty()) {
            Pair curr = q.remove();

            for (int i = 0; i < 4; i++) {
                int nrow = curr.r + DROW[i];
                int ncol = curr.c + DCOL[i];

                if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m
                        && grid[nrow][ncol] == '1' && !vis[nrow][ncol]) {
                    vis[nrow][ncol] = true;
                    q.add(new Pair(nrow, ncol));
                }
            }
        
        }
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean vis[][] = new boolean[n][m];
        int count = 0;

        for (int row =0; row<n; row++){
            for (int col =0; col<m; col++){
                if (!vis[row][col] && grid[row][col] == '1'){
                    count++;
                    bfs(grid, row, col, vis);
                }
            }
        }
        return count;
    }
}