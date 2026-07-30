package Week1.Day1;

import java.util.Scanner;

public class PositiveNegReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter a number: ");
        int number = sc.nextInt();

        if (number>0){
            System.out.println("The given number is positive");

            int rev = 0;
            int temp = number;

            while (temp>0){
                int digit = temp%10;
                rev = rev*10 + digit;
                temp = temp/10;
            }
            System.out.println("The reversed number is " + rev);
        }
        else if (number<0){
            System.out.println("The given number is negative");
        } else {
            System.out.println("The given number is zero");
        }

        sc.close();
    }

}
