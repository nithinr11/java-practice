public class ElectricCar extends Car {
    double batteryCapacity;
    int chargingRange;

    ElectricCar(String brand, String registrationNumber, int seatingCapacity,
                double batteryCapacity, int chargingRange) {
        super(brand, registrationNumber, seatingCapacity);
        this.batteryCapacity = batteryCapacity;
        this.chargingRange = chargingRange;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Charging Range: " + chargingRange + " km");
        System.out.println("--------------------------");
    }
}