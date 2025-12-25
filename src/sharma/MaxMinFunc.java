package sharma;

import java.util.Scanner;

public class MaxMinFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter the second number: ");
        double b = sc.nextDouble();
        System.out.print("Enter the third number: ");
        double c = sc.nextDouble();
        System.out.println("The maximum number is: "+ max(a, b, c));
        System.out.println("The minimum number is: "+ min(a, b, c));
    }
    static double max(double a, double b, double c){
        double max = 0;

        if(a>b && a>c){
            max = a;
        }
        else if(b>a && b>c){
            max = b;
        }
        else if(c>b && c>a){
            max = c;
        }
        else{
            return -1;
        }

        return max;
    }
    static double min(double a, double b,double c){
        double min = 0;
        if(a<b && a<c){
            min = a;
        }
        else if(b<a && b<c){
            min = b;
        }
        else if(c<b && c<a){
            min = c;
        }
        else{
            return -1;
        }

        return min;
    }
}
