package week2.Day2.Class;

import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Integer> list = List.of(1,4,3,2,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);

        List<Integer> evens = list.stream()
                .filter(l -> l%2==0)
                .map(s->s*s)
                .collect(Collectors.toList());

        System.out.println(evens);
        evens.forEach(System.out::println);




    }
}
