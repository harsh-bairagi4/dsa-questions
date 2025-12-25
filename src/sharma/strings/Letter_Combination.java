package sharma.strings;

import java.util.ArrayList;
import java.util.Scanner;

public class Letter_Combination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        String up = sc.next();
        letterCombo("", up);
        System.out.println(letterComboList("", up));
        ArrayList<String> ans = new ArrayList<>();
        letterComboArg("", up, ans);
        System.out.println(ans);
        System.out.println(ans.size());
        System.out.println(letterCount("", up));
    }
    static void letterCombo(String p, String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }
        int digit = up.charAt(0) - '0';
        for (int i = 3 * (digit - 1); i < (3 * digit); i++){
            char ch = (char)('a' + i);
            letterCombo(p+ ch, up.substring(1));
        }
    }
    static void letterComboArg(String p, String up, ArrayList<String> ans){
        if (up.isEmpty()){
            ans.add(p);
            return;
        }
        int digit = up.charAt(0) - '0';
        for (int i = 3 * (digit - 1); i < (3 * digit); i++){
            char ch = (char)('a' + i);
            letterComboArg(p+ ch, up.substring(1), ans);
        }
    }
    static ArrayList<String> letterComboList(String p, String up){
        if (up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        int digit = up.charAt(0) - '0';
        for (int i = 3 * (digit - 1); i < (3 * digit); i++){
            char ch = (char)('a' + i);
            list.addAll(letterComboList(p+ ch, up.substring(1)));
        }
        return list;
    }
    static int letterCount(String p, String up){
        if (up.isEmpty()){
            return 1;
        }
        int count = 0;
        int digit = up.charAt(0) - '0';
        for (int i = 3 * (digit - 1); i < (3 * digit); i++){
            char ch = (char)('a' + i);
            count += letterCount(p+ ch, up.substring(1));
        }
        return count;
    }
}
