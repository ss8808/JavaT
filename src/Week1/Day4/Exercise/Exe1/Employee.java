package Week1.Day4.Exercise.Exe1;

abstract class Employee {
    public String name;
    public Double baseSalary;

    public Employee(String name, Double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public abstract Double calculateBonus();
}
