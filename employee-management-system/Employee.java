public class Employee {
    int id;
    String name;
    String designation;
    double salary;

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Designation: " + designation);
        System.out.printf("Salary: %.2f%n", salary);
        System.out.println("--------------------------");
    }
}