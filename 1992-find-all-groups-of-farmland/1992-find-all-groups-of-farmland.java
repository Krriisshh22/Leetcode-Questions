class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length; 
        int cols = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (land[r][c] == 1) {  
                    int r1 = r, c1 = c;
                    for (; r1 < rows && land[r1][c] == 1; r1++) {
                        for (c1 = c; c1 < cols && land[r1][c1] == 1; c1++) {
                            land[r1][c1] = 0;
                        }
                    }
                    ans.add(new int[] {r, c, r1 - 1, c1 - 1});
                }
            }
        }
        return ans.toArray(new int[0][]);
    }
}