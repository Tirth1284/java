import java.util.Scanner;


public class q11 {
    public static long factorial(int n){
    long fact = 1;
    for(int i=1;i<=n;i++){
        fact *= i;
    }
    return fact;
}
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();

        if(n<0){
            System.out.println("factorial not defined for negative");
        }
        else{
            long result = factorial(n);
            System.out.println("factorial of "+ n + " is " + result);
        }
    }
}
