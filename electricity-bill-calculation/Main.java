public class Main {
    public static void main(String[] args) {
        ElectricityBill c1 = new ElectricityBill();
        c1.acceptDetails(1001, "Rahul", 80);
        c1.calculateBill();

        ElectricityBill c2 = new ElectricityBill();
        c2.acceptDetails(1002, "Priya", 150);
        c2.calculateBill();

        ElectricityBill c3 = new ElectricityBill();
        c3.acceptDetails(1003, "Amit", 250);
        c3.calculateBill();

        System.out.println("ELECTRICITY BILL SYSTEM");
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();
    }
}