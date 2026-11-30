public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Rahul";
        s1.usn = "1RV23CS001";
        s1.semester = 3;
        s1.course = "Computer Science";

        Student s2 = new Student();
        s2.name = "Priya";
        s2.usn = "1RV23CS002";
        s2.semester = 3;
        s2.course = "Information Science";

        Student s3 = new Student();
        s3.name = "Amit";
        s3.usn = "1RV23CS003";
        s3.semester = 5;
        s3.course = "Electronics";

        System.out.println("STUDENT INFORMATION SYSTEM");
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}