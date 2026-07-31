package Week1.Day4.Exercise.Additional.Exe1;

public class Main {
    public static void main(String[] args) {
        Refrigerator ref = new Refrigerator("LG");
        WashingMachine wasM = new WashingMachine("Samsung");

        ref.turnOn();
        wasM.turnOn();

        System.out.println("Monthly energy cost of Refrigerator: "+ ref.calculateMonthlyEnergyCost(7));
        System.out.println("Montly energy cost of Washing Machine: "+ wasM.calculateMonthlyEnergyCost(3));
    }
}
