public class Main {
    public static void main(String[] args) {
        ResearchStudent r1 = new ResearchStudent(
                "1RV23RS001", "Ananya", "Computer Science",
                "Machine Learning in Healthcare", "Dr. Rao");
        ResearchStudent r2 = new ResearchStudent(
                "1RV23RS002", "Karthik", "Information Science",
                "Blockchain Security", "Dr. Mehta");

        System.out.println("RESEARCH STUDENT DETAILS");
        r1.displayDetails();
        r2.displayDetails();
    }
}