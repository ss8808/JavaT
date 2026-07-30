package Week1.Day4.Exercise.Exe2;

public class Main {
    public static void main(String[] args) {
        Order order = new Order(101);

        double price = 1000;

        double tax = price * Payable.taxRate();

        double amountPayable = price+tax;

        System.out.println("Price: "+ price);
        System.out.println("Tax: "+ tax);
        System.out.println("Total: "+ amountPayable);

        order.processPayment(amountPayable);

        order.printReceipt(amountPayable);

        order.refund(amountPayable);
    }
}
