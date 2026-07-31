package Week1.Day4.Exercise.Additional.Exe3;

public class Main {
    public static void main(String[] args) {
        Consultant consultant = new Consultant("Rina Rai",23, 4);
        System.out.println(consultant.getPaymentAmount());
        consultant.generateReport();
    }
}
