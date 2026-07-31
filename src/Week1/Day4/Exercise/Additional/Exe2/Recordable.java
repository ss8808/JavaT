package Week1.Day4.Exercise.Additional.Exe2;

public interface Recordable {
    void record();

    default void pause(){
        System.out.println("Paused recording");
    }
}
