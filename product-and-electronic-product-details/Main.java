public class Main {
    public static void main(String[] args) {
        ElectronicProduct p1 = new ElectronicProduct("Laptop", 60000, 2);
        ElectronicProduct p2 = new ElectronicProduct("Headphones", 2500, 1);

        System.out.println("PRODUCT AND ELECTRONIC PRODUCT DETAILS");
        p1.displayDetails();
        p2.displayDetails();
    }
}