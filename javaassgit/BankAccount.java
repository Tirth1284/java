// Q16.   Write a program to create a BankAccount class, the Default Constructor name should be BankAccount. 
// Instance Variables are account holder name, balance and instance method should Display details

import java.util.Scanner;

class BankAccount {

    
    String accountHolderName;
    double balance;

    BankAccount() {
        accountHolderName = "Unknown";
        balance = 0.0;
    }

    void displayDetails() {
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Balance: $" + balance);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount();

        System.out.print("Enter Account Holder Name: ");
        account.accountHolderName = sc.nextLine();

        System.out.print("Enter Account Balance: ");
        account.balance = sc.nextDouble();

        System.out.println("\n--- BANK ACCOUNT DETAILS ---");
        account.displayDetails();

        sc.close();
    }
}