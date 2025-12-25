package sharma;

import java.util.Scanner;

public class FirstOccurrenceString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the haystack: ");
        String haystack = sc.next();
        System.out.print("Enter the needle: ");
        String needle = sc.next();
        System.out.println(strStr(haystack, needle));
    }
    public static int strStr(String haystack, String needle) {
        int nl = needle.length();
        for (int i = 0; i <= haystack.length() - nl; i++){
                if(haystack.substring(i, nl+i).equals(needle)){
                    return i;
                }
        }
        return -1;
    }
}
