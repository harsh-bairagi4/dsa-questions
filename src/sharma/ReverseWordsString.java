package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseWordsString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.nextLine();
        System.out.println(reverseWords(s));
    }
    public static String reverseWords(String s) {
        StringBuilder ans = new StringBuilder(s);
        String ans2 = ans.reverse().toString();
        String[] ans3 = ans2.split(" ");
        for (int i = 0; i < ans3.length/2; i++){
            String temp = ans3[i];
            ans3[i] = ans3[ans3.length - 1 - i];
            ans3[ans3.length - 1 - i] = temp;

        }
        StringBuilder ans4 = new StringBuilder();
        for (int i = 0; i < ans3.length - 1; i++){
            ans4.append(ans3[i]).append(" ");
        }
        ans4.append(ans3[ans3.length - 1]);


        return ans4.toString();

    }
}
