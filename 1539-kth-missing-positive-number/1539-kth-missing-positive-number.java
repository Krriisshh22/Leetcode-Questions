class Solution {
    public int findKthPositive(int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        int count = 0;
        for (int n : arr){
            set.add(n);
        }
        int ans = 0;
        for (int i = 1; i<=2000; i++){
            if (!set.contains(i))
                count++;

            if (count == k){
                ans = i;
                break;
            }
        }
        return ans;
    }
}