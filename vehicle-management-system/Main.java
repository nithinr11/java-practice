public class Main {
    public static void main(String[] args) {
        Car c1 = new Car("Maruti Suzuki", "Swift", "KA01AB1234", 4, "Petrol");
        Car c2 = new Car("Tata", "Nexon", "KA05CD5678", 4, "Diesel");

        System.out.println("VEHICLE MANAGEMENT SYSTEM");
        c1.displayDetails();
        c2.displayDetails();
    }
}