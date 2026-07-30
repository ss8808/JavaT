package Week1.Day4.Class;

public class Vehicle {
    public String name;
    public Double price;
    public String color;

    Vehicle(String name,Double price,String color){
        this.name=name;
        this.price=price;
        this.color=color;
    }
    public void start(){
        System.out.println("Starting" + this.name);
    }

    public void stop(){
        System.out.println("Stopping" + this.name);
    }

    public void showDetails(){
        System.out.println("This is "+ this.color + this.name + "It costs Rs: "+ this.price + ".");
    }
}
