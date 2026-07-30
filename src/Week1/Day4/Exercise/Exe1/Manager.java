package Week1.Day4.Exercise.Exe1;

public class Manager extends  Employee{
    public Manager(String name, Double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public Double calculateBonus() {
        return baseSalary + 30000;
    }

    @Override
    public String toString() {
        return "Manager: "+ super.name + ", " +"Salary: "+ baseSalary+","+"Bonus: "+calculateBonus();
    }
}
