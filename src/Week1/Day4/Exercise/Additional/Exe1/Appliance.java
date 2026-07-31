package Week1.Day4.Exercise.Additional.Exe1;

abstract class Appliance {

    public String brand;
    public boolean isPoweredOn;

    Appliance(String brand) {
        this.brand = brand;
        this.isPoweredOn = false;
    }

    void turnOn(){
        this.isPoweredOn = true;
        System.out.println("Appliance is turned on");
    }

    void turnOff(){
        this.isPoweredOn = false;
        System.out.println("Appliance is turned off");
    }

    abstract double calculateMonthlyEnergyCost(int hoursPerDay);
}
