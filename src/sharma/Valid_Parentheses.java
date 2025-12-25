package sharma;
//The function made by me is not correct using stack would be a right approach;

import java.util.Scanner;

public class Valid_Parentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the characters: ");
        String s = sc.next();
        System.out.println(isValid(s));
    }
    public static boolean isValid(String s) {
        int n1 = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) == '{'){
                n1++;
            }
            else if (s.charAt(i) == '}') {
                n2++;
            }
            else if (s.charAt(i) == '(') {
                n3++;
            }
            else if (s.charAt(i) == ')') {
                n4++;
            }
            else if (s.charAt(i) == '[') {
                n5++;
            }
            else{
                n6++;
            }
        }
        return n1 == n2 && n3 == n4 && n5 == n6;
    }
    /*
    class Solution {
    public boolean isValid(String s) {
        char[] arr = s.toCharArray();
        char[] sub_add = new char[arr.length];
        int j = 0;
        if(arr.length == 0 || arr[0] == ')' || arr[0] == '}' || arr[0] == ']'){
            return false;
        }
        for(int i=0 ; i<arr.length ; i++){
            if(arr[i] == '(' || arr[i] == '[' || arr[i] == '{' ){
                sub_add[j] = arr[i];
                j++;
            }
            else if(j>0 &&
                (arr[i] == ')' && sub_add[j-1] == '(' ||
                arr[i] == ']' && sub_add[j-1] == '[' ||
                arr[i] == '}' && sub_add[j-1] == '{' )
            ){
                j--;
            }else{
                return false;
            }
        }
        return j==0;
    }
}
    */
}
