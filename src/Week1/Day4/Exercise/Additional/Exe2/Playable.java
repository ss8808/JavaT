package Week1.Day4.Exercise.Additional.Exe2;

public interface Playable {
    void play();

    default void pause(){
        System.out.println("Paused playback");
    }
}
