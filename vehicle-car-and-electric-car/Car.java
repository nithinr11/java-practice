public class Car extends Vehicle {
    int seatingCapacity;

    Car(String brand, String registrationNumber, int seatingCapacity) {
        super(brand, registrationNumber);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}