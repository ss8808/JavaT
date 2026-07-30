package Week1.Day4.Exercise.Exe2;

public interface Payable {
    void processPayment(double amount);

    default void printReceipt(double amount) {
        System.out.println("Amount Paid: "+ amount);
    }

    static double taxRate(){
        return 0.02;
    }
}
