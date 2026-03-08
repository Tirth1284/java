// Calculate student Percentage and print division in java.

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of 5 subjects: ");

        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int s4 = sc.nextInt();
        int s5 = sc.nextInt();

        int total = s1 + s2 + s3 + s4 + s5;
        double percentage = (total / 5.0);

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");

        if (percentage >= 60) {
            System.out.println("Division: First Division");
        } else if (percentage >= 45) {
            System.out.println("Division: Second Division");
        } else if (percentage >= 33) {
            System.out.println("Division: Third Division");
        } else {
            System.out.println("Division: Fail");
        }

        sc.close();
    }
}