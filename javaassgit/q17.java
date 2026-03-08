import java.util.Scanner;
public class q17 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();

        int org = n;
        int sum = 0;
       int digits = String.valueOf(n).length();
        while(n!=0){
            int digit = n % 10;
            sum += Math.pow(digit, digits);
            n /= 10;


        }

        if(sum==org){
            System.out.println("armstrong");
        }
        else{
            System.out.println("not arm");
        }
        sc.close();
    }
}
