// Q18.  Create a class “Student” that would contain enrollmentNo, name and gender as data members. 
// Create appropriate Methods for the student class and constructors to initialize the data members.
// (Using Parameterized Constructor)


import java.util.Scanner;

class Student {
    
    int enrollmentNo;
    String name;
    String gender;

    Student(int enrollmentNo, String name, String gender) {
        this.enrollmentNo = enrollmentNo;
        this.name = name;
        this.gender = gender;
    }

    void displayDetails() {
        System.out.println("Enrollment Number: " + enrollmentNo);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Enrollment Number: ");
        int enrollmentNo = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        Student student = new Student(enrollmentNo, name, gender);

        System.out.println("\n--- STUDENT DETAILS ---");
        student.displayDetails();

        sc.close();
    }
}