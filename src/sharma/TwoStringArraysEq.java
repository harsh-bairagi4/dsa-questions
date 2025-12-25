package sharma;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class TwoStringArraysEq {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        String[] word1 = new String[n];
        for(int i = 0; i < n; i++){
            word1[i] = sc.next();
        }
        System.out.println(Arrays.toString(word1));
        String[] word2 = new String[n];
        for(int i = 0; i < n; i++){
            word2[i] = sc.next();
        }
        System.out.println(Arrays.toString(word2));
        System.out.println(arrayStringsAreEqual(word1, word2));
    }
    public static boolean arrayStringsAreEqual(String[] word1, String[] word2) {
//        String ans = "";
//        String ans2 = "";
//
//        for (int i = 0; i < word1.length; i++){
//            ans += word1[i];
//        }
//        for (int i = 0; i < word2.length; i++){
//            ans2 += word2[i];
//        }
//        if (ans.equals(ans2)){
//            return true;
//        }
//        return false;

        String joinedWord1 = String.join("", word1);
        String joinedWord2 = String.join("", word2);

        return joinedWord1.equals(joinedWord2);
    }
}
