// Q26.  Write a java program to demonstrate the concept of Method Overloading using a Banking System.
// Create a class named Bank that performs different types of deposit operations using the same method name deposit().
// Program Requirements:
// 1.	Create a method deposit (int amount) to deposit cash.
// 2.	Create a method deposit (int amount, String chequeNo) to deposit money using a cheque.
// 3.	Create a method deposit (double amount, String transactionId) to deposit money using online transfer.
// 4.	Create the main() method to call all overloaded methods.
// 5.	Display appropriate message for each type of deposit.


class Bank {

    double balance;

   
    Bank(double initialBalance) {
        balance = initialBalance;
    }

    void deposit(int amount) {
        balance += amount;
        System.out.println("Cash deposited: $" + amount);
        System.out.println("Updated Balance: $" + balance);
        System.out.println("----------------------------");
    }

    void deposit(int amount, String chequeNo) {
        balance += amount;
        System.out.println("Cheque deposited: $" + amount + " | Cheque No: " + chequeNo);
        System.out.println("Updated Balance: $" + balance);
        System.out.println("----------------------------");
    }

    void deposit(double amount, String transactionId) {
        balance += amount;
        System.out.println("Online transfer deposited: $" + amount + " | Transaction ID: " + transactionId);
        System.out.println("Updated Balance: $" + balance);
        System.out.println("----------------------------");
    }

    void displayBalance() {
        System.out.println("Current Balance: $" + balance);
        System.out.println("============================");
    }

    public static void main(String[] args) {
        Bank account = new Bank(1000);

        System.out.println("--- Initial Balance ---");
        account.displayBalance();

        account.deposit(500);
        account.deposit(1000, "CHK12345"); 
        account.deposit(2500.75, "TXN98765"); 

        System.out.println("--- Final Balance ---");
        account.displayBalance();
    }
}