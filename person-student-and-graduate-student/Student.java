public class Student extends Person {
    String usn;
    String courseName;

    Student(String name, int age, String usn, String courseName) {
        super(name, age);
        this.usn = usn;
        this.courseName = courseName;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("USN: " + usn);
        System.out.println("Course: " + courseName);
    }
}