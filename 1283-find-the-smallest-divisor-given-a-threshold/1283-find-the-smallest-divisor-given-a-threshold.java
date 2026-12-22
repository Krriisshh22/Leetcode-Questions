class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int i = 1;
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        for (int num : nums){
            max = Math.max(max, num);
        }

        int low = 1;
        int high = max;
        int ans = 1;

        while (low <= high){
            long sum = 0;
            int mid = low + (high-low)/2;
            for (int num : nums){
                sum += (num+mid-1)/mid;
            }

            if (sum <= threshold){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
}