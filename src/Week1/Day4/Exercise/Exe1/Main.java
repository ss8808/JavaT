package Week1.Day4.Exercise.Exe1;

public class Main {
    public static void main(String[] args) {
        Employee[] listOfEmployees = {
                new Manager("Sita", 65000.0),
                new Developer("Ram", 55000.0),
                new Intern("Gita", 10000.0)
        };

        for (Employee employee : listOfEmployees) {
            System.out.println(employee);
            System.out.println("Bonus: "+employee.calculateBonus());
        }
    }
}
