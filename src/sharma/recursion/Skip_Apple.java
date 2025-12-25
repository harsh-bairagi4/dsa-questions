package sharma.recursion;

import java.util.Scanner;

public class Skip_Apple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.next();
        System.out.println(skipApple(s));
    }
    public static String skipApple(String up){
        if (up.isEmpty()){
            return "";
        }
        char ch = up.charAt(0);
        if (up.startsWith("apple")){
            return skipApple(up.substring(5));
        }
        else{
            return ch + skipApple(up.substring(1));
        }

    }
}
