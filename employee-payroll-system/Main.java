public class Main {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Aditi", "Engineering", 50000);
        Manager m2 = new Manager(102, "Vikas", "Marketing", 35000.50);

        System.out.println("EMPLOYEE PAYROLL SYSTEM");
        m1.displayDetails();
        m2.displayDetails();
    }
}