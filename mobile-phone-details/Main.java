public class Main {
    public static void main(String[] args) {
        Mobile m1 = new Mobile("Samsung", "Galaxy S23", 74999);
        Mobile m2 = new Mobile("Apple", "iPhone 15", 79900);
        Mobile m3 = new Mobile("OnePlus", "12R", 39999);

        System.out.println("MOBILE STORE");
        m1.displayDetails();
        m2.displayDetails();
        m3.displayDetails();
    }
}