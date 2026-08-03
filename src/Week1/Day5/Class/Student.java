package Week1.Day5.Class;

public class Student {
    Student() {
    }

    void Admission(int age) {
        if (age<16){
            throw new IllegalAgeException("Age is not valid");
        }
    }
}
