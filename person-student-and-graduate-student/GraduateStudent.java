public class GraduateStudent extends Student {
    String specialization;
    String projectTitle;

    GraduateStudent(String name, int age, String usn, String courseName,
                    String specialization, String projectTitle) {
        super(name, age, usn, courseName);
        this.specialization = specialization;
        this.projectTitle = projectTitle;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
        System.out.println("Project Title: " + projectTitle);
        System.out.println("--------------------------");
    }
}