package Week1.Day2;

public class ArrayExercise {
    public static void main(String[] args) {
        int[] stdMarks = {22,33,44,55,66,77,88,99};

        System.out.println("Length of array: "+ stdMarks.length);

        for(int i = 0; i < stdMarks.length; i++){
            System.out.println(stdMarks[i]);
        }

        for (int marks: stdMarks){
            System.out.println(marks);
        }

        int highest = 0;
        int lowest = 0;
        for(int i = 0; i < stdMarks.length; i++){
            if(stdMarks[i] > highest){
                highest = stdMarks[i];
            }
            if(stdMarks[i] < lowest){
                lowest = stdMarks[i];
            }
        }
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);

        int sum = 0;
        for (int i = 0; i < stdMarks.length; i++){
            sum += stdMarks[i];
        }
        float avg = sum/stdMarks.length;
        System.out.println("Average Mark: " + avg);

        stdMarks[2] = 100;
        System.out.println("3rd element: "+ stdMarks[2]);

        int[][] arr2 = new int[3][3];
        for (int i = 0; i < arr2.length; i++){
            for (int j = 0; j < arr2[i].length; j++){
                arr2[i][j] = 0;
            }
        }

        arr2[1][1] = 1;

        for (int i = 0; i < arr2.length; i++){
            for (int j = 0; j < arr2[i].length; j++){
                System.out.print(arr2[i][j]+" ");
            }
            System.out.println();
        }
    }
}
