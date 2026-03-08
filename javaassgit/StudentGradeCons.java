// Q21.  Create a Write a java program that calculates the average marks of a student and assigns a grade using a parameterized constructor and methods.
// 	Implement the StudentGradeCons class in java.
// 	Use the parameterized constructor to initialize student details.
// 	Call the calculate Average() and getGrade() methods inside display().
// 	Execute the program and verify the output for different student records.


import java.util.Scanner;

class StudentGradeCons {

   
    String studentName;
    int rollNumber;
    int marks1, marks2, marks3;
    double average;
    char grade;

    StudentGradeCons(String studentName, int rollNumber, int marks1, int marks2, int marks3) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    void calculateAverage() {
        average = (marks1 + marks2 + marks3) / 3.0;
    }

    void getGrade() {
        if (average >= 60) {
            grade = 'A';
        } else if (average >= 45) {
            grade = 'B';
        } else if (average >= 33) {
            grade = 'C';
        } else {
            grade = 'F'; // Fail
        }
    }

    void display() {
        calculateAverage();
        getGrade();
        System.out.println("\n--- STUDENT DETAILS ---");
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks1 + ", " + marks2 + ", " + marks3);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter marks for subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks for subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks for subject 3: ");
        int m3 = sc.nextInt();

        StudentGradeCons student = new StudentGradeCons(name, roll, m1, m2, m3);

        student.display();

        sc.close();
    }
}