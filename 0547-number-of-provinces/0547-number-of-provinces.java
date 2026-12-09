class Solution {
    public void dfs (int isConnected[][], int curr, boolean vis[]){
        vis[curr] = true;

        for (int i =0; i<isConnected.length; i++){
            int connected = isConnected[curr][i];
            if (connected == 1 && !vis[i]){
                dfs(isConnected, i, vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean vis[] = new boolean[n];

        int maxC = 0;
        for (int i=0; i<n; i++){
            if (!vis[i]){
                dfs(isConnected, i, vis);
                maxC++;
            }
        }
        return maxC;
    }
}