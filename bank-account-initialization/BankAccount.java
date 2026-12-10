public class BankAccount {
    String holderName;
    long accountNumber;
    double balance;

    BankAccount(String holderName) {
        this(holderName, 0, 0);
    }

    BankAccount(String holderName, long accountNumber) {
        this(holderName, accountNumber, 0);
    }

    BankAccount(String holderName, long accountNumber, double balance) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void displayDetails() {
        System.out.println("Account Holder: " + holderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.printf("Balance: Rs. %.2f%n", balance);
        System.out.println("--------------------------");
    }
}