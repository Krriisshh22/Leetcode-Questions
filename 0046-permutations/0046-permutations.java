class Solution {
    public void perm(int nums[], List<Integer> temp, List<List<Integer>> ans){
        if (temp.size() == nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i<nums.length; i++){
            int a = nums[i];
            if (temp.contains(a))
                continue;
            else{
                temp.add(a);
                perm(nums, temp, ans);
                temp.remove(temp.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        perm(nums, new ArrayList<>(), ans);
        return ans;
    }
}