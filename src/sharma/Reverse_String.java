package sharma;

import java.util.Scanner;

public class Reverse_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String name = sc.nextLine();
        String reversed = "";
        for (int i = name.length() - 1; i>=0;i--){
            reversed += String.valueOf(name.charAt(i));
//            System.out.print(name.charAt(i));
        }
        System.out.println("The reverse string is: "+ reversed);

    }
}
