public class ElectricityBill {
    int consumerNumber;
    String name;
    int units;
    double billAmount;

    void acceptDetails(int consumerNumber, String name, int units) {
        this.consumerNumber = consumerNumber;
        this.name = name;
        this.units = units;
    }

    void calculateBill() {
        if (units <= 100) {
            billAmount = units * 2;
        } else if (units <= 200) {
            billAmount = 100 * 2 + (units - 100) * 3;
        } else {
            billAmount = 100 * 2 + 100 * 3 + (units - 200) * 5;
        }
    }

    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Name: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.printf("Bill Amount: Rs. %.2f%n", billAmount);
        System.out.println("--------------------------");
    }
}