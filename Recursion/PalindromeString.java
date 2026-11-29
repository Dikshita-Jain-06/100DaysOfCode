class Solution {
    boolean isPalindrome(String s) {
        // code here
        if(check(s,0,s.length()-1)) return true;
        return false;
    }
    boolean check(String s, int left, int right){
        left=0;
        right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            else{
                left++;
                right--;
            }
        }
        return true;
    }
}
