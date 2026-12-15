public class Vehicle {
    String brand;
    String model;
    String registrationNumber;

    Vehicle(String brand, String model, String registrationNumber) {
        this.brand = brand;
        this.model = model;
        this.registrationNumber = registrationNumber;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Registration Number: " + registrationNumber);
    }
}