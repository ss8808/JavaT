package Week1.Day2;

public class Circle {
    public static void main(String[] args) {
        int squarelen = 5;
        int rectlen = 6;
        int rectbreath = 7;

        int square = area(squarelen);
        int rect = area(rectlen,rectbreath);
        double circle = area(4.1);
        System.out.println("square: " + square);
        System.out.println("rect: " + rect);
        System.out.println("circle: " + circle);
    }

    public static int area(int l){
        int area = l*l;
        return area;
    }

    public static int area(int l,int b){
        int area = l*b;
        return area;
    }

    public static double area(double r){
        double area = 3.14*r*r;
        return area;
    }
}
