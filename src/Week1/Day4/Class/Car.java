package Week1.Day4.Class;

public class Car extends Vehicle {

    public Car(String name, Double price, String color) {
        super(name, price, color);
        System.out.println("Field Initialized.");
    }

    public void selfDrive(){
        System.out.println("SelfDriving "+ super.name);
    }
}
