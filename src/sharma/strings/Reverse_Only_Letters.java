package sharma.strings;

import java.util.Scanner;

public class Reverse_Only_Letters {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String s = sc.next();
        System.out.println(s);
        System.out.println(reverseOnlyLetters(s));
    }
    public static String reverseOnlyLetters(String s) {
        int n = s.length();
        int i = 0, j = n - 1;
        char ch[] = s.toCharArray();
        while(i < j) {

            while(!Character.isLetter(ch[i])) {
                i++;
                if(i >= n) break;
            }
            while(!Character.isLetter(ch[j])) {
                j--;
                if(j < 0) break;
            }
            if(i < j) {
                char c = ch[i];
                ch[i] = ch[j];
                ch[j] = c;
                i++;
                j--;
            }
        }
        return new String(ch);
    }
}
