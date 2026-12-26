public class Main {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(5, 3);
        Shape s2 = new Circle(7);

        System.out.println("SHAPE CALCULATION SYSTEM");
        System.out.printf("Area of Rectangle: %.2f%n", s1.calculateArea());
        System.out.printf("Area of Circle: %.2f%n", s2.calculateArea());
    }
}