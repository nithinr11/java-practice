public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.id = 2573;
        e1.name = "Aditi";
        e1.designation = "Manager";
        e1.salary = 30000000;

        Employee e2 = new Employee();
        e2.id = 7777;
        e2.name = "Nithin";
        e2.designation = "CEO";
        e2.salary = 99999999;

        Employee e3 = new Employee();
        e3.id = 987;
        e3.name = "Vikas";
        e3.designation = "Intern";
        e3.salary = 10;

        System.out.println("EMPLOYEE MANAGEMENT SYSTEM");
        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
    }
}