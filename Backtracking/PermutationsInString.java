class Solve {
  /*
   * Return all the permutations of the given string in any order,
   * as they will be sorted at the back-end before printing.
   */
  ArrayList<String> permute(String str) {
    // Write your code here
      ArrayList<String> ans = new ArrayList<>();
      boolean[] used = new boolean[str.length()];
      solve(str,used,ans,"");
      return ans;
  }
    void solve(String str, boolean[] used, ArrayList<String> ans, String curr){
        if(curr.length()==str.length()){
            ans.add(curr);
            return;
        }
        for(int i=0;i<str.length();i++){
            if(!used[i]){
                used[i] = true;
                solve(str,used,ans,curr+str.charAt(i));
                used[i] = false;
            }
        }
    }
}
