public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Aditi");
        Employee e2 = new Employee(102, "Vikas", "Developer");
        Employee e3 = new Employee(103, "Rahul", "Manager", 85000);

        System.out.println("EMPLOYEE SALARY MANAGEMENT");
        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
    }
}