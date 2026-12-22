public class Main {
    public static void main(String[] args) {
        Bicycle b1 = new Bicycle("Mountain Bike", 300, 21, 3);
        Bicycle b2 = new Bicycle("City Bike", 150, 6, 5);

        System.out.println("SPORTS EQUIPMENT RENTAL");
        b1.displayDetails();
        b2.displayDetails();
    }
}