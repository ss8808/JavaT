package Week1.Day4.Exercise.Exe2;

public class Order implements Payable,Refundable{

    private int orderId;

    public Order(int orderId){
        this.orderId = orderId;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of order: "+ this.orderId + " Amount: "+ amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunding of order: "+ this.orderId + " Amount: "+ amount);
    }
}
