package week2.Exercise.Exer2.Exe2;

public class Main {
    public static void main(String[] args) {

        TriFunction<Double, Double, Double, Double> calc =
                (len,wid,height)-> len*wid*height;

        double volCalc = calc.apply(10.0,12.0,11.0);
        System.out.println(volCalc);

    }
}
