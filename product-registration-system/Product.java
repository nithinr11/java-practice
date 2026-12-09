public class Product {
    String name;
    int id;
    double price;

    Product(String name) {
        this(name, 0, 0);
    }

    Product(String name, int id) {
        this(name, id, 0);
    }

    Product(String name, int id, double price) {
        this.name = name;
        this.id = id;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Product Name: " + name);
        System.out.println("Product ID: " + id);
        System.out.printf("Price: Rs. %.2f%n", price);
        System.out.println("--------------------------");
    }
}