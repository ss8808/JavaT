package Week1.Day4.Exercise.Additional.Exe5;

public class Book extends MediaItem {
    public int pageCount;

    Book(String title, int pageCount) {
        super(title);
        this.pageCount = pageCount;
    }

    public void readSummary(){
        System.out.println("Name; "+ super.title + "PageCount: " + this.pageCount);
    }
}
