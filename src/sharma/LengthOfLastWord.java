package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class LengthOfLastWord {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.nextLine();
        System.out.println(s);
        System.out.println(lengthOfLastWord(s));
    }
    public static int lengthOfLastWord(String s){
        String[] arr = s.split(" ");
        String ans = arr[arr.length - 1];

        

        return ans.length();
    }
}
