package Week1.Day3.Exe3;

public class SavingsAccount extends BankAccount{

    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    double calculateInterest() {
        return balance * 0.05;
    }
}
