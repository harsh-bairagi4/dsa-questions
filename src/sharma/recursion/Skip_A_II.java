package sharma.recursion;

import java.util.Scanner;

public class Skip_A_II {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.next();
        skip2("", s);
    }
    public static void skip2(String p, String up){
        if (up.isEmpty()){
            System.out.println(p);
            return ;
        }
        char ch = up.charAt(0);

        if (ch!= 'a'){
            skip2(p+ch, up.substring(1));
        }
        else{
            skip2(p, up.substring(1));
        }

    }
}
