class Solution {
    public void prime(boolean nums[]){
        int n = nums.length-1;

        for (int i = 0; i*i<=n; i++){
            if (i==0 || i == 1){
                nums[i] = false;
                continue;
            }
            if (nums[i]){
                for (int j = i*2; j<=n; j += i){
                    nums[j] = false;
                }
            }
        }
    }
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int mx = Integer.MIN_VALUE;
        int mn = Integer.MAX_VALUE;

        for (int i = 0; i<n; i++){
            mx = Math.max(mx, nums[i]);
            mn = Math.min(mn, nums[i]);
        }

        int diff = (int)Math.abs(mx - mn);
        boolean prime[] = new boolean[diff+1];
        Arrays.fill(prime, true);
        prime(prime);

        int dp[] = new int[n];
        Arrays.fill(dp, 1);
        int max = Integer.MIN_VALUE;
        HashSet<Integer> set = new HashSet<>();
        
        for (int i=0; i<n; i++){
            for (int j =0; j<i; j++){
                int d = (int)Math.abs(nums[i]-nums[j]);
                if (prime[d]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
                
                max = Math.max(max, dp[i]);
            }
        }
        return max;
    }
}
