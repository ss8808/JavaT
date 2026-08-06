package week2.Exercise.Exer1.Exe3;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BasicStreamFiltering {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9,10);

        nums.stream()
                .filter(x -> x%2==0)
                .map(i -> i*i)
                .forEach(System.out::println);
    }
}
