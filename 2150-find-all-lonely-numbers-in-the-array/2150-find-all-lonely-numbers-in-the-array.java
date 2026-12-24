class Solution {
    public List<Integer> findLonely(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i<nums.length; i++){
            int a = nums[i];
            if (!map.containsKey(a))
                map.put(a, 1);
            else
                map.put(a, map.get(a)+1);
        }

        List<Integer> list = new ArrayList<>();
        for (int e : nums){
            if(map.get(e) == 1 && !map.containsKey(e+1) && !map.containsKey(e-1))
                list.add(e);
        }
        return list;
    }
}