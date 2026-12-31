class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int max = Integer.MIN_VALUE;
        int sum  = 0;

        for (int w : weights){
            max = Math.max(w, max);
            sum += w;
        }
        int start = max;
        int end = sum;
        int sumTemp;
        while (start < end){
            int mid = start + (end-start)/2;
            int count = 0;
            sumTemp = 0;
            for (int w : weights){
                sumTemp += w;
                if (sumTemp == mid){
                    count++;
                    sumTemp = 0;
                }
                else if (sumTemp > mid){
                    count++;
                    sumTemp = w;
                }
            }
            if (sumTemp != 0)
                count++;

            if (count > days){
                start = mid+1;
            }
            else 
                end = mid;
        }
        return start;
    }
}