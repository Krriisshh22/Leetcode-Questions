class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        int n = nums.length;
        long sum = 0;
        int ans = 1;

        for (int right = 0; right<n; right++){
            sum += nums[right];
            int size = right-left+1;
            long ops = (long)nums[right]*size - sum;

            while (ops > k){
                sum -= nums[left];
                left++;
                size = right-left+1;
                ops = (long)nums[right]*size - sum;
            }
            ans = Math.max(ans, size);
        }
        return ans;
    }
}