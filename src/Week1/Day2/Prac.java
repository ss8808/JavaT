package Week1.Day2;

public class Prac {
    public static void main(String[] args) {
        String name = "Ram";
        String name2 = "Ram";
        String name3 = new String("Ram");

        System.out.println(name==name2);
        System.out.println(name3==name2);
        System.out.println(name3.equals(name2));

        StringBuilder sb = new StringBuilder("Java");

        sb.append(1);
        System.out.println(sb);

    }
}
