public class Main {
    public static void main(String[] args) {
        StudentResult s1 = new StudentResult();
        s1.acceptMarks("1RV23CS001", "Rahul", 78, 85, 92);
        s1.calculateTotalAndAverage();
        s1.calculateResult();

        StudentResult s2 = new StudentResult();
        s2.acceptMarks("1RV23CS002", "Priya", 55, 62, 48);
        s2.calculateTotalAndAverage();
        s2.calculateResult();

        StudentResult s3 = new StudentResult();
        s3.acceptMarks("1RV23CS003", "Amit", 30, 45, 50);
        s3.calculateTotalAndAverage();
        s3.calculateResult();

        System.out.println("STUDENT RESULT PROCESSING");
        s1.displayResult();
        s2.displayResult();
        s3.displayResult();
    }
}