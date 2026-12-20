public class Manager extends Employee {
    String department;
    double bonus;

    Manager(int id, String name, String department, double bonus) {
        super(id, name);
        this.department = department;
        this.bonus = bonus;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
        System.out.printf("Bonus: Rs. %.2f%n", bonus);
        System.out.println("--------------------------");
    }
}