package sharma;
import java.io.*;
import java.util.*;

public class StringCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        String B = sc.next();
        int length = A.length() + B.length();
        System.out.println(length);
            if(A.compareTo(B) > 0){
                System.out.println("Yes");
            } else{
                System.out.println("No");
            }
        String newA = A.toUpperCase().charAt(0) + A.substring(1);
        String newB = B.toUpperCase().charAt(0) + B.substring(1);
        System.out.println(newA + " " + newB);

    }
}
