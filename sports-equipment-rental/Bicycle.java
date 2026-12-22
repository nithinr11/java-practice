public class Bicycle extends Equipment {
    int gearCount;
    int daysRented;

    Bicycle(String equipmentName, double rentalCharge, int gearCount, int daysRented) {
        super(equipmentName, rentalCharge);
        this.gearCount = gearCount;
        this.daysRented = daysRented;
    }

    double calculateRentalCost() {
        return super.rentalCharge * daysRented;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Gear Count: " + gearCount);
        System.out.println("Days Rented: " + daysRented);
        System.out.printf("Total Rental Cost: Rs. %.2f%n", calculateRentalCost());
        System.out.println("--------------------------");
    }
}