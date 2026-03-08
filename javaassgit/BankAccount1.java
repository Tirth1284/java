// Q20.  Write a java program to create a BankAccount class with parameterized constructors. The class should contain: Instance variables: 
// accountNumber, accountHolderName, balance. Create two methods Deposit and withdraw. Deposit should be added in actual balance. 
// And print total balance. It withdraw method decrement in new balance. And print new balance. Check balance if Insufficient Balance print message.


import java.util.Scanner;

class BankAccount1 {

    
    int accountNumber;
    String accountHolderName;
    double balance;

 
    BankAccount1(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

   
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: $" + amount);
            System.out.println("Total Balance: $" + balance);
        } else {
            System.out.println("Deposit amount should be greater than 0");
        }
        System.out.println("--------------------------");
    }

   
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance! Cannot withdraw $" + amount);
        } else if (amount <= 0) {
            System.out.println("Withdraw amount should be greater than 0");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn: $" + amount);
            System.out.println("Remaining Balance: $" + balance);
        }
        System.out.println("--------------------------");
    }

   
    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: $" + balance);
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();

      
        BankAccount1 account = new BankAccount1(accNo, name, initialBalance);

        System.out.println("\n--- Account Details ---");
        account.displayDetails();

        
        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);

        System.out.println("\n--- Final Account Details ---");
        account.displayDetails();

        sc.close();
    }
}