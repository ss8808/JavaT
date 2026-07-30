package Week1.Day1;

public class NumCheck {
    public static void main(String[] args) {
        int i1 = 128;
        int i2 = 128;

        Integer i3 = 128;
        Integer i4 = 128;

        Integer i5 = 120;
        Integer i6 = 120;

        System.out.println(i1==i2);
        System.out.println(i3==i4);
        System.out.println(i5==i6);

        //since i1 and i2 are primitive int variables, == compare the values.
        //Integer is a wrapper class(an object) and hence == compares object references not values.
        //Java caches Integer objects only in range -128 to 127 hence since 128 is outside the range, it creates two different objects.
        //120 is within the range and hence both i5 and i6 point to same cached object.

        // so if you want to compare integer values --> use .equals()
    }
}
