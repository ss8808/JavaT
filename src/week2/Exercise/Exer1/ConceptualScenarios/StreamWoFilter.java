package week2.Exercise.Exer1.ConceptualScenarios;

import java.util.Arrays;
import java.util.List;

public class StreamWoFilter {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9,10);

   nums.stream()
                .filter(x -> x%2==0)
                .map(x -> x*x);
    }
    //Nothing is printed because operations like filter and map are terminal
    // operations and stream pipelines is only defined not executed
    //without terminal operations it doesnot trigger.
}
