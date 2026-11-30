class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        solve(used,nums,new ArrayList<>(),ans);
        return ans;
    }
    public void solve(boolean[] used, int[] nums, List<Integer> curr, List<List<Integer>> ans){
        if(curr.size()==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]) continue;
            curr.add(nums[i]);
            used[i] = true;
            solve(used,nums,curr, ans);
            used[i] = false;
            curr.remove(curr.size()-1);
        }
    }
}
