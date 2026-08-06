package week2.Exercise.Exer2.Exe1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1,"Shrina","IT", 40000.0));
        employees.add(new Employee(2,"Raj","IT", 60000.0));
        employees.add(new Employee(3,"Rita","IT", 70000.0));
        employees.add(new Employee(4,"Sita","IT", 65000.0));
        employees.add(new Employee(5,"Asma","IT", 45000.0));

        List<String> highemployees = employees.stream()
                .filter(p->p.salary>60000)
                .map(x-> x.name)
                .sorted()
                .collect(Collectors.toUnmodifiableList());

        highemployees.forEach(System.out::println);
    }
}
