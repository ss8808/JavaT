package Week1.Day5.Class;

import java.io.FileReader;
import java.io.IOException;

public class ExceptionDemo {
    public static void main(String[] args) {

//        System.out.println("=====START======");
//        int a = 10;
//        int b = 0;
//
//        try{
//            System.out.println(a/b);
//        } catch (ArithmeticException e) {
////            System.out.println("ArithmeticException "+e.getMessage());
//            throw new ArithmeticException("cannot divide by zero: "+e.getMessage());
//        } finally {
//            System.out.println("=====END=====");
//        }

        int[] arr = {1,2,3,4};
        try {
            System.out.println(arr[2]/0);
        }catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
            throw new RuntimeException(e);
        } catch (Throwable e) {
//            System.out.println(e.getMessage());
            Throwable t = new Throwable("Custom exception");
        }

    }

//    private static void readFile() throws IOException {
//        FileReader reader = new FileReader("abc.pdf");
//    }
}
