package Week1.Day4.Exercise.Exe1;

public class Intern extends Employee{
    public Intern(String name, Double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public Double calculateBonus() {
        return baseSalary+ 1000;
    }

    @Override
    public String toString() {
        return "Intern: "+ super.name + ", " +"Salary: "+ baseSalary+","+"Bonus: "+calculateBonus();
    }
}
