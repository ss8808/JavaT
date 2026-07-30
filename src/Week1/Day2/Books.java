package Week1.Day2;

public class Books {
    private String title;
    private String author;
    private int price;

    public Books(){
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0;
    }

    public Books(String title, String author, int price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public Books(String title){
        this(title, "Unknown", 0);
    }

    void displayInfo(){
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Price: " + this.price);
    }

    public static void main(String[] args){
        Books b1 = new Books();
        b1.displayInfo();

        Books b2 = new Books("Harry", "Jade",300);
        b2.displayInfo();

        Books b3 = new Books("Kant");
        b3.displayInfo();
    }

}
