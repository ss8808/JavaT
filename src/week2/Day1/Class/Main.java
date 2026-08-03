package week2.Day1.Class;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        //Anonymous Class
        Vehicle vehicle = new Vehicle() {
            @Override
            public void showInfo() {
                System.out.println("Inside Vehicle");
            }
        };
        vehicle.showInfo();

//        Animal a =  new Animal() {
//            @Override
//            public int countChar(String name) {
//                return name.length();
//            }
//        };
//        System.out.println(a.countChar("Cow"));

        //Lambda expression
//        Animal a = (name)->name.length();
//        System.out.println(a.countChar("Cow"));
//    }

        //(int a, int b) -> sout(a+b) -> according to return time.

        // Builtin functional interface
//        Function<String,Integer> f = new Function<String,Integer>() {
//            @Override
//            public Integer apply(String s) {
//                return s.length();
//            }
//        };

//        Function<String, Integer> f = (String s)-> s.length();
//        System.out.println(f.apply("Hello"));

        Predicate<Integer> p1 = new Predicate<Integer>() {
            @Override
            public boolean test(Integer i) {
                return i % 2 == 0;
            }
        };

        Predicate<Integer> p = number -> number % 2 == 0;

        System.out.println(p.test(5));
        System.out.println(p.test(4));

        Consumer<String> c = new Consumer<String>(){
            @Override
            public void accept(String name){
                System.out.println(name);
            }
        };

        c.accept("Hello");

        Consumer<String> c1 = name -> System.out.println(name);

        c1.accept("Hello lambda");

        Supplier<Integer> s = new Supplier<Integer>() {
            @Override
            public Integer get() {
                return 0;
            }
        };
        System.out.println(s.get());

        Supplier<String> s1 = ()-> "Supplier lambda";
        System.out.println(s1.get());

        Function<String, String> f2 = Main::countReverse;
        System.out.println(f2.apply("Hello"));
    }

    private static String countReverse(String str) {
        int count = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        return count + sb.toString();
    }
}
