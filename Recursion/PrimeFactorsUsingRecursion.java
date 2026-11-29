import java.util.Scanner;
// Other imports go here
// Do NOT change the class name
class Main{
    public static void main(String[] args)
    {
        // Write your code here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        prime(n,2);
    }
    public static void prime(int n, int d){
        if(n==1) return;
        if(n%d==0){
            System.out.println(d);
            prime(n/d,d);
        }
        else{
            prime(n,d+1);
        }
    }
}
