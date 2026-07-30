package Week1.Day3.Exe2;

public class Car extends Vehicle {
    String type = "Sports Car";

    void displayTypes(){
        System.out.println("Car Type: "+type);
        System.out.println("Vehicle Type: "+ super.type);
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.displayTypes();
    }
}
