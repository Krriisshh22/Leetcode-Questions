class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int avgA[] = new int[n];
        int avgB[] = new int[n];

        long sum=0;
        int min = Integer.MAX_VALUE;
        int minIdx = 0;

        for (int i =0; i<n; i++){
            sum += nums[i];
            avgA[i] = (int)Math.floor(sum/(i+1));
        }

        for (int j =0; j<n-1; j++){
            sum -= nums[j];
            avgB[j] = (int)Math.floor(sum/(n-j-1));

            if (Math.abs(avgA[j] - avgB[j]) < min){
                min = Math.abs(avgA[j] - avgB[j]);
                minIdx = j;
            }
        }

        if (avgA[n-1] < min)
            return n-1;

        return minIdx;
    }
}