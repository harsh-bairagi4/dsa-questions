package sharma.recursion;

import java.util.Scanner;

public class Skip_App_Not_Apple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.next();
        System.out.println(skipAppNotApple(s));
    }
    public static String skipAppNotApple(String s){
        if (s.isEmpty()){
            return "";
        }
        char ch = s.charAt(0);
        if (s.startsWith("app") && !s.startsWith("apple")){
            return skipAppNotApple(s.substring(3));
        }
        else{
            return ch + skipAppNotApple(s.substring(1));
        }
    }
}
