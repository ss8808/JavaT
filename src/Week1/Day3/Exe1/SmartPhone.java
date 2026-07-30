package Week1.Day3.Exe1;

public class SmartPhone extends Device {
    int batteryCapacity;
    SmartPhone(String brand, int batteryCapacity ) {
        super(brand);
        System.out.println("SmartPhone Constructor: "+ batteryCapacity + "mAh");
    }
}
