package week2.Exercise.Exer2.Exe3;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DebuggScenario {

    public static void main(String[] args) {
        List<String> names = List.of("Ram", "Hari", "Preti");
//        Stream<String> stream = names.stream()
//                .filter(n->n.startsWith("H"));
//
//        long count = stream.count();
//        List<String> list = stream.collect(Collectors.toList());

        //IllegalStateException occurs as stream cannot be used after terminal operation

        List<String> list = names.stream()
                .filter(n -> n.startsWith("H"))
                .collect(Collectors.toList());

        long count = list.size();

        System.out.println("List size : " + count);
    }
}
