class Solution {
    boolean isPalindrome(String s) {
        // code here
        int n = s.length()-1;
        if(check(s,0)) return true;
        return false;
        
    }
    boolean check(String s, int i){
        if(i>=s.length()/2) return true;
        int n = s.length();
        if(s.charAt(i)!=s.charAt(n-i-1)) return false;
        return check(s,i+1);
    }
}
