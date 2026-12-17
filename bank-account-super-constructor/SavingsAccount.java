public class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(long accountNumber, String holderName, double interestRate) {
        super(accountNumber, holderName);
        this.interestRate = interestRate;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
        System.out.println("--------------------------");
    }
}