class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        solve(0,candidates, target,ans,new ArrayList<>());
        return ans;
    }
    public void solve(int i,int[] arr, int target,List<List<Integer>> ans, List<Integer> curr){
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==arr.length) return;
        for(int j=i;j<arr.length;j++){
            if(j>i && arr[j]==arr[j-1]) continue;
            if(arr[j]>target) break;
            curr.add(arr[j]);
            solve(j+1,arr,target-arr[j],ans,curr);
            curr.remove(curr.size()-1);
        }
    }
}
