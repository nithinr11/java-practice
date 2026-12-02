public class Book {
    int id;
    String title;
    String author;
    int price;

    void setDetails(int id, String title, String author, int price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("ID: " + id);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("--------------------------");
    }
}