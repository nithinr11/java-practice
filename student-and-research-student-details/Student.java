public class Student {
    String usn;
    String name;
    String department;

    Student(String usn, String name, String department) {
        this.usn = usn;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}