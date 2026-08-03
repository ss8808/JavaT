package week2.Day1.Class;
@FunctionalInterface
public interface Animal {

    int countChar(String name);

    private int countChar(){
        return 0;
    }

    boolean equals(Object o);
}
