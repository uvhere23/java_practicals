public class Book {
    String title;
    String author;
    double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Book book1 = new Book("Clean Code", "Robert C. Martin", 499.0);
        Book book2 = new Book("Effective Java", "Joshua Bloch", 650.0);

        book1.displayDetails();
        System.out.println("---");
        book2.displayDetails();
    }
}
