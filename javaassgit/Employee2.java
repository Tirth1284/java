// Q24.  Create a class Employee. Instance variable Emp_name, Age, Salary. Include methods to display employee information
//  and calculate the employee’s tax based on their salary. If salary <= 20000 tax should be 0.1% , salary <= 50000 tax
//   should be 0.2% otherwise 0.3% Make total two methods Display Information and calculate tax.


class Employee2 {

    // Instance variables
    String emp_name;
    int age;
    double salary;

    // Constructor
    Employee2(String emp_name, int age, double salary) {
        this.emp_name = emp_name;
        this.age = age;
        this.salary = salary;
    }

    // Method to display Employee2 information
    void displayInformation() {
        System.out.println("Employee2 Name: " + emp_name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }

    // Method to calculate tax
    double calculateTax() {
        double tax;

        if (salary <= 20000) {
            tax = salary * 0.001;   // 0.1%
        } else if (salary <= 50000) {
            tax = salary * 0.002;   // 0.2%
        } else {
            tax = salary * 0.003;   // 0.3%
        }

        return tax;
    }

    // Main method for testing
    public static void main(String[] args) {
        Employee2 emp = new Employee2("John", 30, 45000);

        emp.displayInformation();
        System.out.println("Calculated Tax: " + emp.calculateTax());
    }
}