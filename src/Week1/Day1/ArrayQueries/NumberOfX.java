package Week1.Day1.ArrayQueries;

import java.util.Scanner;

public class NumberOfX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {1, 20, 3,50,88};
        System.out.println("Enter the number to search: ");
        int x = sc.nextInt();

        System.out.println("Enter the num of iteration: ");
        int y = sc.nextInt();

        int result = findNum(arr,x,y);

        if (result!=-1){
            System.out.println("Number found :"+ result );
        } else {
            System.out.println("Number not found");
        }
        sc.close();
    }

    public static int findNum(int[] arr,int x,int y){
        for (int i = 0; i<arr.length; i++){
            if (i==y){
                System.out.println("Limited iteration");
                break;
            }
            if (arr[i]<0){
                continue;
            }
            if (arr[i]==x){
                return arr[i];
            }
        }
        return -1;
    }
}
