class Pair{
    int r, c, time;
    public Pair(int r, int c, int time){
        this.r = r;
        this.c = c;
        this.time = time;
    }
}
class Solution {
    public int[] DROW = {-1, 0, 1, 0};
    public int[] DCOL = {0, 1, 0, -1};
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        boolean vis[][] = new boolean[m][n];
        int ans = 0;

        for (int i =0; i<m; i++){
            for(int j=0; j<n; j++){
                if (grid[i][j] == 2){
                    q.add(new Pair(i, j, 0));
                    vis[i][j] = true;
                }
            }
        }

        while (!q.isEmpty()){
            Pair rot = q.remove();
            int row = rot.r;
            int col = rot.c;
            int t = rot.time;
            ans = Math.max(ans, t);
            

            for (int i =0; i<4; i++){
                int nrow = row+DROW[i];
                int ncol = col+DCOL[i];

                if (nrow >=0 && nrow < m && ncol >= 0 && ncol < n && grid[nrow][ncol] == 1 && !vis[nrow][ncol]){
                    vis[nrow][ncol] = true;
                    q.add(new Pair(nrow, ncol, t+1));
                }
            }
        }


        for (int i =0; i<m; i++){
            for(int j=0; j<n; j++){
                if (grid[i][j] == 1 && !vis[i][j]){
                    return -1;
                }
            }
        }

        return ans;
    }
}