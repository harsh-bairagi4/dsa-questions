package sharma.recursion;

import java.util.Scanner;

public class Length_Of_String {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String str = sc.next();
        System.out.println(str);
        System.out.println(strlen(str));
    }
    public static int strlen(String str){
        if (str.equals("")){
            return 0;
        }
        return 1 + strlen(str.substring(1)) ;
    }
}
