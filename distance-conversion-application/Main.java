public class Main {
    public static void main(String[] args) {
        DistanceConverter converter = new DistanceConverter();

        System.out.println("DISTANCE CONVERSION APPLICATION");
        System.out.println("5 km = " + converter.convert(5) + " m");
        System.out.println("2 km 350 m = " + converter.convert(2, 350) + " m");
        System.out.printf("1.5 miles = %.2f m%n", converter.convert(1.5));
    }
}