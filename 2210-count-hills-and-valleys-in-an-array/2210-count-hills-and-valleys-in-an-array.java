class Solution {
    public int countHillValley(int[] nums) {
        int n = nums.length;
        int left[] = new int[n];
        int right[] = new int[n];

        left[0] = right[n-1] = -1;
        for (int i = 1; i<n; i++){
            if (nums[i] != nums[i-1])
                left[i] = i-1;
            else
                left[i] = left[i-1];
        }
        for (int i = n-2; i>0; i--){
            if (nums[i] != nums[i+1])
                right[i] = i+1;
            else
                right[i] = right[i+1];
        }

        int ans = 0;
        for (int i =1; i<n-1; i++){
            if (left[i] == -1 || right[i] == -1 || nums[i] == nums[i-1])
                continue;
            
            int l = left[i];
            int r = right[i];
            if ((nums[i] < nums[l] && nums[i] < nums[r] ) || (nums[i] > nums[l] && nums[i] > nums[r] ))
                ans++;
        }
        return ans;

    }
}