public class Equipment {
    String equipmentName;
    double rentalCharge;

    Equipment(String equipmentName, double rentalCharge) {
        this.equipmentName = equipmentName;
        this.rentalCharge = rentalCharge;
    }

    void displayDetails() {
        System.out.println("Equipment Name: " + equipmentName);
        System.out.printf("Rental Charge per Day: Rs. %.2f%n", rentalCharge);
    }
}