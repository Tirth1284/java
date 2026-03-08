import java.util.Scanner;

public class q10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int choice;
        double a,b;

        do{
            System.out.println("1.+ 2.- 3.* 4./ 5.exit");
            System.out.println("enter a choice:");
            choice = sc.nextInt();
            if(choice >= 1 && choice<=4){
                System.out.println("enetr the first number:");
                a = sc.nextDouble();
                System.out.println("enter second number:");
                b = sc.nextDouble();
            }
            else{
                a=b=0;
            }

            switch (choice) {
                case 1:
                    System.out.println("addition = "+ (a+b));
                    break;
                case 2:
                    System.out.println("substraction = "+ (a-b));
                    break;
                case 3:
                    System.out.println("multiplication = "+ (a*b));
                    break;
                case 4:
                    if(b!=0){
                    System.out.println("division = "+ (a/b));
                    }
                    else{
                        System.out.println("division by zero not allowed");
                    }
                    break;
                case 5:
                    System.out.println("exit......");
                    break;
                default:
                    System.out.println("invalid choice");
                    break;
            }
        }while(choice!=5);
    }
}
