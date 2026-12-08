public class Employee {
    int id;
    String name;
    String designation;
    double salary;

    Employee(int id, String name) {
        this(id, name, "Not Assigned", 0);
    }

    Employee(int id, String name, String designation) {
        this(id, name, designation, 0);
    }

    Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.printf("Salary: Rs. %.2f%n", salary);
        System.out.println("--------------------------");
    }
}