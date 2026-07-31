package Week1.Day4.Exercise.Additional.Exe1;

public class WashingMachine extends Appliance{
    private final double powerRating = 500;

    WashingMachine(String brand) {
        super(brand);
    }

    @Override
    double calculateMonthlyEnergyCost(int hoursPerDay) {
        return ((powerRating*hoursPerDay*30)/1000)*15;
    }
}
