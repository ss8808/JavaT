package week2.Exercise.Exer2.Exe3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
//        List<String> result = new ArrayList<>();
//
        List<Order> orders = List.of(new Order(1,"Syam",1200.00,true),
                new Order(2,"Rita",400.0,false));
//        for (Order o: orders){
//            if (o.isCompleted == true && o.getPrice()>800){
//                result.add(o.getCustName());
//            }
//        }
//        Collections.sort(result);

        List<String> result = orders.stream()
                .filter(Order::getIsComplete)
                .filter(order -> order.getPrice()>800)
                .map(Order::getCustName)
                .sorted()
                .collect(Collectors.toList());
    }

    //when logic is complicated, streams helps with readability
    // as we can see what we want to get from the pipeline
}
