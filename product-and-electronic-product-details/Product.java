public class Product {
    String productName;
    double price;

    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Product Name: " + productName);
        System.out.printf("Price: Rs. %.2f%n", price);
    }
}