package sharma;

import java.util.Scanner;

public class DistanceBPoints {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("The root point is at 0");
        int point1 = sc.nextInt();
        System.out.println("The first point is at: "+ point1 + "m");
        int point2 = sc.nextInt();
        System.out.println("The second point is at: "+ point2 + "m");
        int distance = point1 - point2;
        if(distance < 0){
            distance *= -1;
        }
        System.out.println("The distance between the two points is: "+ distance+ "m");
    }
}
