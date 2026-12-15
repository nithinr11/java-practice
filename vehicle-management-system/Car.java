public class Car extends Vehicle {
    int numberOfDoors;
    String fuelType;

    Car(String brand, String model, String registrationNumber,
        int numberOfDoors, String fuelType) {
        super(brand, model, registrationNumber);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("--------------------------");
    }
}