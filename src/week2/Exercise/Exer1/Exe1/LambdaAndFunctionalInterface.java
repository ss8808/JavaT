package week2.Exercise.Exer1.Exe1;

import java.util.function.Predicate;

public class LambdaAndFunctionalInterface {
    public static void main(String[] args) {
        //lambda Expression

        Predicate<String> p1 = s-> !s.isEmpty()
                                        && Character.isUpperCase(s.charAt(0))
                                        &&s.endsWith(".");

        System.out.println(p1.test("Hello."));
        System.out.println(p1.test("Hello"));
    }
}
