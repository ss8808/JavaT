package Week1.Day4.Class;

public class Helicopter extends Vehicle{
    public int noOfBlades;

    public Helicopter(String name, double price, String color, int noOfBlades) {
        super(name, price, color);
        this.noOfBlades = noOfBlades;
        System.out.println("Field Initialized.");
    }

    public void fly(){
        System.out.println("Flying" + super.name);
    }
}
