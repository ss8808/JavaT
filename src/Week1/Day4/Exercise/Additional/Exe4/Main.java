package Week1.Day4.Exercise.Additional.Exe4;

public class Main {
    public static void main(String[] args) {
        ClassWithStatic.classWithStaticMethod();

        ClassWithStatic obj1 = new ClassWithStatic();
        obj1.classWithStaticMethod();

        InterfaceWithStatic.interfaceStaticMethod();

        TestClass obj2 = new TestClass();
//        obj2.interfaceStaticMethod();

        InterfaceWithStatic.interfaceStaticMethod();

        //since only one class can be inherited in the child class there is no
        //ambiguity at compile time as it can find which method is defined in which class

        //but in interface single class can implement multiple different interfaces and
        //if both interface have similar static field it creates dilemma for compiler.
    }
}
