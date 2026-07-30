package Week1.Day2;

public class MethodExercise {

    public static void main(String[] args) {

        int[] arr = {1,3,5,6};
        int n = 4;

        int arrSum = sumArray(arr);
        System.out.println("Array Sum: "+ arrSum);

        printSquare(n);
    }
    public static int square(int n){
        int square = n*n;
        return square;
    }

    public static void printSquare(int n){
        System.out.println("Square : "+ square(n));
    }

    public static int sumArray(int[] arr){
        int sum = 0;
        for (int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        return sum;
    }
}
