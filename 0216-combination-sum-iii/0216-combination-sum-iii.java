class Solution {
    HashSet<List> ans = new HashSet<>();
    public void sum(int candidates[], int k, int i, int sum, int target, List<Integer> temp){
        if (sum == target && temp.size() == k){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (i == candidates.length || sum > target || temp.size()>k){
            return;
        }
        temp.add(candidates[i]);
        sum(candidates, k, i+1, sum+candidates[i], target, temp);
        temp.remove(temp.size() - 1);
        sum(candidates, k, i+1, sum, target, temp);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        int arr[] = new int[9];
        for (int i = 0; i<9; i++){
            arr[i] = i+1;
        }

        List<Integer> temp = new ArrayList<>();
        sum(arr, k, 0, 0, n, temp);
        List<List<Integer>> list = new ArrayList<>();
        for (List l : ans){
            list.add(l);
        }
        return list;
    }
}