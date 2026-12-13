public class Main {
    public static void main(String[] args) {
        MarksCalculator calc = new MarksCalculator();

        int total1 = calc.calculateTotal(78, 85);
        int total2 = calc.calculateTotal(65, 72, 80);
        int total3 = calc.calculateTotal(55, 60, 70, 90);

        System.out.println("STUDENT MARKS PROCESSING");
        System.out.println("Rahul (2 subjects): " + total1);
        System.out.println("Priya (3 subjects): " + total2);
        System.out.println("Amit (4 subjects): " + total3);
    }
}
