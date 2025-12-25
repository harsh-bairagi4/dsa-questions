package sharma.strings;

import java.util.Scanner;

public class Reverse_Vowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(s);
        System.out.println(reverseVowels(s));
    }
    public static String reverseVowels(String s) {
        char[] ans = s.toCharArray();
        int i = 0, j = s.length() - 1;
        while (i < j){
            if(isVowel(ans[i]) && isVowel(ans[j])){
                char c = ans[i];
                ans[i] = ans[j];
                ans[j] = c;
                i++;
                j--;
            }
            else if(isVowel(ans[i]) && !isVowel(ans[j])){
                j--;
            }
            else if(!isVowel(ans[i]) && isVowel(ans[j])){
                i++;
            }
            else{
                i++;
                j--;
            }
        }
        return new String(ans);
    }
    public static boolean isVowel(char c){
        c =  Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

}
