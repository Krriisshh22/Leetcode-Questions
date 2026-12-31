class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if ((long)m * k > n)
            return -1;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int b: bloomDay){
            min = Math.min(min,  b);
            max = Math.max(max, b);
        }
        int start = min;
        int end = max;
        while (start < end){
            int mid = start + (end - start)/2;
            int consec = 0;
            int count = 0;
            for (int j = 0; j<n; j++){
                if (bloomDay[j] <= mid)
                    consec++;
                else{
                    count += consec/k;
                    consec = 0;
                }
            }
            count += consec/k;
            if (count < m){
                start = mid+1;
            }
            if (count >= m)
                end = mid;
            
        }
        return start;
    }
}