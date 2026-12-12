class Solution {
    public int lcs(String s1, int n, String s2, int m, int dp[][]){
        if (n == 0 || m == 0)
            return 0;

        if (dp[n][m] != -1)
            return dp[n][m];

        if (s1.charAt(n-1) == s2.charAt(m-1)){
            return dp[n][m] = lcs(s1, n-1, s2, m-1, dp)+1;
        }
        else{
            int ans1 = lcs(s1, n-1, s2, m, dp);
            int ans2 = lcs(s1, n, s2, m-1, dp);
            return dp[n][m] = Math.max(ans1, ans2);
        }
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();

        int dp[][] = new int[n+1][m+1];

        for (int i =0; i<dp.length; i++){
            for (int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        return lcs(text1, n, text2, m, dp);
    }
}