package Week1.Day4.Exercise.Additional.Exe3;

public class Consultant extends Employee implements Payable,Reportable{

    public double hourlyRate;
    public int hoursWorked;
    public double payout;
    public Consultant(String name, double hourlyRate, int hoursWorked) {
        super(name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double getPaymentAmount() {
        payout= hourlyRate*hoursWorked;
        return payout;
    }

    @Override
    public void generateReport() {
        System.out.println("Report for "+name+" Hourly Worked:  "+hoursWorked+" with hourly rate: "+ hourlyRate + " is : " + payout);
    }
}
