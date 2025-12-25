package sharma.recursion;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int x = sc.nextInt();
        System.out.println(func(x, 2));
    }
    public static boolean func(int x, int c){
        if (x <= 2)
            return (x == 2);

        if (x%c==0){
            return false;
        }
        if(c*c<x){
            return func(x, ++c);
        }
        return true;
    }
}
