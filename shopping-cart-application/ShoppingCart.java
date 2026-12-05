public class ShoppingCart {
    String[] names = new String[10];
    int[] quantities = new int[10];
    double[] prices = new double[10];
    int count = 0;
    double totalAmount;

    void acceptProduct(String name, int quantity, double price) {
        names[count] = name;
        quantities[count] = quantity;
        prices[count] = price;
        count++;
    }

    void calculateTotal() {
        totalAmount = 0;
        for (int i = 0; i < count; i++) {
            totalAmount += quantities[i] * prices[i];
        }
    }

    void displayPurchase() {
        System.out.printf("%-12s %5s %10s %10s%n", "Product", "Qty", "Price", "Subtotal");
        System.out.println("----------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-12s %5d %10.2f %10.2f%n",
                    names[i], quantities[i], prices[i], quantities[i] * prices[i]);
        }
        System.out.println("----------------------------------------");
        System.out.printf("Total Amount Payable: Rs. %.2f%n", totalAmount);
    }
}