public class Main {
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.setDetails(712, "One Piece", "Oda", 799);

        Book b2 = new Book();
        b2.setDetails(6765, "Naruto", "Kishimoto", 643);

        Book b3 = new Book();
        b3.setDetails(987, "Wind", "Studio Ghibli", 999);

        System.out.println("BOOK INFORMATION SYSTEM");
        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
    }
}
