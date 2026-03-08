// Q23./  Write a java program that demonstrates the use of a copy constructor in an Employee class The program should: Create a class Employee that includes:
// a)	Instance variables: id, name, salary, and department.
// b)	A parameterized constructor to initialize employee details.
// c)	A copy constructor that takes another Employee object and duplicates its values.
// d)	A display() method to print employee details.

// In the main method: Create an Employee object using the parameterized constructor. 
// Create a second Employee object using the copy constructor. Modify the copied object’s department and 
// verify that the original object’s department remains unchanged.


class Employee1 {

    
    int id;
    String name;
    double salary;
    String department;

    
    Employee1(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    
    Employee1(Employee1 emp) {
        this.id = emp.id;
        this.name = emp.name;
        this.salary = emp.salary;
        this.department = emp.department;
    }

   
    void display() {
        System.out.println("Employee1 ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
        System.out.println("Department: " + department);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        
        Employee1 emp1 = new Employee1(101, "Alice", 50000, "IT");

        
        System.out.println("Original Employee1:");
        emp1.display();

       
        Employee1 emp2 = new Employee1(emp1);

        
        emp2.department = "HR";

        
        System.out.println("Copied Employee1 (after modifying department):");
        emp2.display();

       
        System.out.println("Original Employee1 (after modification in copied object):");
        emp1.display();
    }
}