class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i =0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        for (int j =0; j<operations.length; j++){
            int oldV = operations[j][0];
            int newV = operations[j][1];

            nums[map.get(oldV)] = newV;
            map.put(newV, map.remove(oldV)); 
        }

        return nums;
    }
}