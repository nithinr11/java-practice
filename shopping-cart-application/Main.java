public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.acceptProduct("Notebook", 5, 45.00);
        cart.acceptProduct("Pen", 10, 12.50);
        cart.acceptProduct("Backpack", 1, 899.00);
        cart.calculateTotal();

        System.out.println("SHOPPING CART");
        cart.displayPurchase();
    }
}
