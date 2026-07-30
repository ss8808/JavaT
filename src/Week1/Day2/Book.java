package Week1.Day2;

public class Book {
    private String title;
    private String author;
    private int price;

    Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    void displayInfo() {
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
        System.out.println("Price : NPR " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        Book b1 = new Book("Ray of Shine","RamNath",250);
        Book b2 = new Book("Height","Rajesh",350);

        System.out.println("Initial Book Information");
        b1.displayInfo();
        b2.displayInfo();

        b1.price=400;

        System.out.println("After Changing information");
        b1.displayInfo();
        b2.displayInfo();
    }
}
