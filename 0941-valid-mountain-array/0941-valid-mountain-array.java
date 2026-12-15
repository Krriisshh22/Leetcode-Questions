class Solution {
    public boolean validMountainArray(int[] arr) {
        int peak = -1;
        int n = arr.length;
        for (int i = 1; i<n; i++){
            if (arr[i] == arr[i-1])
                return false;
            if(arr[i] < arr[i-1]){
                peak = i-1;
                break;
            }
        }
        if (peak == -1 || peak == 0 || peak == n-1)
            return false;
        
        for (int j = peak+1; j<n; j++){
            if (arr[j] == arr[j-1])
                return false;
            if (arr[j] > arr[j-1])
                return false;
        }
        return true;
        
    }
}