class Solution {
    HashSet<List> ans = new HashSet<>();
    public void sum(int candidates[], int i, int sum, int target, List<Integer> temp){
        if (sum == target){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (i == candidates.length || sum > target){
            return;
        }
        temp.add(candidates[i]);
        sum(candidates, i+1, sum+candidates[i], target, temp);
        temp.remove(temp.size() - 1);
        while (i+1 < candidates.length && candidates[i] == candidates[i+1]) {
            i++;
        }
        sum(candidates, i+1, sum, target, temp);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> temp = new ArrayList<>();
        sum(candidates, 0, 0, target, temp);
        List<List<Integer>> list = new ArrayList<>();
        for (List l : ans){
            list.add(l);
        }
        return list;
    }
}