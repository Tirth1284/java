import java.util.Scanner;
public class q19 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no of rows:");
        int r = sc.nextInt();
        int num =1;

        for (int i=1;i<=r;i++)
        {
            for(int j = 1;j<=i;j++)
            {
                System.out.print(num +"\t");
                num++;
            }
            System.out.println();
        }
        sc.close();
    }
}
