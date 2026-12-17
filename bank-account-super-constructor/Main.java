public class Main {
    public static void main(String[] args) {
        SavingsAccount s1 = new SavingsAccount(50010023456L, "Priya", 4.5);
        SavingsAccount s2 = new SavingsAccount(50010098765L, "Amit", 3.75);

        System.out.println("SAVINGS ACCOUNT DETAILS");
        s1.displayDetails();
        s2.displayDetails();
    }
}