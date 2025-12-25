package sharma.recursion;

import java.util.Scanner;

public class First_Upper_Case {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the string: ");
        String name = sc.next();
        char res = find(name);
        if (res == 0){
            System.out.println("No uppercase letter");
        }
        else{
            System.out.println(res);
        }
    }
    public static char find(String name){
        if (name.equals("")){
            return 0;
        }
        if ('A'<= name.charAt(0) && name.charAt(0)<= 'Z'){
            return name.charAt(0);
        }
        return find(name.substring(1));
    }
}
