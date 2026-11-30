public class Student {
    String name;
    String usn;
    int semester;
    String course;

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("USN: " + usn);
        System.out.println("Semester: " + semester);
        System.out.println("Course: " + course);
        System.out.println("--------------------------");
    }
}