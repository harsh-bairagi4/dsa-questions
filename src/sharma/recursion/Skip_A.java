package sharma.recursion;

import java.util.Scanner;

public class Skip_A {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String str = sc.next();
        System.out.println(skip(str));
    }
    public static String skip(String str){
        if (str.isEmpty()){
            return "";
        }
        char ch = str.charAt(0);
        if (ch != 'a'){
            return ch + skip(str.substring(1));
        }
        return skip(str.substring(1));
    }
}
