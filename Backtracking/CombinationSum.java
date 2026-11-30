class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0,candidates, target, ans, new ArrayList<>());
        return ans;
    }
    public void solve(int i, int[] candidates, int target, List<List<Integer>> ans,List<Integer> curr){
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==candidates.length) return;
        if(candidates[i]<=target){
            curr.add(candidates[i]);
            solve(i,candidates,target-candidates[i],ans,curr);
            curr.remove(curr.size()-1);
        }
        solve(i+1,candidates,target,ans,curr);
    }
}
