// Q15.  Write a program to Employee Details using static method and static variable, Instance variables are
// EMP_ID, EMP_Name, EMP_designation, EMP_Salary, Instance Method is Display Employee details. Static variable
// is Company name and static method is display company details. (Take 5 Employee data)

class Prog15 {

    // Static Variable
    static String companyName = "Tech Solutions Pvt Ltd";

    // Instance Variables
    int EMP_ID;
    String EMP_Name;
    String EMP_designation;
    double EMP_Salary;

    // Constructor
    Prog15(int id, String name, String designation, double salary) {
        EMP_ID = id;
        EMP_Name = name;
        EMP_designation = designation;
        EMP_Salary = salary;
    }

    // Instance Method
    void displayProg15Details() {
        System.out.println("Prog15 ID: " + EMP_ID);
        System.out.println("Prog15 Name: " + EMP_Name);
        System.out.println("Prog15 Designation: " + EMP_designation);
        System.out.println("Prog15 Salary: " + EMP_Salary);
        System.out.println("-----------------------------------");
    }

    // Static Method
    static void displayCompanyDetails() {
        System.out.println("Company Name: " + companyName);
        System.out.println("===================================");
    }

    // Main Method
    public static void main(String[] args) {

        // Creating array of 5 Prog15s
        Prog15[] emp = new Prog15[5];

        emp[0] = new Prog15(101, "Rahul", "Manager", 75000);
        emp[1] = new Prog15(102, "Priya", "Developer", 60000);
        emp[2] = new Prog15(103, "Amit", "Tester", 50000);
        emp[3] = new Prog15(104, "Sneha", "HR", 45000);
        emp[4] = new Prog15(105, "Vikram", "Analyst", 55000);

        // Display Company Details
        Prog15.displayCompanyDetails();

        // Display Prog15 Details
        for (int i = 0; i < emp.length; i++) {
            emp[i].displayProg15Details();
        }
    }
}
