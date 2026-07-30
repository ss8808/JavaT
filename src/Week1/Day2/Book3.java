package Week1.Day2;

public class Book3 {
    private String title;
    private String author;
    private int price;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        if (price < 0) {
            System.out.println("Price cannot be negative");
        }else {
            this.price = price;
        }
    }

    public static void main(String[] args) {
        Book3 book = new Book3();
        book.setTitle("Kant");
        System.out.println(book.getTitle());
        book.setAuthor("Kant");
        System.out.println(book.getAuthor());
        book.setPrice(-100);
        System.out.println(book.getPrice());
        book.setPrice(100);
        System.out.println(book.getPrice());

    }
}
