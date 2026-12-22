class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max= Integer.MIN_VALUE;
        for (int num : piles){
            max = Math.max(max, num);
        }

        int low = 1;
        int high = max;
        int ans = 1;

        while (low <= high){
            int mid = low + (high-low)/2;
            long count = 0;
            for (int num : piles){
                count += (num + mid - 1)/mid;
            }
            
            if (count <= h){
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