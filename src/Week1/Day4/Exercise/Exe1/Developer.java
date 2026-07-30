package Week1.Day4.Exercise.Exe1;

public class Developer extends Employee {
    public Developer(String name, Double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public Double calculateBonus() {
        return baseSalary + 20000;
    }

    @Override
    public String toString() {
        return "Developer: "+ super.name + ", " +"Salary: "+ baseSalary+","+"Bonus: "+calculateBonus();
    }
}
