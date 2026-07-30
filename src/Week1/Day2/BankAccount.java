package Week1.Day2;

public class BankAccount {
    private int balance;
    public static int totalAccounts=0;

    public BankAccount(int balance) {
        this.balance = balance;
        totalAccounts++;
    }

    public void deposit(int amount) {
        if(amount<0){
            System.out.println("Invalid amount");
        }else {
            balance += amount;
        }
    }

    public void withdraw(int amount) {
        if (amount<0){
            System.out.println("Invalid amount");
        }else if (amount>balance){
            System.out.println("Insufficient balance");
        }else {
            balance -= amount;

        }
    }

    public  int getBalance(){
        return balance;
    }
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(500);
        BankAccount b2 = new BankAccount(1500);

        b1.deposit(1000);
        b1.withdraw(500);
        System.out.println("Balance of b1: "+ b1.getBalance() );

        b2.withdraw(2000);
        b2.deposit(1000);
        System.out.println("Balance of b2: "+ b2.getBalance() );

        System.out.println("The total number of bank accounts: "+ totalAccounts);

    }


}
