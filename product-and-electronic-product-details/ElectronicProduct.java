public class ElectronicProduct extends Product {
    static final double DISCOUNT_PERCENT = 10;
    int warrantyPeriod;

    ElectronicProduct(String productName, double price, int warrantyPeriod) {
        super(productName, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    double calculateDiscountedPrice() {
        return super.price - (super.price * DISCOUNT_PERCENT / 100);
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Warranty Period: " + warrantyPeriod + " years");
        System.out.printf("Discount: %.0f%%%n", DISCOUNT_PERCENT);
        System.out.printf("Discounted Price: Rs. %.2f%n", calculateDiscountedPrice());
        System.out.println("--------------------------");
    }
}