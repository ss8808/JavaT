package Week1.Day2;

public class MaxValue {
    public static void main(String[] args) {
        int[] arr = {1,2,5,6,3,25,7,9,10,22};
        int maxNum = maxVal(arr);
        System.out.println("Maximum integer:"+ maxNum);
    }

    public static int maxVal(int[] arr){
        int max = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
}
