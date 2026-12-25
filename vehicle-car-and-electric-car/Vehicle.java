public class Vehicle {
    String brand;
    String registrationNumber;

    Vehicle(String brand, String registrationNumber) {
        this.brand = brand;
        this.registrationNumber = registrationNumber;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Registration Number: " + registrationNumber);
    }
}