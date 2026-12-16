public class ResearchStudent extends Student {
    String researchTopic;
    String guideName;

    ResearchStudent(String usn, String name, String department,
                    String researchTopic, String guideName) {
        super(usn, name, department);
        this.researchTopic = researchTopic;
        this.guideName = guideName;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Research Topic: " + researchTopic);
        System.out.println("Research Guide: " + guideName);
        System.out.println("--------------------------");
    }
}