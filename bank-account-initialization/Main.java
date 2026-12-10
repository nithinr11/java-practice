public class Main {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Rahul");
        BankAccount a2 = new BankAccount("Priya", 50010023456L);
        BankAccount a3 = new BankAccount("Amit", 50010098765L, 25000);

        System.out.println("BANK ACCOUNT INITIALIZATION");
        a1.displayDetails();
        a2.displayDetails();
        a3.displayDetails();
    }
}