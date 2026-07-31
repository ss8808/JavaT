package Week1.Day4.Exercise.Additional.Exe5;

public class Video extends MediaItem{
    public int durationMinutes;

    Video(String title, int durationMinutes) {
        super(title);
        this.durationMinutes = durationMinutes;
    }

    public void playTrailer(){
        System.out.println("Playing trailer for: "+ super.title + "Duration: " + this.durationMinutes);
    }
}
