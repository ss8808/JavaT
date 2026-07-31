package Week1.Day4.Exercise.Additional.Exe5;

public class Main {
    public static void main(String[] args) {
        MediaItem[] medarray ={
                new Book("Kingdom", 4000),
                new Video("Kingdom S3", 60)
        };

        for (MediaItem mediaitem : medarray) {
            if(mediaitem instanceof Book) {
                Book book = (Book) mediaitem;
                book.readSummary();
            }
            if(mediaitem instanceof Video) {
                Video video = (Video) mediaitem;
                video.playTrailer();
            }
        }

        MediaItem med = new Book("King", 200);
        try {
            Video v = (Video) med;
        }catch(ClassCastException e) {
            System.out.println(e.getMessage());
        }
    }
}
