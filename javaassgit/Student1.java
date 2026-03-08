//  Q14. Write a program to Student detail using static method and static variable. Instance variables are Student name, Roll number,
// Instance Method is display student details. Static variable is Student division and static method is displaying student division.

import java.util.Scanner;

public class Student1 {
    
    
    String name;
    int rollNumber;

    
    static String division;

   
    Student1(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    
    void displayStudentDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }

    
    static void displayDivision() {
        System.out.println("Student Division: " + division);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        sc.nextLine(); 
        System.out.print("Enter Division: ");
        division = sc.nextLine();  

       
        Student1 student = new Student1(name, roll);

        
        student.displayStudentDetails();

        
        Student1.displayDivision();

        sc.close();
    }
}