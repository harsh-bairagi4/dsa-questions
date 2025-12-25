package sharma.recursion;

import java.util.Arrays;
import java.util.Scanner;

public class Reverse_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        String[] s = new String[n];
        for (int i = 0; i < n; i++){
            s[i] = sc.next();
        }
        System.out.println(Arrays.toString(s));
        System.out.println(Arrays.toString(reverseString(s, 0, s.length-1)));
        System.out.println(Arrays.toString(s));

    }
    public static String[] reverseString(String[] s, int start, int end) {
        if (start > end){
            return s;
        }

        if (!(s[start].equals(s[end]))){
        String temp = s[start];
        s[start] = s[end];
        s[end] = temp;
        return reverseString(s, start+1, end-1);
       }
        return reverseString(s, start+1, end-1);
    }
}
