package week2.Exercise.Exer1.Exe2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MethodReferenceConversion {

    public static void main(String[] args) {
        //orginial Code

        List<String> names = Arrays.asList("ann", "bob", "cid");
//        names.forEach(name->System.out.println(name));
//        List<Integer> lengths = names.stream()
//                .map(name -> name.length())
//                .collect(Collectors.toList());

        names.forEach(System.out::println);
        List<Integer> lengths = names.stream()
                .map(String::length)
                .collect(Collectors.toList());
    }
}
