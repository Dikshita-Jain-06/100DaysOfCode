class Solve
{
      // The first argument is the number of bits. You need to save all binary strings in the ArrayList passed as 4th argument named strs.
    // Dont print the strings as they will be printed after needed processing (sorting in ascending order) at back end.
      // i is initially passed as 0, currStr is a char array to store the current String.
    void generateAllStrings(int n, int i, char currStr[], ArrayList<String> strs){ 
      // Write your code here
        solve(n,"",strs);
    } 
    void solve(int n , String curr, ArrayList<String> strs){
        if(curr.length()==n){
            strs.add(curr);
            return;
        }
        solve(n,curr+'0',strs);
        solve(n,curr+'1',strs);
    }
}
