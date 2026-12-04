public class StudentResult {
    String usn;
    String name;
    int m1, m2, m3;
    int total;
    double average;
    String result;

    void acceptMarks(String usn, String name, int m1, int m2, int m3) {
        this.usn = usn;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    void calculateTotalAndAverage() {
        total = m1 + m2 + m3;
        average = total / 3.0;
    }

    void calculateResult() {
        if (m1 >= 35 && m2 >= 35 && m3 >= 35) {
            if (average >= 75) {
                result = "Pass - Distinction";
            } else if (average >= 60) {
                result = "Pass - First Class";
            } else if (average >= 50) {
                result = "Pass - Second Class";
            } else {
                result = "Pass";
            }
        } else {
            result = "Fail";
        }
    }

    void displayResult() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + m1 + ", " + m2 + ", " + m3);
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Result: " + result);
        System.out.println("--------------------------");
    }
}