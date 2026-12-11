public class Main {
    public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();

        System.out.println("AREA CALCULATION APPLICATION");
        System.out.println("Area of square (side 5): " + calc.calculateArea(5));
        System.out.println("Area of rectangle (6 x 4): " + calc.calculateArea(6, 4));
        System.out.printf("Area of circle (radius 3.5): %.2f%n", calc.calculateArea(3.5));
        System.out.printf("Area of circle (radius 7.0): %.2f%n", calc.calculateArea(7.0));
    }
}