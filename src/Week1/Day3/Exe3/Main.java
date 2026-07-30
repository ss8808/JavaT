package Week1.Day3.Exe3;

public class Main {
    public static void main(String[] args) {
        BankAccount account;

        account = new SavingsAccount("11SA",10000);
        System.out.println("Savings: "+ account.calculateInterest());

        account = new FixedDepositAccount("11FD", 20000);
        System.out.println("FixedDeposit: "+ account.calculateInterest());


    }
}
