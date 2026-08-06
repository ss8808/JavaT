package week2.Exercise.Exer1.ConceptualScenarios;

@FunctionalInterface
public interface DataProcessor {
    void process(String data);

    default void log(String data){
        System.out.println(data);
    }
    static void log1(String data){
        System.out.println(data);
    }
}

//the code will not compile because functional interface means interface
//having only one abstract method but since this interface have two abstract method.

// we can fix it by making the second method default or static.
