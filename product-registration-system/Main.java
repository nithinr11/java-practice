public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("Keyboard");
        Product p2 = new Product("Mouse", 202);
        Product p3 = new Product("Monitor", 303, 12499);

        System.out.println("PRODUCT REGISTRATION SYSTEM");
        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
    }
}