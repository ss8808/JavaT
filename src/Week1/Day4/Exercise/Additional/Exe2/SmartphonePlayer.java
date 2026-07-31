package Week1.Day4.Exercise.Additional.Exe2;

public class SmartphonePlayer implements Playable,Recordable{

    @Override
    public void play() {
        System.out.println("Smartphone playing");
    }

    @Override
    public void pause() {
        Playable.super.pause();
    }


    @Override
    public void record() {
        System.out.println("Smartphone recording");
    }
}
